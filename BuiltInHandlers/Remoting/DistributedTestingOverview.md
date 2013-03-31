# Introduction to Distributed Testing in Chorus #

**How does distributed testing work in Chorus?**

Chorus provides several features which make it much easier to write automated integraton tests for components in a distributed architecture.

Before you can test all these components, of course they have to be running. So you can either use Chorus' process control features to start the processes you want to test, or you can test components which are already running in a dedicated integration testing environment.

Usually, when you run a simple test with Chorus, the Chorus interpreter will expect to find your `@Handler` classes in its classpath. In order to test remote components, it is necessary for those remote components to export `@Handler` classes, and for the Chorus interpreter to connect up at runtime over the network and find them.

Chorus provides a mechanism to allow you to export handlers easily, the class `ChorusHandlerJmxExporter`. This class wraps your Handler classes and exports them as a JMX bean. The Chorus interpreter can then connect up using JMX/IIOP remoting and find all the @Step methods your component exports. You can then write a feature which contains both locally and remotely executed steps. 

Another feature which makes Chorus remoting powerful is the `ChorusContext`. ChorusContext is a Map containing state which is propagated to your handler classes (both local and remote) when steps are executed. This means that your `@Step` methods can set variables which are then available in subsequent steps, no matter whether those steps are executed locally or remotely.

