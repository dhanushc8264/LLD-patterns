package logger;

//this is just a lazy instance creation
//this is not thread safe

public class BasicSingleton {
    private static BasicSingleton instance;

    private BasicSingleton(){}

    public static BasicSingleton createInstance(){
        if(instance == null)
        {
            instance =  new BasicSingleton();
        }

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
