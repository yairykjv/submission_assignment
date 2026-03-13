FROM eclipse-temurin:11-jre
COPY target/submission_assignment*.jar /usr/src/submission_assignment.jar
COPY src/main/resources/application.properties /opt/conf/application.properties
CMD ["java", "-jar", "/usr/src/submission_assignment.jar", "--spring.config.location=file:/opt/conf/application.properties"]