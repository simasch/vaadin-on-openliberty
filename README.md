# Vaadin on OpenLiberty

This project demonstrates how to run a Vaadin application on OpenLiberty.

## Project Structure

- `src/main/java/ch/martinelli/demo/ui/MainView.java`: The main Vaadin view
- `src/main/java/ch/martinelli/demo/ui/VaadinApplication.java`: The Vaadin servlet initializer
- `src/main/java/ch/martinelli/demo/rest/RestApplication.java`: The REST application (not used in this demo)
- `src/main/liberty/config/server.xml`: OpenLiberty server configuration

## Running the Application

To run the application in development mode:

```bash
./mvnw liberty:dev
```

This will start the OpenLiberty server and the Vaadin development server. The application will be available at http://localhost:9080.

## Building for Production

To build the application for production:

```bash
./mvnw clean package -Pproduction
```

This will create a WAR file in the `target` directory that can be deployed to an OpenLiberty server.

## Running in Docker

The project includes a Dockerfile that can be used to run the application in a Docker container:

```bash
# Build the application
./mvnw clean package -Pproduction

# Build the Docker image
docker build -t vaadin-on-openliberty .

# Run the Docker container
docker run -p 9080:9080 vaadin-on-openliberty
```

The application will be available at http://localhost:9080.

## Additional Resources

- [Vaadin Documentation](https://vaadin.com/docs)
- [OpenLiberty Documentation](https://openliberty.io/docs/)