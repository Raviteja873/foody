# Foody

Java Servlet/JSP food ordering application with MySQL and BCrypt authentication.

## Build with Maven

Requirements: JDK 21 and Maven 3.9.x. The project uses Jakarta Servlet 6.0 (Tomcat 10.1), MySQL Connector/J and jBCrypt. Maven downloads the dependencies; no machine-specific JAR paths or prebuilt WAR is needed.

```bash
mvn -B clean verify
```

The build produces `target/foody.war`. The existing utility classes under `src/main/java/com/tap/util` are manual database examples, not automated unit tests; this pipeline does not require a database to compile and package.

## Jenkins

1. Configure a Linux Jenkins agent with JDK 21 and Maven available on PATH.
2. Create a Pipeline job and select **Pipeline script from SCM**.
3. Set SCM to Git, repository URL to `https://github.com/Raviteja873/foody.git`, branch to `*/main`, and script path to `Jenkinsfile`.
4. Click Build Now. The pipeline checks out the code, runs Maven verification and archives `target/foody.war`.

The pipeline builds and archives the artifact. Deployment requires a target Tomcat host or Docker host and is not automatic yet.

## Run or deploy

Provision the existing Foody MySQL schema and data separately; this repository does not contain a database initialization script. Set these variables in the Tomcat runtime environment (not only during the Jenkins build):

| Variable | Description |
| --- | --- |
| DB_URL | JDBC URL, defaults to `jdbc:mysql://localhost:3306/foody`. Use a reachable MySQL host for containers or remote servers. |
| DB_USERNAME | Application database account; required. |
| DB_PASSWORD | Database password; required. |

Use a dedicated least-privilege database user. Keep credentials in your runtime secret manager or environment configuration, never in Git. Rotate any credentials previously committed to this repository.

To deploy to Tomcat 10.1 running on Java 21, copy the built WAR to its webapps directory. For Docker:

```bash
mvn -B clean verify
docker build -t foody:local .
# Supply runtime secrets through an untracked, protected .env file.
docker run --rm -p 8080:8080 --env-file .env foody:local
```

The image deploys the WAR as ROOT (port 8080). Configure the MySQL JDBC URL to reach the database from inside the container. Import the project into Eclipse as an existing Maven project to refresh dependencies.
