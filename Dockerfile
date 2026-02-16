FROM openjdk:17

WORKDIR /app

COPY target/school-management-system.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]
