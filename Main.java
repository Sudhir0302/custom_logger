import java.util.*;
// import java.util.logging.Level;
// import java.util.logging.Logger;

public class Main 
{
    // private static Logger logger=Logger.getLogger(Main.class.getName());
    private static Logger logger=new Logger(LogLevel.INFO,"log.txt");
    public static void main(String[] args){
        // System.out.println("testt");
        // logger.warning("testt");
        // logger.log(Level.INFO,"testtt");
        logger.log(LogLevel.INFO,"testt",Main.class.getName());   
        logger.log(LogLevel.WARNING,"warninggg",Main.class.getName());
    }
}