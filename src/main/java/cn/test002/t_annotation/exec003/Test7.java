package cn.test002.t_annotation.exec003;

import java.lang.reflect.Method;

@SuppressWarnings("all")
public class Test7 {
    public static void main(String[] args) throws Exception {
        Class clazz = DbUtil.class;
        Method m = clazz.getMethod("getConnection", String.class, String.class, String.class);
        DbConfig d = m.getAnnotation(DbConfig.class);
        String url = d.url();
        String username = d.username();
        String password = d.password();
        m.invoke(null, url, username, password);
    }
}
