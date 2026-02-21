package com.mtgadatadesktop;

/**
 * Fat-JAR entry point.
 *
 * When JavaFX is bundled inside a shaded JAR rather than loaded as a named
 * module, the JVM cannot detect that AppMtgaDataDesktop extends Application and will
 * throw "Error: JavaFX runtime components are missing". The fix is this thin
 * launcher that does NOT extend Application — it just calls launch() and lets
 * JavaFX bootstrap itself from the classpath native libraries it bundles.
 *
 * This class is set as Main-Class in the fat-JAR manifest.
 * It is not needed for normal Maven or IDE runs (those use AppMtgaDataDesktop directly).
 */
public class Launcher {
    public static void main(String[] args) {
        AppMtgaDataDesktop.main(args);
    }
}
