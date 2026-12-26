# AA DateTime

AA DateTime is a custom Automation Anywhere package that adds Date Time actions for bots:

- **Get current UTC time** returns the current UTC DateTime.


## Requirements

- Java 11
- The package SDK libraries required by the Gradle build in the `libs` directory

## Build

From the repository root, run the command for your system.

Windows (PowerShell or Command Prompt):

```powershell
.\gradlew.bat clean build shadowJar
```

Linux, macOS or Git Bash:

```bash
./gradlew clean build shadowJar
```

The Gradle wrapper downloads and uses the configured Gradle version. The package JAR to upload to the Control Room is written to `build/libs/`.

## Version and releases

The package version is set in `build.gradle`, not in `package.template`. The build fills in the version, group, author and artifact name there.

- **Local and `main` builds** use the default version plus the build time, for example `1.0.0-20261226-161533`.
- **Releases** take their version from the tag. Pushing the tag `v1.1.0` builds version `1.1.0` and publishes `Custom.DateTime-1.1.0.jar` as a GitHub release.

Use three numbers in a tag (`v1.1.0`). A tag with a suffix, such as `v1.1.0-rc.1`, is published as a pre-release.
