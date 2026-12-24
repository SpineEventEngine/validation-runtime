/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

@file:Suppress("RemoveRedundantQualifierName") // To prevent IDEA replacing FQN imports.

import io.spine.dependency.build.Ksp
import io.spine.dependency.lib.AutoService
import io.spine.dependency.lib.AutoServiceKsp
import io.spine.dependency.local.Base
import io.spine.dependency.local.Spine
import io.spine.dependency.local.TestLib
import io.spine.gradle.publish.IncrementGuard
import io.spine.gradle.publish.PublishingRepos
import io.spine.gradle.publish.spinePublishing
import io.spine.gradle.repo.standardToSpineSdk
import io.spine.gradle.report.license.LicenseReporter
import io.spine.gradle.report.pom.PomGenerator

buildscript {
    standardSpineSdkRepositories()
    configurations.all {
        resolutionStrategy.force(
            // Make sure we have the right Protobuf Runtime.
            io.spine.dependency.lib.Protobuf.javaLib,
            io.spine.dependency.lib.JetBrainsAnnotations.lib,
            // `spine-base` requests an older snapshot of Reflect, which Gradle ranks
            // above a milestone of the same release.
            io.spine.dependency.local.Reflect.lib,
            io.spine.dependency.local.Logging.grpcContext,
        )
    }
    dependencies {
        classpath(io.spine.dependency.build.Ksp.run { artifact(gradlePlugin) })

        // For the `io.spine.generated-sources` and `io.spine.descriptor-set-file` plugins.
        classpath(io.spine.dependency.local.ToolBase.protobufSetupPlugins)
    }
}

repositories.standardToSpineSdk()

// Apply plugins to make type-safe extension accessors available in this script file.
plugins {
    module
    `build-proto-model`
    `gradle-doctor`
}

// These plugins come from the `buildscript` classpath of this script,
// which the `plugins` block does not see.
apply(plugin = Ksp.id)
apply(plugin = "io.spine.generated-sources")
apply(plugin = "io.spine.descriptor-set-file")

apply(from = "$rootDir/version.gradle.kts")
group = Spine.group
version = rootProject.extra["versionToPublish"]!!
apply<IncrementGuard>()

spinePublishing {
    destinations = with(PublishingRepos) {
        setOf(
            cloudArtifactRegistry,
            gitHub("validation-runtime")
        )
    }
}

// The runtime is used by the libraries of the Spine SDK, which are released before the
// code generation tools. Because of this, `spine-base` must remain the only production
// dependency of this project on other Spine artifacts.
dependencies {
    "ksp"(AutoServiceKsp.processor)
    annotationProcessor(AutoService.processor)
    compileOnly(AutoService.annotations)

    api(Base.lib)

    testImplementation(TestLib.lib)
}

// KSP reads the Java sources that the Protobuf tasks write to `generated/<source set>/java`.
mapOf(
    "kspKotlin" to "generateProto",
    "kspTestKotlin" to "generateTestProto",
).forEach { (ksp, generateProto) ->
    tasks.named { it == ksp }.configureEach {
        dependsOn(generateProto)
    }
}

dokka {
    moduleName.set("Validation Runtime")
}

LicenseReporter.mergeAllReports(project)
PomGenerator.applyTo(project)
