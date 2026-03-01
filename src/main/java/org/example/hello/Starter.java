package org.example.hello;

import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;

public class Starter {

  static void main() {
    WorkflowServiceStubs service = WorkflowServiceStubs.newLocalServiceStubs();
    WorkflowClient client = WorkflowClient.newInstance(service);

    SayHelloWorkflow workflow =
        client.newWorkflowStub(
            SayHelloWorkflow.class,
            WorkflowOptions.newBuilder()
                .setWorkflowId("say-hello-workflow-id")
                .setTaskQueue("my-task-queue")
                .build());

    String greeting = workflow.sayHello("Temporal");
    System.out.println("Workflow result: " + greeting);
  }
}
