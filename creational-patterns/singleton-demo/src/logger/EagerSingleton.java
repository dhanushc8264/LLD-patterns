package logger;

//once the class gets initialized singleton object is created
//when latency is more important then cost optimization (think it like when object creation cost is low and low latency or performance is needed)

//- Eager: Prefer when the instance is inexpensive to create and is expected to be needed.
//- Lazy: Prefer when creation is expensive and the instance might never be needed.

//This is thread safe as it is initialized during class instantiation only -> java(JVM) guarantees class instantiation as thread safe
public class EagerSingleton {

    private static EagerSingleton instance = new EagerSingleton();

    private EagerSingleton(){}

    public static EagerSingleton createInstance(){
         return instance;
    }

    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    public void warn(String message) {
        System.out.println("[WARN] " + message);
    }

    public void error(String message) {
        System.out.println("[ERROR] " + message);
    }
}
