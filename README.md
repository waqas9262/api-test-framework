
Stack: Maven, JUnit 5, Rest Assured, Cucumber, WireMock, Gatling

- Functional test: src/test/java/ApiTest.java
- BDD: features + steps + RunCucumberTest
- Config: src/test/resources/config.properties (baseUrl)
- Hooks: hooks/BaseApi (baseURI + failure logging)
- Report: target/cucumber-report.html
