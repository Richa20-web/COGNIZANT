@echo off
echo Creating 'mods' directory...
if not exist mods mkdir mods

echo Compiling com.utils...
javac -d mods/com.utils com.utils\module-info.java com.utils\com\utils\StringUtils.java

echo Compiling com.greetings...
javac --module-path mods -d mods/com.greetings com.greetings\module-info.java com.greetings\com\greetings\Main.java

echo Running the application modularly...
java --module-path mods -m com.greetings/com.greetings.Main

echo Done.
