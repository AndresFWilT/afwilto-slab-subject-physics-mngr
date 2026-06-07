FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

RUN apt-get update -q && apt-get install -y -q unzip curl \
    && curl -fsSL https://services.gradle.org/distributions/gradle-8.12-bin.zip -o gradle.zip \
    && unzip -q gradle.zip -d /opt \
    && rm gradle.zip \
    && ln -s /opt/gradle-8.12/bin/gradle /usr/local/bin/gradle

COPY build.gradle.kts settings.gradle.kts ./
COPY src ./src
RUN gradle build -x test --no-daemon

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
