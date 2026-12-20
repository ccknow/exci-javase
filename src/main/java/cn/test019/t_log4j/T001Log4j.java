package cn.test019.t_log4j;

import java.net.URL;
import java.util.Properties;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class T001Log4j {
    //private static final Logger logger = LoggerFactory.getLogger(T001Log4j.class);
    public static void main(String[] args){
        T001Log4j testLog4j = new T001Log4j();
        
        //testLog4j.initLog4j();
        testLog4j.t1();
    }

    public void t1(){
        Logger log = Logger.getLogger(T001Log4j.class);
        URL url = ClassLoader.getSystemResource("log4j.properties");
        PropertyConfigurator.configure(url);
        log.warn("fuck you!!!!!");
    }
    
    public void initLog4j() {
        Properties prop = new Properties();
        prop.setProperty("log4j.rootLogger", "DEBUG, CONSOLE");
        prop.setProperty("log4j.appender.CONSOLE", "org.apache.log4j.ConsoleAppender");
        prop.setProperty("log4j.appender.CONSOLE.layout", "org.apache.log4j.PatternLayout");
        prop.setProperty("log4j.appender.CONSOLE.layout.ConversionPattern", "%d{HH:mm:ss,SSS} [%t] %-5p %C{1} : %m%n");
        PropertyConfigurator.configure(prop);
    }
}
