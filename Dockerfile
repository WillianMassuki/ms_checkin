# ==========================
# Etapa de Build
# ==========================
FROM eclipse-temurin:25-jdk AS builder

WORKDIR /app

# Copia primeiro o pom para aproveitar cache
COPY pom.xml .

# Baixa dependências
RUN chmod +x mvnw || true
RUN apt-get update && apt-get install -y maven
RUN mvn dependency:go-offline

# Copia o restante do projeto
COPY src ./src

# Gera o jar
RUN mvn clean package -DskipTests

# ==========================
# Etapa de Execução
# ==========================
FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]