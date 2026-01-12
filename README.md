## Android Screen Capture Detector
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)
---

This library allows your app to detect when a user takes a screenshot while your app is visible, using safe, Play-Store-compliant APIs.

### Features

- Detect screenshots in real time
- Works on Android 10 → Android 15
- No private or restricted APIs
- Play Store safe
- Lightweight & fast
- Simple callback-based API
- Duplicate screenshot filtering
- Background-thread safe
- Activity memory-leak safe

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_ScreenCaptureDetector:1.0.1'
	}
```

---

### Required Permissions

```xml
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
```

### Usage

Initialize the detector
```kotlin
private lateinit var screenshotDetector: ScreenshotDetector
screenshotDetector = ScreenshotDetector(this) { path ->
    Log.d("Screenshot", "Screenshot detected: $path")

    runOnUiThread {
        Toast.makeText(
            this,
            "Screenshot detected!",
            Toast.LENGTH_SHORT
        ).show()
    }
}
```

Start & stop detection (Lifecycle-safe)
```kotlin
override fun onResume() {
    super.onResume()
    screenshotDetector.start()
}

override fun onPause() {
    super.onPause()
    screenshotDetector.stop()
}
```

---

### Basic Usage

```kotlin
class MainActivity : AppCompatActivity() {
    private lateinit var detector: ScreenshotDetector
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        requestPermission()
        detector = ScreenshotDetector(this) { path ->
            Log.d("Screenshot", "Detected: $path")

            runOnUiThread {
                Toast.makeText(
                    this@MainActivity,
                    "Screenshot detected!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    }
    override fun onResume() {
        super.onResume()
        detector.start()
    }

    override fun onPause() {
        super.onPause()
        detector.stop()
    }
    private fun requestPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(
                    arrayOf(Manifest.permission.READ_MEDIA_IMAGES),
                    100
                )
            }
        } else {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(
                    arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                    101
                )
            }
        }
    }


}
```

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
