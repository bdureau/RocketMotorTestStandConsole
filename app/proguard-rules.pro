# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   https://developer.android.com/build/shrink-code

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# ---------------------------------------------------------------------------------------------
# Keep the line numbers in the crash reports of the Play Console
# (uses the mapping.txt included in the .aab)
# ---------------------------------------------------------------------------------------------
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
-keepattributes Signature,*Annotation*,InnerClasses,EnclosingMethod

# ---------------------------------------------------------------------------------------------
# Rules for the release build (minifyEnabled true).
# The local libraries below are kept entirely: some of them use reflection or are only
# referenced from code that R8 cannot fully analyse (USB drivers chosen at run time).
# ---------------------------------------------------------------------------------------------

# AFreeChart (charts on Android < 8)
-keep class org.afree.** { *; }
-dontwarn org.afree.**

# MPAndroidChart
-keep class com.github.mikephil.charting.** { *; }
-dontwarn com.github.mikephil.charting.**

# USB serial library (felhr)
-keep class com.felhr.** { *; }
-dontwarn com.felhr.**

# Okio: ships its own R8 rules, no need to keep it entirely (lets R8 optimise it)
-dontwarn okio.**

# Physicaloid (firmware upload)
-keep class com.physicaloid.** { *; }
-dontwarn com.physicaloid.**

# ViewTooltip
-keep class com.github.florent37.viewtooltip.** { *; }
-dontwarn com.github.florent37.viewtooltip.**

# ---------------------------------------------------------------------------------------------
# Application code
# ---------------------------------------------------------------------------------------------

# Serializable classes (saved data / passed between activities)
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    !static !transient <fields>;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# Methods called from XML layouts (android:onClick="...")
-keepclassmembers class * extends android.app.Activity {
    public void *(android.view.View);
}

# Native methods (JNI)
-keepclasseswithmembernames class * {
    native <methods>;
}

# If a release build crashes on one of the app's own classes, uncomment:
# -keep class com.rocketmotorteststand.** { *; }
