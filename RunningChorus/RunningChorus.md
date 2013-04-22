# Running Chorus #

The Chorus interpreter can be run as a standard Java process.  
In a lot of cases, you will be better off running chorus tests [[as a JUnit suite|JUnitIntegration]]  

This is how to launch Chorus:

    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -featurePaths ./pathToFeatureDir -handlerPackages com.mycompany
    or
    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -f ./pathToFeatureDir -h com.mycompany

**Requirements**

You must use a jdk version 1.5 or later

**Classpath**

should include:

1. chorus.jar (and if you are using Chorus' spring integration, chorus-spring.jar)
2. Any `@Handler` classes you wrote.
3. Your classes under test

**Parameters:**

Mandatory arguments are:

* -featurePaths - filesystem paths to your feature files
* -handlerPackages - root package names for your handler classes

A table of all supported Chorus parameters [[is available here|InterpreterParameters]]
    
