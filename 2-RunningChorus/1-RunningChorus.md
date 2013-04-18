# Running Chorus #

The Chorus interpreter is run as a standard Java process.

The only parameters which are mandatory are

* feature paths (filesystem paths to your feature files) and
* handler packages (package names for your handler classes)

e.g.

    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -featurePaths ./features -handlerPackages com.mycompany
    or
    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -f ./features -h com.mycompany

Or to use System Properties:

    java -cp ${CLASSPATH} -DchorusFeaturePaths="./features" -DchorusHandlerPackages="com.mycompany" org.chorusbdd.chorus.Chorus


A table of the supported parameters [[is available here|2-InterpreterParameters]]
    
