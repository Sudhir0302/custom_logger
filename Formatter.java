public class Formatter 
{
    public String format(LogEvent logEvent){
         return "LogEvent [msg=" + logEvent.msg + ", logLevel=" + logEvent.logLevel + ", timestamp=" + logEvent.timestamp + ", className="
                + logEvent.className + "]";        
    }
}
