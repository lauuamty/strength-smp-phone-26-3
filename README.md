<div align="center">

# SP-SHERVAN PHONE

**A phone interface built for the Shervan SMP world.**

Minecraft Java · Fabric

</div>

---

## THE PHONE

SP-SHERVAN PHONE adds a dark AMOLED-inspired smartphone interface to Minecraft. Press **P** to open it, browse the app panels, and view your account-linked Shervan ID.

The interface uses a deep violet palette, rounded panels, and a modern phone layout.

## DOWNLOADS

| Minecraft version | Download | Build status |
| --- | --- | --- |
| 26.3 | [JAR](../../releases/tag/v0.1.0) | Compiled |
| 26.2 | [JAR](../../releases/tag/v0.1.0-mc26.2) | Compiled |
| 26.1.2 | [JAR](../../releases/tag/v0.1.0-mc26.1.2) | Compiled |
| 1.21.11 | [JAR](../../releases/tag/v0.1.0-mc1.21.11) | Compiled |

Each JAR is built for its listed Minecraft version. Do not install a JAR into a different game version.

## CURRENT FEATURE STATUS

| Feature | Status |
| --- | --- |
| Phone frame, home screen and app navigation | Available |
| Open with **P** | Available |
| Account-linked Shervan ID | Available |
| Messages and calls | UI panels only |
| Contacts | UI panel only; no saved contacts yet |
| Google and YouTube | UI panels only; no embedded browser or playback |
| Photos and camera | Not implemented |
| Phone cases | Preview panel only |
| Server-wide phone-number registry | Not implemented |

**Shervan ID:** the current prototype derives a stable identifier from the Minecraft account UUID. It is not yet the planned random nine-digit number. Offline/cracked account identity protection requires server-side authentication and is not provided by this client-only mod.

## INSTALLATION

1. Install the exact Minecraft version listed beside the JAR.
2. Install Fabric Loader for that Minecraft version.
3. Install the matching Fabric API.
4. Download the matching SP-SHERVAN PHONE JAR from Releases.
5. Put the JAR in your Minecraft `mods` folder.
6. Launch the Fabric profile and press **P** in a world.

This is a client-side mod. Each player who wants the phone interface must install it.

## BUILD FROM SOURCE

Use the matching branch for the Minecraft version you want to build. The 26.x branches use Java 25. The 1.21.11 branch targets Java 21 bytecode and uses the current Loom build runtime.

```bash
git clone https://github.com/lauuamty/strength-smp-phone-26-3.git
cd strength-smp-phone-26-3
gradle build
```

The compiled JAR is written to `build/libs/`. GitHub Actions runs a build for each supported branch.

## PROJECT NOTES

This is an early UI release. App panels are not finished online services. Real messaging, voice/video calls, embedded browsing and video playback, camera capture, and player-to-player contact delivery need additional integrations and server-side infrastructure.

## CREDITS & OWNERSHIP

**SP-SHERVAN PHONE** is the Shervan SMP edition. Original Shervan SMP branding and project assets are reserved to Shervan SMP.

PhoneLink is credited to **kagaries** where applicable. Any PhoneLink code incorporated into a distribution must retain its original MIT copyright and license notices.

---

<div align="center">

**SHERVAN SMP** · Built for the community.

</div>
