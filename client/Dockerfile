FROM openjdk:17-jdk-slim
WORKDIR /app
COPY . .
RUN javac -d . $(find . -name "*.java")
CMD ["java", "com.example.client.Client"]
