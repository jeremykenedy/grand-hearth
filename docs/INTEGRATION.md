# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `grand-hearth` |
| Repository | `jeremykenedy/grand-hearth` |
| Package | `com.jeremykenedy.grandhearth` |
| Dream | `com.jeremykenedy.grandhearth/.GrandDreamService` |
| Settings | `com.jeremykenedy.grandhearth/.SettingsActivity` |
| APK | `grand-hearth.apk` |
| Checksum | `grand-hearth.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.grandhearth.settings/schema` |
| Values | `content://com.jeremykenedy.grandhearth.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/grand-hearth/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `f2946460df478a9c264088fed79c4503a07ed2ea0272b58a0bfaa8af160f918c`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.grandhearth.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.grandhearth.settings/settings --bind key:s:scene --bind value:s:castle
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.grandhearth/.PreviewActivity`. API 23 is the minimum. The release APK has 45442403 bytes. Its SHA-256 digest is `9a9f48b032dee08ee23ad61cb23eab307b3c4a6eb26ba5c8bac921c4324b1823`.
