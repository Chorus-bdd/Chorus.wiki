Once a variable has been stored in the ChorusContext you can refer to it in a test step
To do this surround the variable name with ${ }, like a variable in a shell script

    Scenario: I can buy all the Macbook Pro

      Given I get the stock level for 'Macbook Pro Retina'
      When I place an order for ${stockLevel} 'Macbook Pro Retina'
      Then the stock level is 0

This scenario relies on the step starting 'I get the stock level' setting the variable 'stockLevel' in the chorus context
That might be done like this:

     @Step("I get the stock level for '(.*)')
     public void getStockLevel(String itemDescription) {
        int stockLevel = myStockService.findStockLevel(itemDescription)
        ChorusContext.getContext().set("stockLevel", stockLevel)
     }

Once this step is executed, the stockLevel is then set in the chorus context

When the Chorus interpreter reads the reference to `${stockLevel}` in the subsequent step, it will expand this into the value stored in the context.
It will then execute the step using the variable value.

***Benefits of using context variables***

This can help to make test steps more generic.
With the variable expanded, the 'place an order step' is implemented with a standard (\d+) wildcard for the item count this:

     @Step("I place and order for (\\d+) '(.*)')
     public void placeAnOrder(int itemCount, String itemDescription) {
        ...
     }

Otherwise we would need to add some logic to read the stockLevel within the 'I place an order' step

     @Step("I place and order for '(.*)')
     public void placeAnOrder(String itemDescription) {
        Integer itemCount = ChorusContext.getContext().get("stockLevel", Integer.class)
     }

That's not as nice..
Now we have now tied the 'place and order' step to a specific variable named stockLevel
Any usage of this step must now ensure the stockLevel variable has been set up front


###Using the lastResult variable###

In the example above, the 'I get the stock level' step must set the variable 'stockLevel' im the context.
That might be done like this:


     @Step("I get the stock level for '(.*)')
     public void getStockLevel(String itemDescription) {
        int stockLevel = myStockService.findStockLevel(itemDescription)
        ChorusContext.getContext().set("stockLevel", stockLevel)
     }


That's all very well, but it's not the most elegant solution.
Chorus also has the ability to store the result of the last step invoked in the variable 'lastResult'
To make use of this, simply return a value from the step method:


     @Step("I get the stock level for '(.*)')
     public int getStockLevel(String itemDescription) {
        return myStockService.findStockLevel(itemDescription)
     }

Now you can reference the returned value through the 'lastResult' variable

      Given I get the stock level for 'Macbook Pro Retina'
      When I place an order for ${lastResult} 'Macbook Pro Retina'
      Then the stock level is 0

