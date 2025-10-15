FROM eclipse-temurin:21

COPY . .

RUN chmod +x ./gradlew && ./gradlew bootJar

ENTRYPOINT java -Dspring.profiles.active=${PROFILE} -Dencryptor.password=${ENCRYPTOR} -jar ../../../build/libs/HomeBudget-1.0-SNAPSHOT.jar