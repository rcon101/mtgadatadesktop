#!/bin/bash
# buildNative.sh
#
# Compiles the project in WSL, then launches it using the native Windows JDK.
# This avoids WSLg's virtual GPU and runs JavaFX with Direct3D (the real GPU),
# giving proper framerate, cursor, and font rendering.
#
# Requirements:
#   - Maven (WSL):   sudo apt install maven
#   - JDK 24+ (Windows): already installed at C:\Program Files\Java\jdk-24
#
# Usage:
#   ./buildNative.sh            Launch the app
#   ./buildNative.sh --silent   Launch without a console window (javaw.exe)

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

# ---------------------------------------------------------------------------
# Configuration
# ---------------------------------------------------------------------------
JAVAFX_VERSION="21.0.5"
WIN_JAVA="/mnt/c/Program Files/Java/jdk-24/bin/java.exe"
WIN_JAVAW="/mnt/c/Program Files/Java/jdk-24/bin/javaw.exe"
MAIN_CLASS="com.mtgadatadesktop.AppMtgaDataDesktop"
M2="$HOME/.m2/repository/org/openjfx"

# JavaFX modules needed at runtime
JAVAFX_MODULES=(
    "javafx-base"
    "javafx-graphics"
    "javafx-controls"
    "javafx-fxml"
)

# ---------------------------------------------------------------------------
# Step 1: Compile in WSL + resolve Windows-platform JavaFX jars into .m2
# ---------------------------------------------------------------------------
echo "[1/3] Compiling and resolving Windows JavaFX jars..."
mvn compile -q
# dependency:resolve downloads runtime-scoped deps (the win-classified jars)
mvn dependency:resolve -Pnative-windows -q

# ---------------------------------------------------------------------------
# Step 2: Verify Windows JavaFX jars are present in .m2 cache
# ---------------------------------------------------------------------------
echo "[2/3] Verifying Windows JavaFX jars..."
WIN_MODULE_PATH=""
for module in "${JAVAFX_MODULES[@]}"; do
    jar="$M2/${module}/${JAVAFX_VERSION}/${module}-${JAVAFX_VERSION}-win.jar"
    if [[ ! -f "$jar" ]]; then
        echo "ERROR: Missing Windows jar: $jar"
        echo "       Try: mvn compile -Pnative-windows"
        exit 1
    fi
    # Build Windows-style module path using UNC (\\wsl.localhost\Ubuntu\...)
    win_jar=$(wslpath -w "$jar")
    if [[ -z "$WIN_MODULE_PATH" ]]; then
        WIN_MODULE_PATH="$win_jar"
    else
        WIN_MODULE_PATH="${WIN_MODULE_PATH};${win_jar}"
    fi
done

WIN_CLASSES=$(wslpath -w "$SCRIPT_DIR/target/classes")

# ---------------------------------------------------------------------------
# Step 3: Launch via Windows JDK (Direct3D, native GPU)
#
# Prism rendering flags:
#   d3d,sw     Prefer Direct3D 9 (native Windows GPU), fall back to software.
#              Use es2 instead if you have a GL-only GPU.
#   vsync=true Cap rendering to display refresh rate (eliminates tearing).
#   lcdtext    LCD subpixel antialiasing — crisp text on Windows displays.
# ---------------------------------------------------------------------------
echo "[3/3] Launching on Windows (JDK 24, Direct3D)..."

if [[ "$1" == "--silent" ]]; then
    JAVA_EXE="$WIN_JAVAW"   # no console window
else
    JAVA_EXE="$WIN_JAVA"    # console window shows stdout/stderr here
fi

"$JAVA_EXE" \
    --module-path "$WIN_MODULE_PATH" \
    --add-modules javafx.controls,javafx.fxml \
    -Dprism.order=d3d,sw \
    -Dprism.vsync=true \
    -Dprism.lcdtext=true \
    -cp "$WIN_CLASSES" \
    "$MAIN_CLASS"
