# Review Test

Small public-safe Kotlin/Spring exercise for a PR review interview.

## Interview flow

1. Start on `candidate-pr`.
2. Review the diff against `main`.
3. Leave comments for correctness, privacy/security, and tests.

This repo is intentionally generic. It is not copied from any production system.

## Run tests

```bash
./gradlew test
```

If there is no local Gradle wrapper, use an installed `gradle test`.
