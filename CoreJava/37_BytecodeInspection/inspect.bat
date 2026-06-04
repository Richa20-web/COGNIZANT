@echo off
echo Compiling BytecodeDemo.java...
javac BytecodeDemo.java

echo Inspecting bytecode with javap...
javap -c BytecodeDemo > bytecode_output.txt

echo Bytecode written to bytecode_output.txt
echo Showing a preview of calculate() bytecode:
echo --------------------------------------------------
findstr /N /R ".*" bytecode_output.txt
echo --------------------------------------------------
echo Full details can be reviewed in bytecode_output.txt
