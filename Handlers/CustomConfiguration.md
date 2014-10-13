If you write your own handler classes you can configure them with property files in the same manner as Chorus' built in handlers

There are two ways to do this:

##Quick and Easy##

Using this method you can read a standard Java property file residing in the local directory where your feature file is.

    @Handler("LoadMyPropertiesHandler")
    public class LoadMyPropertiesHandler {

        private Properties myProperties = new Properties();

        //use the following annotation on a field in your handler
        //Chorus will initialize this with the feature directory
        @ChorusResource("feature.dir")
        File featureDir;

        //when the handler is initialized, load the properties
        @Initialize
        public void readConfig() throws IOException {
            myProperties.load(new FileInputStream(new File(featureDir, "myProperties.properties")));
        }
    }

##Full framework support##

Chorus 2.0.x allows you to provide your own handler config classes and have them initialized and validated in the same manner as the built in handlers.
More documentation on this to follow with the 2.0.0 release







