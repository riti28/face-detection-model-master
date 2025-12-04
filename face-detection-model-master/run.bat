@echo off

echo COMPILING JAVA FILES...
javac -cp "lib\opencv-4120.jar;src" src\App.java src\FaceDetection.java src\Main.java

if %errorlevel% neq 0 (
    echo COMPILATION FAILED!
    pause
    exit /b
)

echo RUNNING PROGRAM...
java -cp "lib\opencv-4120.jar;src" -Djava.library.path="." Main

echo PROGRAM FINISHED
pause


