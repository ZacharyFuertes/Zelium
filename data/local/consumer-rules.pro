# Consumer ProGuard rules for data:local module
-keep class com.zelium.data.local.entity.** { *; }
-keep class com.zelium.data.local.dao.** { *; }
-keep class com.zelium.data.local.database.** { *; }

# Keep Room generated classes
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Dao interface * { *; }
-keep @androidx.room.Database class * { *; }

# Type converters
-keepclassmembers class ** extends androidx.room.TypeConverter {
    <init>(...);
    *;
}
