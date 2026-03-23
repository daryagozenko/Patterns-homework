package pattern.singleton;

import java.time.LocalDate;

public class LoggerSingleton {
    private static final LoggerSingleton logger = new LoggerSingleton();

    private String className;
    private String classInfo;

    private LoggerSingleton (){}

    public static LoggerSingleton classLogg(Object obj, String info){
        logger.setClassName(obj.getClass().getName());
        logger.setClassInfo(info);
        return logger;
    }

    public void printLogs(){
        System.out.printf("Log info: %s - %s - %s%n",LocalDate.now(),className,classInfo);
    }

    private void setClassName(String className) {
        this.className = className;
    }

    private void setClassInfo(String classInfo) {
        this.classInfo = classInfo;
    }
}
