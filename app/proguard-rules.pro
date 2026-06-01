# ProGuard rules for Zelium app
# Keep all classes in the app package
-keep class com.zelium.** { *; }

# Keep Room entities
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao interface * { *; }
-keep @androidx.room.Database class * { *; }

# Keep data classes for serialization
-keepclassmembers class * {
    *** component*(...);
}

# Keep Hilt generated classes
-keep class ** { *; }
-keepclasseswithmembernames class * {
    native <methods>;
}

# Firebase/Firestore rules
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# Retrofit rules
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keep interface retrofit2.** { *; }
-dontwarn retrofit2.**

# OkHttp rules
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }
-dontwarn okhttp3.**

# Moshi rules
-keep class com.squareup.moshi.** { *; }
-dontwarn com.squareup.moshi.**

# Kotlin rules
-keep public class kotlin.** { public <methods>; }
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**
-keepclassmembers class kotlin.Metadata {
    public <methods>;
}

# Coroutines rules
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Keep model classes with serialization
-keep class com.zelium.domain.model.** { *; }
-keep class com.zelium.data.local.entity.** { *; }

# Remove logging in release builds
-assumenosideeffects class timber.log.Timber {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}
