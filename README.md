[![Ubuntu build][ubuntu-build-badge]][gh-actions]
[![codecov][codecov-badge]][codecov] &nbsp;
[![license][license-badge]][license]

# Spine Validation Runtime

This repository contains the runtime library of [Spine Validation][docs]. The code generated
by the Validation Compiler for Protobuf messages depends on it, and so do the libraries of
the Spine SDK that work with validated messages.

| Group                  | Types                                                                       |
|------------------------|-----------------------------------------------------------------------------|
| Generated-class mixins | `ValidatableMessage`, `ValidatingBuilder`, `FieldAwareMessage`              |
| Violation Protobuf     | `ValidationError`, `ConstraintViolation`                                    |
| Exception              | `ValidationException`                                                       |
| Markers                | `@Validated`, `@NonValidated`                                               |
| Custom validators      | `MessageValidator`, `ValidatorRegistry`, `DetectedViolation`                |
| Entry points           | `Validate.check(message)`, and the extensions `checkValid()` and `copy { }` |

The types belong to the `io.spine.validation` package.

## Gradle dependency

The Validation Gradle plugin adds this library to a project automatically.
To add it manually:

```kotlin
dependencies {
    implementation("io.spine:spine-validation-runtime:$version")
}
```

### Migrating from `spine-validation-jvm-runtime`

Up to version `2.0.0-M1`, this library was published as `io.spine:spine-validation-jvm-runtime`.
The packages and the classes are the same, but Gradle and Maven treat the two artifacts as
unrelated. Make sure that only one of them is on the classpath. For example, in Gradle:

```kotlin
configurations.all {
    resolutionStrategy.dependencySubstitution {
        substitute(module("io.spine:spine-validation-jvm-runtime"))
            .using(module("io.spine:spine-validation-runtime:$version"))
    }
}
```

## History

The library used to be the `jvm-runtime` module of the [`validation`][validation] repository.
The commits made there are preserved in the history of this repository. In the messages of
these commits, the numbers of pull requests and issues refer to `validation`.

[docs]: https://spine.io/docs/validation/
[validation]: https://github.com/SpineEventEngine/validation
[codecov]: https://codecov.io/gh/SpineEventEngine/validation-runtime
[codecov-badge]: https://codecov.io/gh/SpineEventEngine/validation-runtime/branch/master/graph/badge.svg
[license-badge]: https://img.shields.io/badge/license-Apache%20License%202.0-blue.svg?style=flat
[license]: https://www.apache.org/licenses/LICENSE-2.0
[gh-actions]: https://github.com/SpineEventEngine/validation-runtime/actions
[ubuntu-build-badge]: https://github.com/SpineEventEngine/validation-runtime/actions/workflows/build-on-ubuntu.yml/badge.svg
