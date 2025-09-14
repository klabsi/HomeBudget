FROM eclipse-temurin:21

COPY . .

RUN chmod +x ./gradlew && ./gradlew bootJar

ENTRYPOINT java -Dspring.datasource.username=${DB_USERNAME} -Dspring.datasource.password=${DB_PASSWORD}
-jar ../../../build/libs/HomeBudget-1.0-SNAPSHOT.jar