@ECHO OFF
SETLOCAL

SET MVNW_VERBOSE=%MVNW_VERBOSE%
IF "%MVNW_VERBOSE%"=="" SET MVNW_VERBOSE=false

SET MVNW_DIR=%~dp0
SET WRAPPER_DIR=%MVNW_DIR%.mvn\wrapper
SET WRAPPER_PROPERTIES=%WRAPPER_DIR%\maven-wrapper.properties
SET WRAPPER_JAR=%WRAPPER_DIR%\maven-wrapper.jar

FOR /F "usebackq tokens=1,2 delims==" %%A IN ("%WRAPPER_PROPERTIES%") DO (
  IF "%%A"=="distributionUrl" SET DISTRIBUTION_URL=%%B
  IF "%%A"=="wrapperUrl" SET WRAPPER_URL=%%B
)

IF "%WRAPPER_URL%"=="" SET WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar

IF NOT EXIST "%WRAPPER_JAR%" (
  IF "%MVNW_VERBOSE%"=="true" ECHO Downloading Maven wrapper from %WRAPPER_URL%
  powershell -NoProfile -ExecutionPolicy Bypass -Command "& { (New-Object System.Net.WebClient).DownloadFile('%WRAPPER_URL%', '%WRAPPER_JAR%') }"
  IF ERRORLEVEL 1 (
    ECHO Error: unable to download the Maven wrapper
    EXIT /B 1
  )
)

SET JAVA_EXE=java
IF NOT "%JAVA_HOME%"=="" SET JAVA_EXE=%JAVA_HOME%\bin\java

"%JAVA_EXE%" -jar "%WRAPPER_JAR%" -Dmaven.multiModuleProjectDirectory="%MVNW_DIR%" %*
ENDLOCAL
