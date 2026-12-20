package cn.test002.t_annotation.exec003;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.sql.Connection;


public class DbUtil {
    @DbConfig(url = "jdbc:mysql:///test", password = "123")
    public static Connection getConnection(String url, String username, String password) {
        System.out.println(url + "\t" + username + "\t" + password);
        return null;
    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface DbConfig {
    String url() default "";

    String username() default "root";

    String password() default "";
}
