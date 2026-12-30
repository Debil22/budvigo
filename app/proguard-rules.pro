# Add project specific ProGuard rules here.
# Keep the Aggtree inlining logic for Hilt
-keep class dagger.hilt.internal.** { *; }

# Keep generated code for Room database
-keep class androidx.room.** { *; }
