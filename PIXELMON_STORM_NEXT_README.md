# Pixelmon Storm Launcher — Next Source

This source is based on the supplied MojoLauncher source and the four supplied dependency archives. The dependency projects are vendored into the exact Gradle project paths (`glfw`, `mojoexec`, `sdl`, `NoBlocklist`) so GitHub can build from a normal repository upload without relying on Git submodule checkouts.

## Implemented in this source update

- Branded app label: Pixelmon Storm.
- Supplied Pixelmon Storm hero artwork added to the launcher home screen (portrait and landscape layouts).
- Social/Discord action now opens `https://discord.gg/JnAdcZXZV`.
- Supplied touch-control profile replaces Mojo's first-run `default.json`. Mojo's existing bootstrap copies it to the controlmap directory only when no default profile exists. The supplied profile is version 8; this Mojo source supports conversion through version 9.
- Supplied `config.yml` is bundled and copied on first bootstrap to `.minecraft/config/pixelmon/config.yml`, without overwriting an existing file.
- `pixelmon-storm/modpack.json` records the target Minecraft/Forge/Pixelmon profile and CurseForge project page.

## Not yet implemented / not verified

- This update does **not** yet implement an end-to-end CurseForge download/install wizard with live progress and resume.
- Forge 36.2.34 is not yet automatically installed by a new Pixelmon Storm workflow. Mojo's existing Forge installer component is retained, but the full orchestrated modpack flow still needs implementation and testing.
- OptiFine HD U G8 is not auto-installed. Compatibility with Forge 36.2.34 must be tested first.
- The supplied config is installed to `.minecraft/config/pixelmon/config.yml`; confirm that this is the exact config path expected by the Pixelmon build/mod that produced the reported `event setup error`. This file placement alone does not prove that error is fixed.
- Microsoft login and local profiles are inherited from MojoLauncher. Local/offline profiles are only for offline-mode servers; this source does not bypass authentication on online-mode servers.
- No APK was built or device-tested in this environment. Run the Android GitHub Actions workflow before distributing.

## Build

Use the repository's `.github/workflows/android.yml` workflow or build the `fullDebug` variant with the project's Gradle wrapper. A working Android SDK/NDK and network access for Gradle dependencies are required.

## CurseForge API key

Mojo's Gradle build already supports `CURSEFORGE_API_KEY` as an environment variable. For GitHub Actions, add it as a repository Actions secret. Do not commit the API key into the repository.

## License

MojoLauncher and each vendored dependency retain their upstream license and notice files. Review and comply with each license before redistributing a modified APK/source bundle.


## Update 1 — application identity and reproducible debug build

- Changed Android application ID to `com.pixelmonstorm.launcher` (debug suffix `.debug`).
- Removed the upstream MojoLauncher debug keystore from this fork. Debug APKs use Android Gradle's locally generated debug signing key.
- Replaced the upstream release/publishing workflow with a Pixelmon Storm debug workflow that uploads `Pixelmon-Storm-debug.apk` as a GitHub Actions artifact.
- This does not provide MojoLauncher private signing keys. Private signing keys must never be copied from another publisher; create and protect your own release keystore and store passwords as GitHub Actions secrets before producing a distributable release.

## Work delivered in pairs

**Pair 1 (this update):** independent Pixelmon Storm Android package identity; dedicated GitHub Actions debug APK workflow.

**Pair 2 (next):** end-to-end modpack download orchestration and landscape installation/progress UI. Not included yet.

No successful Android build is claimed from this environment. The workflow must run in GitHub Actions to verify compilation.
