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

The types belong to the `io.spine.validation` package.

See the [Validation documentation][docs] for the guide to declaring constraints and working
with validated messages.

## Validating messages

The main entry point is the `build()` method of the builder generated for a message type.
It validates the message, and throws `ValidationException` if a constraint is violated.
So, application code normally needs no other calls to run the validation.

The library also has auxiliary entry points, which are rarely called directly:

 * `Validate.check(message)`, and `checkValid()` — its extension function for Kotlin — validate
   a message that already exists. For example, one created via `buildPartial()`.
 * `Validate.violationsOf(message)` returns the violations instead of throwing the exception.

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

The library used to be the `jvm-runtime` module of the
[`validation-compiler`][validation-compiler] repository, which was called `validation` then.
The commits made there are preserved in the history of this repository. In the messages of
these commits, the numbers of pull requests and issues refer to that repository.

[docs]: https://spine.io/docs/validation/
[validation-compiler]: https://github.com/SpineEventEngine/validation-compiler
[codecov]: https://codecov.io/gh/SpineEventEngine/validation-runtime
[codecov-badge]: https://codecov.io/gh/SpineEventEngine/validation-runtime/branch/master/graph/badge.svg
[license-badge]: https://img.shields.io/badge/license-Apache%20License%202.0-blue.svg?style=flat
[license]: https://www.apache.org/licenses/LICENSE-2.0
[gh-actions]: https://github.com/SpineEventEngine/validation-runtime/actions
[ubuntu-build-badge]: https://github.com/SpineEventEngine/validation-runtime/actions/workflows/build-on-ubuntu.yml/badge.svg
