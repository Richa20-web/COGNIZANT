@echo off
echo Compiling SecretClass.java...
javac SecretClass.java

if not exist cfr.jar (
    echo Downloading CFR Decompiler JAR...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/benf/cfr/0.152/cfr-0.152.jar' -OutFile 'cfr.jar'"
)

echo Decompiling SecretClass.class...
java -jar cfr.jar SecretClass.class > decompiled_output.java

echo Decompiled code saved to decompiled_output.java
echo.
echo === Decompiled Preview ===
type decompiled_output.java
echo ==========================
