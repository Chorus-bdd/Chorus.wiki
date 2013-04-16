# Chorus Context #

When you run a normal (i.e. not distributed) chorus feature, all your steps execute in the same java process. This means you can make changes in local memory during a step which are then visible when subsequent steps are executed.

This doesn't work so well for distributed testing. A field value changed in memory in the interpreter session will not be visible to your remote components. For some tests this might be a problem. Hence there is a need for a mechanism which allows state to be shared between handler method invocations both locally and remotely - that mechanism is called the ChorusContext.  

ChorusContext is essentially a Map of key value pairs which is made available to each of your test steps implementations. For remote test steps, this Map is serialized and sent to your remote component when a step is invoked. Any changes made to it in the remote process are likewise propagated back to the interpreter once the step has completed.

This can be essential in some types of testing. 

For example, imagine a system which is monitoring environmental conditions and recording the values to a database. One process takes a reading for humidity and publishes it to a message queue. Another process captures the value from the queue and writes it to the database. I'd like to write an integration test to trigger a humidity reading and check that it is saved to the database

When I write the test, I can't know what the humidity will be when it runs. So I can't include an exact value for the humidity in the test.
My test might be expressed in the following manner:

    Feature: Check Humidity Is Captured
        When I take a humidity reading in humiditySensor
        Then the latest humidity value is recorded in databaseWriter
    
I need some way to make sure databaseWriter has actually received and recorded the correct value. The solution here is to save the humidity reading in the ChorusContext during 'I take a humidity reading', so that it is accessible during the subsequent step.

Since humidity is a float value, I can do this with:
        `ChorusContext.put("humidity", humidity);`
and
        `ChorusContext.get("humidity", Float.class);`
  
So the handler classes which I export from my remote components might look like this:
    
    #HumiditiySensorHandler.java
    ...
    @Step("I take a humidity reading")
    public void takeAndPublishAReading() {
        float humidity = sensorService.takeReading();
        ChorusContext.put("humidity", humidity);
    }
    
    #DatabaseWriterHandler.java
    ...
    @Step("the latest humidity value is recorded")
    public void checkRecorded() {
        float expectedHumidity = ChorusContext.get("humidity", Float.class);
        float latestRecorded = loadLatestHumidity();
        assertEquals(latestRecorded, expectedHumidity);
    }

You can use the ChorusContext in both locally executed steps and remotely executed steps. At present ChorusContext
allows you to store any object in the context - but to maintain compatibility with remoting protocols which may be 
implemented for Chorus in future releases, it is recommended that you store only Strings, Dates, Numeric values, Lists 
and Maps. 


