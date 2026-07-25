# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Keep ExoPlayer classes
-keep class androidx.media3.** { *; }
-keep class com.google.android.exoplayer2.** { *; }

# Keep Firebase classes
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# Keep Hilt classes
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.android.HiltApplication { *; }

# Keep Room entities
-keep class com.beat.play.data.local.entity.** { *; }

# Keep model classes
-keep class com.beat.play.data.model.** { *; }
-keep class com.beat.play.data.remote.dto.** { *; }

# Keep serialization classes
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes Exceptions

# Coil
-keep class coil.** { *; }

# Kotlin Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
