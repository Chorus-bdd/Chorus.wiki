# Running Chorus #

The Chorus interpreter can be run as a standard Java process.  
In a lot of cases, you will be better off running chorus tests [[as a JUnit suite|JUnitIntegration]]  

This is how to launch Chorus:


    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -featurePaths ./pathToFeatureDir -handlerPackages com.mycompany
    or
    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -f ./pathToFeatureDir -h com.mycompany

The classpath should contain 

1. The chorus.jar
2. Your classes under test, plus
3. Any `@Handler` classes you write.
4. If you are using Chorus spring integration, the chorus-spring.jar

You can also set parameters using System Properties
In general these override any values passed in as arguments.

    java -cp ${CLASSPATH} -DchorusFeaturePaths="./pathToFeatureDir" -DchorusHandlerPackages="com.mycompany" org.chorusbdd.chorus.Chorus

The only parameters which are mandatory are:

* feature paths (filesystem paths to your feature files) and
* handler packages (package names for your handler classes)


A table of the supported parameters [[is available here|InterpreterParameters]]
    
