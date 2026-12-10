# Medicare Appointment App

Java and XML Android prototype for browsing medical specialties. This repository records the project before the Phase 1 recovery work.

## Local build inputs

Use JDK 17 to run the Gradle 8.13 wrapper with Android SDK 36. The app compiles with Java 11 and uses the application ID `com.example.appoinment`.

The original workspace supplies two local inputs that a fresh checkout requires before it can build:

- A Firebase Android client configuration for `com.example.appoinment` at `app/google-services.json`.
- The original artwork in the density-qualified `app/src/main/res/drawable-*` directories and the avatar at `app/src/main/res/drawable/_329810.jpg`, obtained from an authorized local copy.

With those inputs present, open the project in Android Studio or run `gradlew.bat :app:assembleDebug` on Windows.

## Tutorial provenance

The local reference bundle points to UiLover's [Build a Appointment App with Java & Firebase in Android Studio](https://youtu.be/iEth3HD8-l8). Redistribution permissions for the reference bundle, dataset, and artwork are unverified. Those files stay local pending permission or replacement with assets that can be shared.
