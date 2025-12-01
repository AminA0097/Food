package com.jade.app;


import jade.core.Agent;
import jade.core.AID;
import jade.lang.acl.ACLMessage;

public class Customer extends Agent{
    @Override
    protected void setup() {
        System.out.println("Customer setup");
    }
}
