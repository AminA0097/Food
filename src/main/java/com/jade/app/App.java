package com.jade.app;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) throws Exception {
        Runtime runtime = Runtime.instance();
        Profile profile = new ProfileImpl();
        AgentContainer container = runtime.createMainContainer(profile);

        AgentController customer = container.createNewAgent("Customer",
                "com.jade.app.Customer",null);
        customer.start();
    }
}
