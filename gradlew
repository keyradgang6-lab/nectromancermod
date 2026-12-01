#!/bin/sh
# Gradle wrapper bootstrap. Run with: ./gradlew build
APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
if [ -n "$JAVA_HOME" ]; then JAVACMD="$JAVA_HOME/bin/java"; else JAVACMD=java; fi
if [ ! -f "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" ]; then
  echo "Gradle wrapper JAR is not included in this source archive." >&2
  echo "Install Gradle 8.10.2+ and run: gradle wrapper --gradle-version 8.10.2" >&2
  exit 1
fi
exec "$JAVACMD" -classpath "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
