package service;

import logger.BasicSingleton;
import logger.EnumLogger;

public class OrderService {
    public OrderService(){}

    private EnumLogger logInstance = EnumLogger.INSTANCE;

    public void createOrder(){
        logInstance.info("Order created succesfully");
    }
}
