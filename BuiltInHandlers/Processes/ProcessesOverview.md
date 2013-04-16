# Processes Handler Overview #

Chorus has a built in handler class which provides mechanisms to allow you to start and stop local processes during a test. This can be a powerful feature, especially when used in combination with Chorus' Remoting handler, which allows your test steps to be executed by the processes you start and stop.
 
 For example, the Processes handler might allow you to do the following:
 
    Uses: Processes
    
    Feature: Start a local publisher and subscriber
        Given I start a publisher process named pub
        And I start a subscriber process named sub
        
        
Processes and Remoting lets you do the following:


