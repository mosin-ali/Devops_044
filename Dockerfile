
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app


COPY Calculate.java /app/Calculate.java

RUN javac Calculate.java


CMD ["java", "Calculate"]

