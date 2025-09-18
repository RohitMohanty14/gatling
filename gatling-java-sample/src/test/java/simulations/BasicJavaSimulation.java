package simulations;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class BasicJavaSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
            .baseUrl("https://jsonplaceholder.typicode.com") // API base
            .acceptHeader("application/json");

    ScenarioBuilder scn = scenario("UserLoginAndProfile")
            .exec(
                    http("Login Request")
                            .post("/posts")
                            .body(StringBody("{\"username\":\"testuser\",\"password\":\"testpass\"}")).asJson()
                            .check(status().is(201))
            )
            .pause(1)
            .exec(
                    http("Get User Profile")
                            .get("/users/1")
                            .check(status().is(200))
            );

    {
        setUp(
                scn.injectOpen(rampUsers(10).during(5))
        ).protocols(httpProtocol);
    }
}
