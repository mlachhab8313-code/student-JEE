# ── Étape 1 : Compiler avec Maven ──────────────────────
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -q        # Télécharger les dépendances
COPY src ./src
RUN mvn clean package -DskipTests -q   # Créer le fichier WAR

# ── Étape 2 : Lancer avec Tomcat ───────────────────────
FROM tomcat:10.1-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY --from=build /app/target/gestion-etudiants.war \
                  /usr/local/tomcat/webapps/ROOT.war
ENV JPDA_ADDRESS=*:5005
ENV JPDA_TRANSPORT=dt_socket
EXPOSE 8080 5005
CMD ["catalina.sh", "jpda", "run"]
