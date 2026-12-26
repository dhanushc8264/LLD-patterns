package logger;

//-> just an optimized version of thread safe singleton implementation
// here the synchroniztion overhead will come into picture onl when new instance is being created -> in our case it is only once
//block level synchromization

public class DoubleCheckedLockingSingleton {

    private static DoubleCheckedLockingSingleton instance;

    private DoubleCheckedLockingSingleton(){}

    public static DoubleCheckedLockingSingleton createInstance()
    {
            if (instance == null) {
                synchronized (DoubleCheckedLockingSingleton.class) {
                    instance = new DoubleCheckedLockingSingleton();
            }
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
