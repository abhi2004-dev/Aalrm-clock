<div align="center">

# ⏰ CODSOFT Alarm 

**A sleek, resilient, and fully functional native Android Alarm Clock built from the ground up.**

[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-7F52FF?style=for-the-badge&logo=kotlin)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-SDK_34-3DDC84?style=for-the-badge&logo=android)](https://developer.android.com/)
[![Gradle](https://img.shields.io/badge/Gradle-8.5-02303A?style=for-the-badge&logo=gradle)](https://gradle.org/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

<br>

*Built exclusively via CLI & PowerShell — No heavy IDEs, just raw code and terminal power.* ⚡

</div>

---

## 📱 Interface Showcase

A modern, dark-themed UI designed for maximum readability and a premium user experience.

<div align="center">
  <table>
    <tr>
      <td align="center"><b>Dashboard</b></td>
      <td align="center"><b>Alarm Settings</b></td>
      <td align="center"><b>Time Picker</b></td>
      <td align="center"><b>Ringtone Selection</b></td>
      <td align="center"><b>Active Alarm</b></td>
    </tr>
    <tr>
      <td><img src="screenshots/home.jpg" alt="Home Dashboard" width="180"/></td>
      <td><img src="screenshots/set.jpg" alt="Alarm Settings Dialog" width="180"/></td>
      <td><img src="screenshots/clock.jpg" alt="Clock Time Picker" width="180"/></td>
      <td><img src="screenshots/ringtone.jpg" alt="Custom Ringtone Selection" width="180"/></td>
      <td><img src="screenshots/result.jpg" alt="Ringing Screen" width="180"/></td>
    </tr>
  </table>
</div>

---

## ✨ Core Features

*   **Dark-Mode First:** Beautiful, high-contrast UI tailored for night-time visibility.
*   **Precision Scheduling:** Utilizes Android's `AlarmManager` with `setExactAndAllowWhileIdle` for guaranteed background execution, even in Doze mode.
*   **Custom Audio Selection:** Full integration with the native Android Media Provider, allowing users to select default ringtones or custom music files.
*   **Persistent State:** Alarms, labels, and toggles are instantly serialized and saved locally via `SharedPreferences` + `Gson`.
*   **Seamless Hardware Integration:** Custom vibrations bound to the `VIBRATOR_SERVICE` utilizing safe-call null handling to prevent hardware crashes.
*   **Full-Screen Intents:** Wakes the device and forces the ringing screen to the foreground, bypassing lock screens.

---

## 🛠️ Tech Stack & Architecture

This project was built focusing on a lightweight footprint, abandoning standard IDE generation for manual dependency injection and manifest configuration.

*   **Language:** Kotlin
*   **UI Framework:** Native Android XML (Views)
*   **Build System:** Gradle (Wrapper 8.5)
*   **Components:** `BroadcastReceiver`, `PendingIntent`, `AlertDialog`, `RecyclerView`
*   **Data Serialization:** Google Gson

---

## 🚀 Quick Start (CLI Edition)

Want to compile and push this to your device without opening Android Studio? Here is the pure terminal workflow.

### Prerequisites
*   Java JDK 17+
*   Android SDK & `adb` configured in your system `PATH`
*   A physical Android device connected with **USB Debugging enabled**.

### Build & Deploy

**1. Clone the repository**
```powershell
git clone [https://github.com/yourusername/CODSOFT_alarm.git](https://github.com/yourusername/CODSOFT_alarm.git)
cd CODSOFT_alarm
```

**2. Compile the debug APK using Gradle**
```powershell
.\gradlew installDebug
```

**3. Launch the app instantly on your connected device**
```powershell
adb shell am start -n "com.codsoft.alarm/.MainActivity"
```

---

## 🧠 What I Learned

Building this project without relying on Android Studio's automated UI tools forced a deep dive into how the Android OS actually links resources. I tackled:

*   **AAPT Resource Linking:** Manually configuring `AndroidManifest.xml` and material design color paths.
*   **SDK Alignment:** Debugging Java VM mismatches (Java 25 vs 17) and aligning them with the Gradle daemon.
*   **Lifecycle Management:** Handling `NullPointerExceptions` during media playback destruction by implementing safe-calls (`?.let`) and explicit Activity routing (`FLAG_ACTIVITY_CLEAR_TOP`).

---

<div align="center">
  <br><br>
  <i>With passion,</i><br>
  <i>- Abhi</i>
</div>