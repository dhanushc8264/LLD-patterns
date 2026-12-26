package service;

import logger.BasicSingleton;

public class PaymentService {
    public PaymentService(){}

    private BasicSingleton logInstance = BasicSingleton.createInstance();

    public void payment(){
        logInstance.info("Payment was successful");
    }
}
