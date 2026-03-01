package org.example.helloworldapp;

public class HelloWorldActivitiesImpl implements HelloWorldActivities {

  @Override
  public String composeGreeting(String name) {
    return "Hello " + name + "!";
  }
}
