import java.util.Date;

public class LogEvent {
    String msg;
    LogLevel logLevel;
    Date timestamp;
    String className;

    public LogEvent(String msg,LogLevel logLevel,String className){
        this.msg=msg;
        this.logLevel=logLevel;
        this.timestamp=new Date();
        this.className=className;
    }

    @Override
    public String toString() {
        return "LogEvent [msg=" + msg + ", logLevel=" + logLevel + ", timestamp=" + timestamp + ", className="
                + className + "]";
    }

    
}
