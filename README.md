# Beast – Android app with a PHP backend

**Personal project (2015–2017)**

`Java` · `Android SDK` · `XML` · `PHP` · `MySQL` · `Client–server architecture`

## Background

Beast was one of my first software projects. I built it independently before studying psychology and before generative AI was available.

The idea was to use a hypnosis session to associate a cue from the app with a state such as focus. Later, the same cue was meant to help bring that state back through autosuggestion.

In my early tests, I got the impression that the cue could work as an anchor. For most people, the effect seemed small given the effort involved in a hypnosis session and then using the app. I found the idea most promising with the few people who responded particularly strongly to hypnotic suggestions. In those cases, I observed a much stronger effect.

I taught myself the tools as I worked on the project. I was especially interested in getting the Android app to talk to a server and keeping previously unlocked modules available offline.

## What the app did

- Let users choose a state such as focus, relaxation, or motivation
- Ran a timed sequence with a countdown and a self-assessment
- Supported registration and server-side account management
- Unlocked modules by level and saved the unlock code on the device
- Reported the installed version to the server and checked separately for updates

Beast was an experimental prototype. The self-assessment captured how participants felt after using it.

<img src="docs/beast-zustand.png" width="300" alt="Emulator screenshot of the focus module, showing its description and duration setting">

*The focus module in the offline demo, captured in an Android emulator.*

## Architecture

The native app uses Java and Android XML layouts. `MainActivity` and the navigation drawer connect the screens. The module screens use `CountDownTimer` to run the timed sequences. The client sent registration and version data as form fields and read the PHP responses as JSON.

The PHP/MySQL backend handled registration, user levels, and version reports. An admin screen in the Android app listed users and allowed their levels to be changed through a PHP endpoint.

I was also curious about how an app could handle its own updates. Since Beast was meant to be distributed outside Google Play, I integrated CWAC Updater. On launch, the app could check for a new version, download the APK, and prompt the user to install it.

For offline use, the app combined part of the device identifier with a level-specific factor to create an unlock code. If the server was unavailable, the app used the saved code to recover the previously unlocked level. This was a simple encoding scheme for the prototype. Secure authorization would require server-side safeguards.

```mermaid
flowchart LR
    Client["Android app: registration, modules, and admin"] -->|HTTP form data| Backend["PHP endpoints"]
    Backend -->|JSON and user level| Client
    Backend --> DB[("MySQL")]
    Client -->|Write and read unlock code| Local["Local file"]
```

## What I learned

Beast was my introduction to native Android development, writing server endpoints, managing user accounts in a database, and designing for offline use. It was an early example of how I like to work. I start with an idea and learn the tools I need to build it.

## Repository status

| Path | Contents |
| --- | --- |
| [app/src/main](app/src/main) | Java source, Android XML layouts, and resources |
| [backend](backend) | Archived PHP source with an example configuration |
| [THIRD_PARTY.md](THIRD_PARTY.md) | Libraries and licensing notes |

In the archived app, choose **Offline-Demo öffnen → Module** (Open offline demo → Modules). The demo modules are available immediately. Registration, server requests, uploads, and the update service are disabled. The archived PHP scripts reject web requests. The complete MySQL schema is missing from the archive.

I used AI assistance in 2026 to document and prepare the source for GitHub. That work moved hard-coded database credentials to environment variables and prepared an offline demo for the portfolio.

### Original development environment

| Component | Version |
| --- | --- |
| Gradle | 3.3 |
| Android Gradle Plugin | 2.3.0 |
| Android SDK | 25 |
| Android Build Tools | 25.0.0 |
| AppCompat | 21.0.3 |
| Java | JDK 8 |

A locally packaged offline demo ran in an Android emulator. The APK used for the screenshot targeted API 24. The source still targets the original API level, 21. A complete Gradle Wrapper build could not be verified in the archival environment.
