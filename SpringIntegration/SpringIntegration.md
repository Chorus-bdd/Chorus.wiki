#Spring Integration#

Chorus Spring integration allows you to link a Handler class to an xml file defining a Spring context. 
The context is loaded when your handler class is constructed, and destroyed at the end of each Scenario
The `@ContextConfiguration` annotation is used on the Handler class to set the context xml file.
   
Fields in the handler class can be annotated with the name of a Spring bean using the `@Resource` annotation
These fields will have their values injected by Chorus with the named Spring bean instances.


    @Handler("My Handler)
    @ContextConfiguration("mySpringContext.xml)   //Load the spring context from this relative path
    public class MyHandler {
    
        @Resource("MyBeanName");
        private MySpringBean mySpringBean;  //Chorus will look MyBeanName in the context and set this field
      
The Spring context xml file must be on the test classpath.
The path to the xml file specified should be a relative path from the handler class.


## Chorus Spring ##

If you want to use the Spring integration, you need to add a dependency on chorus-spring-{verison}.jar
See [[this page for an example|Download]]

You must also make sure the required Spring jars are in your classpath.
These are

* spring-beans
* spring-context
* spring-test

Chorus itself is presently using Spring 3.0.7 but any 3.0+ version should be OK.
If using Maven you may wish to exclude Chorus' 3.0.7 version of Spring in favour of you own chosen Spring version


## Ensuring the Spring xml file is copied to your classpath ##

Your IDE or build environment *may* copy xml files from you source directories onto the classpath automatically.  
If it does not, you may need to find a way to automate this process.
 
If you are using maven, the following may help:

        <testResources>
            <testResource>
                <directory>src/test</directory>
                <includes>
                    <include>**/*.xml</include>
                </includes>
            </testResource>
        </testResources>
                

## Using Chorus-Spring with Configurations ##

You can use 'Chorus Configurations' in order to run the same feature with multiple different Spring configs.  
See [[Configurations|Configurations]] for more details

