package writeflesingleton.writeflesingleton.logs;

import org.springframework.boot.logging.LogLevel;

import java.io.PrintWriter;

public class LoggerImpl implements Logger{

    private static LoggerImpl instance;
    private PrintWriter writer;
    private String logfile;
    private LoggerImpl(){};

    public static LoggerImpl getObject(){
        if(instance==null){
            instance=new LoggerImpl();
        }
        return instance;
    }

    @Override
    public void log(LogLevel level, String message) {
        if(writer==null){
            throw new RuntimeException();
        }
        writer.append(level.toString());
        writer.append(message);
    }

    @Override
    public void setLogFile(String filePath) {
    logfile=filePath;
    try{
        writer=new PrintWriter(filePath);
    }catch (Exception e){
        e.printStackTrace();
    }
    }

    @Override
    public String getLogFile() {
        return logfile;
    }

    @Override
    public void flush() {
    writer.flush();
    }

    @Override
    public void close() {
        writer.close();
        writer=null;
    }
}
