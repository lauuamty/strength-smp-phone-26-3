<div align="center">

# SP-SHERVAN PHONE

**A phone interface built for the Shervan SMP world.**

Minecraft Java · Fabric · 26.3

</div>

---

## THE PHONE

SP-SHERVAN PHONE brings a modern, dark AMOLED-inspired phone interface into Minecraft. Open it in-game, move between app screens, view your account-linked Shervan ID, and keep a simple local contacts list.

Designed around a deep violet palette, rounded panels, and a clean phone layout — not a pixel-art handset.

## CURRENT BUILD

| Component | Status |
| --- | --- |
| Phone interface and home screen | Available |
| Open phone with **P** | Available |
| App navigation | Available |
| Account-linked Shervan ID | Available |
| Local contacts list | Available |
| Case showcase | Preview UI |
| Messages and calls | Not connected |
| Google and YouTube | App panels only |
| In-game camera and photo gallery | Not implemented |
| Server-wide contact sync | Not implemented |

**Your Shervan ID:** the current prototype derives a stable identifier from the Minecraft account UUID. It is not yet the planned random nine-digit number, and offline/cracked account identity protection is not provided by this client-only build.

## INSTALLATION

1. Install **Minecraft Java 26.3**.
2. Install **Fabric Loader 0.20.1 or newer**.
3. Install the matching **Fabric API**.
4. Download the `sp-shervan-phone` JAR from the latest release.
5. Place the JAR in your Minecraft `mods` folder.
6. Launch the Fabric 26.3 profile and press **P** in a world.

This is a client-side mod. Every player who wants the interface must install it.

## DOWNLOADS

Get the compiled JAR from the **Releases** section:

[Latest release](../../releases/latest)

Builds are version-specific. Only Minecraft 26.3 is currently targeted; other Minecraft versions will be listed here only after they have their own successful builds and testing.

## BUILD FROM SOURCE

Requirements: Java 25 and Git.

```bash
git clone https://github.com/lauuamty/strength-smp-phone-26-3.git
cd strength-smp-phone-26-3
gradle build
```

The compiled JAR is created in `build/libs/`.

GitHub Actions also builds the project on pushes to `main`. CI artifacts are temporary build downloads; use Releases for versioned downloads.

## PROJECT NOTES

This release is an early interface prototype. The app panels are not presented as finished services. Real messaging, calls, embedded browsing/video, camera capture, and cross-player contact delivery need additional client integrations and server-side infrastructure.

## CREDITS & OWNERSHIP

**SP-SHERVAN PHONE** is the Shervan SMP edition. Original Shervan SMP branding and project assets are reserved to Shervan SMP.

PhoneLink is credited to **kagaries** where applicable. Any PhoneLink code incorporated into a distribution must retain its original MIT copyright and license notices.

---

<div align="center">

**SHERVAN SMP** · Built for the community.

</div>
