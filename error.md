S C:\Users\abhis\Desktop\CODSOFT_alarm> .\gradlew installDebug

> Task :app:compileDebugKotlin
w: file:///C:/Users/abhis/Desktop/CODSOFT_alarm/app/src/main/java/com/codsoft/alarm/AlarmRingingActivity.kt:35:45 'VIBRATOR_SERVICE: String' is deprecated. Deprecated in Java
w: file:///C:/Users/abhis/Desktop/CODSOFT_alarm/app/src/main/java/com/codsoft/alarm/AlarmRingingActivity.kt:36:18 'vibrate(LongArray!, Int): Unit' is deprecated. Deprecated in Java
w: file:///C:/Users/abhis/Desktop/CODSOFT_alarm/app/src/main/java/com/codsoft/alarm/MainActivity.kt:37:42 'getParcelableExtra(String!): T?' is deprecated. Deprecated in Java

> Task :app:installDebug FAILED
Skipping device 'HUZLZ9PNQKBEROBY' (HUZLZ9PNQKBEROBY): Device is UNAUTHORIZED,
    see http://d.android.com/tools/help/adb.html#Enabling.

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:installDebug'.
> com.android.builder.testing.api.DeviceException: No online devices found.

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights.
> Get more help at https://help.gradle.org.

BUILD FAILED in 8s
32 actionable tasks: 10 executed, 22 up-to-date
PS C:\Users\abhis\Desktop\CODSOFT_alarm> adb shell am start -n "com.codsoft.alarm/.MainActivity"


