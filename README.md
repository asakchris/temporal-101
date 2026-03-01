# Temporal 101
## Install Temporal CLI and start the development server
Install the Temporal CLI using Homebrew:
```bash
brew install temporal
```

Start the development server:
```bash
temporal server start-dev
```

This command starts a local Temporal Service. 
It starts the Web UI, creates the default Namespace, 
and uses an in-memory database.

The Temporal Service will be available on 
localhost:7233. The Temporal Web UI will be 
available at http://localhost:8233.

## Run the HelloWorkflow
- Start the worker by running [SayHelloWorker](./src/main/java/org/example/hello/SayHelloWorker.java).
- Start the workflow execution by running [Starter](./src/main/java/org/example/hello/Starter.java).
- If everything is working correctly, you should see: Output: `Workflow result: Hello Temporal` in the console where you ran the Starter class.
- You can also view the workflow execution in the Temporal Web UI at http://localhost:8233.