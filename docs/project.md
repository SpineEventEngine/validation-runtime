# Project: Spine Validation Runtime

## Overview

Spine Validation Runtime is a JVM library used by the code that the Validation Compiler
generates for Protobuf messages. It defines the contracts of validatable messages and their
builders, the types describing constraint violations, and the API for custom validators.
It is published as `io.spine:spine-validation-runtime`.

## Architecture

Role in the org: a **library** right above `base-libraries`.

- A single Gradle module with sources in Java, Kotlin, and Protobuf. The current API is in
  the `io.spine.validation` package.
- `spine-base` must remain the only production dependency on other Spine artifacts. `time`,
  `base-types`, `change`, `money`, and `core-jvm` depend on this library, and are released
  before the code generation tools. `testlib` is a test-only dependency.
- The build must not apply the Validation Compiler or the CoreJvm Compiler, because both
  depend on this library. The code for `validation_error.proto` comes from `protoc` alone.
- The build uses the `io.spine.generated-sources` and `io.spine.descriptor-set-file` Gradle
  plugins from `tool-base`. They do not add dependencies to the published artifact.
- The generated code calls this library, so removing or changing the public API breaks
  the code generated earlier. The generator is in the `validation` repository.
- The library was published as `io.spine:spine-validation-jvm-runtime` up to `2.0.0-M1`.

Read [`.agents/guidelines/jvm-project.md`](../.agents/guidelines/jvm-project.md) for the
build stack, coding style, tests, and versioning.
