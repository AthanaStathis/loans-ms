FROM openjdk:27-ea-trixie
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} loans-mic.jar
ENTRYPOINT ["java","-jar","/loans-mic.jar"]