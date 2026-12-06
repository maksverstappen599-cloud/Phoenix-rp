-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**
-dontusemixedcaseclassnames
-dontskipnonpubliclibraryclasses
-verbose

-keepclasseswithmembernames class com.nvidia.devtech.*, com.wardrumstudios.utils.*, com.blackbear.game.*

-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase

-keep class com.example.vicky.androidui.Model.** {*;}

-keep public class com.nvidia.devtech.NvEventQueueActivity* { *; }
-keep public class com.nvidia.devtech.NvAPKFile* { *; }
-keep public class com.nvidia.devtech.NvAPKFileHelper* { *; }
-keep public class com.nvidia.devtech.NvUtil* { *; }
-keep public class com.blackrussia.launcher** { *; }

-keep public class com.wardrumstudios.utils.* { *; }