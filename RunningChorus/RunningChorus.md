# Running Chorus #

The Chorus interpreter can be run as a standard Java process.  
In a lot of cases, you will be better off running chorus tests [[as a JUnit suite|JUnitIntegration]]  

This is how to launch Chorus:

    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -featurePaths ./pathToFeatureDir -handlerPackages com.mycompany
    or
    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -f ./pathToFeatureDir -h com.mycompany

The classpath should contain 

1. The chorus.jar (and if you are using Chorus' spring integration, chorus-spring.jar)
2. Your classes under test
3. Any `@Handler` classes you wrote.

You can also set parameters using System Properties

    java -cp ${CLASSPATH} -DchorusFeaturePaths="./pathToFeatureDir" -DchorusHandlerPackages="com.mycompany" org.chorusbdd.chorus.Chorus

Mandatory parameters:

* featurePaths (filesystem paths to your feature files)
* handlerPackages (package names for your handler classes)

A table of the supported parameters [[is available here|InterpreterParameters]]
    
