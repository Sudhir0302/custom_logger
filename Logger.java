
public class Logger {
    private LogLevel logLevel;
    private FileAppender fileAppender;
    private Formatter formatter;

    public Logger(LogLevel loglevel,String filepath){
        this.logLevel=loglevel;
        this.fileAppender=new FileAppender(filepath);
        this.formatter=new Formatter();
    }

    public void log(LogLevel logLevel,String msg,String className){
        LogEvent logEvent=new LogEvent(msg, logLevel, className);
        fileAppender.append(formatter.format(logEvent),logLevel);
    }
}
