#Spring Integration#

Chorus Spring integration allows you to link a Handler class to an xml file defining a Spring context. 
The context is loaded when your handler class is constructed, and destroyed at the end of each Scenario
   
Fields in the handler class can be annotated with the name of a Spring bean.
The `@Resource` annotation indicates the bean name
These fields will be initialised with references to the bean from the Spring context.


    @Handler("My Handler)
    @ContextConfiguration("mySpringContext.xml)   //Load this spring context
    public class MyHandler {
    
        @Resource("MyBeanName");
        private MySpringBean mySpringBean;  //Chorus will look for a bean with MyBeanName name in the context and set this field
    
    }
  
The `@ContextConfiguration` annotation is used on the Handler class to set the context xml file.
The context xml file must be on the test classpath.
The path specified should be a relative path to the context xml file from handler class package.

## Chorus Spring ##

If you want to use the Spring integration, you need to add a dependency on chorus-spring-{verison}.jar
See [[this page for an example|Download]]

You must also make sure the required Spring jars are in your classpath.
These are

* spring-beans
* spring-context
* spring-test

Chorus itself is using Spring 3.0.7 but any 3.0+ version should be OK.
If using Maven you may wish to exclude Chorus' 3.0.7 version of Spring in favour of you own chosen Spring version


## Ensuring the Spring xml file is copied to your classpath ##

If your IDE or build environment may automatically copy xml files from you source directories onto the classpath.  
If it does not, you may need to find a way to automate this.
 
If you are using maven, the following may help:

        <testResources>
            <testResource>
                <directory>src/test</directory>
                <includes>
                    <include>**/*.xml</include>
                </includes>
            </testResource>
        </testResources>
                

