# ==========================================
# SNAPPRISE ProGuard / R8 Rules
# ==========================================

# --- Kotlin ---
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**

# --- Jetpack Compose ---
-dontwarn androidx.compose.**
-keep class androidx.compose.** { *; }

# --- Hilt / Dagger ---
-dontwarn dagger.**
-keep class dagger.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }
-keepclassmembers class * {
    @dagger.hilt.android.AndroidEntryPoint *;
}

# --- Room ---
-keep class * extends androidx.room.RoomDatabase { *; }
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao interface * { *; }
-dontwarn androidx.room.**

# --- NanoHTTPD ---
-keep class fi.iki.elonen.** { *; }
-dontwarn fi.iki.elonen.**

# --- ZXing ---
-keep class com.google.zxing.** { *; }
-dontwarn com.google.zxing.**

# --- GPUImage ---
-keep class jp.co.cyberagent.android.gpuimage.** { *; }
-dontwarn jp.co.cyberagent.android.gpuimage.**

# --- Coroutines ---
-dontwarn kotlinx.coroutines.**

# --- Snapprise models (keep for Room / serialization) ---
-keep class com.snapprise.core.model.** { *; }
-keep class com.snapprise.data.db.entity.** { *; }

# --- BLE protocol data classes ---
-keep class com.snapprise.lib.instaxble.** { *; }

# --- Prevent stripping BuildConfig ---
-keep class com.snapprise.BuildConfig { *; }

# --- Remove logging in release ---
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
}
