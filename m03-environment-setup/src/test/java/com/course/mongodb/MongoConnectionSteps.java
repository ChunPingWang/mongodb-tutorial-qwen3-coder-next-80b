package com.course.mongodb;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import static org.assertj.core.api.Assertions.assertThat;

public class MongoConnectionSteps {

    @Autowired
    private MongoTemplate mongoTemplate;

    private String pingResult;

    @Given("MongoDB container is running")
    public void mongodbContainerIsRunning() {
        assertThat(mongoTemplate).isNotNull();
    }

    @When("I execute a ping command")
    public void iExecutePingCommand() {
        var command = new org.springframework.data.mongodb.core.Command("{ ping: 1 }");
        var result = mongoTemplate.executeCommand(command);
        pingResult = result.toString();
    }

    @Then("it should return a successful status")
    public void itShouldReturnSuccessfulStatus() {
        assertThat(pingResult).contains("ok");
    }
}
