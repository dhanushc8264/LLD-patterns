package logger;
//This is a thread safe implementation of singleton , works when multiple threads concurrently tries to create an instance

//problem --> performance overhead

public class ThreadsafeSingleton {
    private static ThreadsafeSingleton instance;

    private ThreadsafeSingleton(){};

    public synchronized static ThreadsafeSingleton createInstance(){
        if(instance == null)
        {
            instance = new ThreadsafeSingleton();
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
