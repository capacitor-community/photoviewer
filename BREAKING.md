# Breaking Changes

This is a comprehensive list of the breaking changes introduced in the major version releases.

## Versions

- [Version 9.x.x](#version-9xx)

## Version 9.x.x

### Capacitor 9

This plugin now supports **Capacitor 9**. The minimum Android SDK version is **26** and the iOS deployment target is **16.0**. Ensure your project meets these requirements before upgrading.

### Android setup

The plugin no longer needs the Kotlin Gradle plugins and data binding in your app. Remove the following from your app: the `kotlin-android` and `kotlin-kapt` plugins, the `dataBinding` build feature, the `kotlin-gradle-plugin` classpath, `ext.kotlin_version` and the `core-ktx` and `kotlin-stdlib-jdk7` dependencies. A Capacitor 9 app does not build with the `kotlin-android` plugin.
