@ECHO OFF
SETLOCAL
set WRAPPER_DIR=%~dp0\.mvn\wrapper
set PROPERTIES=%WRAPPER_DIR%\maven-wrapper.properties
set JAR=%WRAPPER_DIR%\maven-wrapper.jar

IF NOT EXIST "%JAR%" (
  FOR /F "tokens=2 delims==" %%A IN ('findstr /R "^wrapperUrl=" "%PROPERTIES%"') DO set URL=%%A
  echo Downloading Maven Wrapper from %URL%
  powershell -Command "Invoke-WebRequest -Uri %URL% -OutFile '%JAR%'"
)

set MAVEN_PROJECTBASEDIR=%CD%
java -cp "%JAR%" -Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR% org.apache.maven.wrapper.MavenWrapperMain %*
