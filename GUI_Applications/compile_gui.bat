@echo off
echo Compiling all GUI programs...
cd gui
for %%f in (*.java) do (
    echo Compiling %%f
    javac %%f 2>nul
)
echo Done! Run any class with: java ClassName
pause
