# API Automation with Java

A Java practice project for making API requests with REST Assured. The current
example sends a `POST` request to the Rahul Shetty Academy Google Maps demo API.

GitHub repository: [bshubham9712/api-automation-with-java](https://github.com/bshubham9712/api-automation-with-java)

## Project contents

- `src/test/java/Basics/Basics.java` — standalone `main` method with the
  place-add request example.
- `pom.xml` — Maven dependencies.

## Technology

- Java
- Maven
- REST Assured 5.4.0
- TestNG 7.10.2
- Hamcrest 2.2

## Run the example

1. Install a JDK and Maven.
2. Open the project as a Maven project in your IDE and let Maven resolve the
   dependencies.
3. Run `Basics.Basics` as a Java application.

The current example is a starter request, not a TestNG test suite, so `mvn test`
does not execute the request.

## API

- Base URL: `https://rahulshettyacademy.com`
- Endpoint: `POST /maps/api/place/add/json`

The request uses the academy's demo service and sample data. It requires network
access, and the demo service or its expected request format may change.
