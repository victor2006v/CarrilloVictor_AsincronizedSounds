# User Guide: Asynchronized Sounds App

This application demonstrates how to load and play multiple high-quality audio files asynchronously and simultaneously using Android's `MediaPlayer` and Kotlin Coroutines.

## 📱 The App

### Visual Interface
The app uses a simple ConstraintLayout with a vertical LinearLayout containing two buttons.

**Mockup:**
```text
_________________________________
|                               |
|       Asynchronized Sounds    |
|_______________________________|
|                               |
|       [ PLAY ASEREJE ]        |
|                               |
|       [ PLAY I'M BLUE ]       |
|                               |
|_______________________________|
```

![App UI](images/app.png)

## 📋 Logcat Documentation

Logcat is used to verify that the sounds are loading **asynchronously** (without blocking the UI) and **simultaneously**.

### Monitoring the Flow
1.  Open Logcat and filter by `AsyncSounds`.
2.  Observe the timestamps to confirm that the UI remains responsive while the "Preparing" logs appear.

**Visual Logcat Mockup:**

![Logcat Trace](images/logcat.PNG)


## 🛠 Technical Implementation
- **Asynchronous**: Uses `prepareAsync()` so the app doesn't "freeze" while loading 5MB+ files.
- **Simultaneous**: Multiple `MediaPlayer` instances allow audio layering.
- **Cleanup**: Resources are released in `onDestroy()` to save battery and memory.
