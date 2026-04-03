import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileAppender {
    private BufferedWriter writter;

    public FileAppender(String filename){
        try {
            writter=new BufferedWriter(new FileWriter(filename,true)); //true means append
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void append(String log,LogLevel logLevel){
        try {
            if(logLevel==LogLevel.WARNING){
                //log in file
                writter.write(log+"\n"); //will not append immediately, only when the buffer size exceeds it writes (default 8kb)
                writter.flush(); //flush the buffered stream to disk
            }else{
                System.out.println(log);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
