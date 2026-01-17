@echo off
echo Compiling project...
javac src\Main.java src\model\User.java src\service\AuthService.java src\service\ExamService.java src\service\TimerService.java src\util\InputUtil.java

echo Running application...
java -cp src Main

pause
