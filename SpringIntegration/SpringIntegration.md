#Spring Integration#

Chorus Spring integration allows you to link a Handler class to an xml file defining a Spring context.  

The context is loaded when your handler class is constructed, and destroyed at the end of each Scenario
   
Fields in the handler class can be annotated with the name of a Spring bean using the `@Resource` annotation
These fields will have their values injected by Chorus with the named Spring bean instances.


    @Handler("My Handler)
    @ContextConfiguration("mySpringContext.xml) //Load the spring context from this path
    public class MyHandler {
    
        @Resource("MyBeanName");
        private MySpringBean mySpringBean; //Find MyBeanName in the context, set this field

      
The `@ContextConfiguration` annotation is used on the Handler class to set the context xml file.
The Spring context xml file must be on the test classpath.  
The ContextConfiguration path is a relative path on the classpath from the handler class.


## chorus-spring.jar ##

You need to add **chorus-spring-{verison}.jar** to your classpath to use Spring integration.  
See [[this page for an example|Download]]

You must also make sure the required Spring dependencies are in your classpath.
These are

* spring-beans
* spring-context
* spring-test

Chorus itself is presently using Spring 3.0.7 but any 3.0+ version should be OK.  
If using Maven you may wish to exclude Chorus' Spring in favour of you own chosen Spring version


## Ensuring the Spring xml file is copied to your classpath ##

Your IDE or build environment *may* copy xml files onto the classpath automatically.  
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

You can use 'Configurations' to run the same feature using multiple Spring configs.  
See [[Configurations|Configurations]] for more details

