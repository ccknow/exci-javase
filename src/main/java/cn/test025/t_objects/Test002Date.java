package cn.test025.t_objects;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Test002Date {
    public static void main(String[] args) {
        // test004();
        test005();
    }

    public static void test006() {
        String createtime = "2014-07-29 00:00:00";
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date d1 =df.parse(createtime);
            System.out.println(d1);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
    
    public static void test005() {
        char c = 'a';
        for (int i = 0; i < 26; i++) {
            System.out.print((char) (c + i));
        }
    }

    // 根据long值转换成具体的日期字符串，不会抛异常
    public static void test001() {
        long time = 1406876114876L;
        Date date = new Date(time);

        DateFormat df = DateFormat.getDateInstance();
        System.out.println(df.format(date));// 2014-8-1

        df = DateFormat.getDateInstance(DateFormat.MEDIUM);
        System.out.println(df.format(date));// 默认的 2014-8-1

        df = DateFormat.getDateInstance(DateFormat.FULL);
        System.out.println(df.format(date));// 2014年8月1日 星期五

        df = DateFormat.getDateInstance(DateFormat.LONG);
        System.out.println(df.format(date));// 2014年8月1日

        df = DateFormat.getDateInstance(DateFormat.SHORT);
        System.out.println(df.format(date));// 14-8-1

        System.out.println("/*******************************/");

        /*******************************************************************************/
        DateFormat df1 = DateFormat.getTimeInstance();
        System.out.println(df1.format(date));// 14:55:14

        df1 = DateFormat.getTimeInstance(DateFormat.MEDIUM);
        System.out.println(df1.format(date));// 默认的 14:55:14

        df1 = DateFormat.getTimeInstance(DateFormat.FULL);
        System.out.println(df1.format(date));// 下午02时55分14秒 CST

        df1 = DateFormat.getTimeInstance(DateFormat.LONG);
        System.out.println(df1.format(date));// 下午02时55分14秒

        df1 = DateFormat.getTimeInstance(DateFormat.SHORT);
        System.out.println(df1.format(date));// 下午2:55

        System.out.println("/*******************************/");

        /*******************************************************************************/
        long t = 1406907802338L;
        Date d = new Date(t);

        DateFormat df2 = DateFormat.getDateTimeInstance();
        System.out.println(df2.format(d));// 2014-8-1 23:43:22

        df2 = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.MEDIUM);
        System.out.println(df2.format(d));// 默认的 2014-8-1 23:43:22

        df2 = DateFormat.getDateTimeInstance(DateFormat.LONG, DateFormat.LONG);
        System.out.println(df2.format(d));// 2014年8月1日 下午11时43分22秒

        df2 = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT);
        System.out.println(df2.format(d));// 14-8-1 下午11:43

        df2 = DateFormat.getDateTimeInstance(DateFormat.FULL, DateFormat.FULL);
        System.out.println(df2.format(d));// 2014年8月1日 星期五 下午11时43分22秒 CST

        System.out.println("/*******************************/");

        /*******************************************************************************/
        // 自定义输出格式：
        DateFormat df3 = new SimpleDateFormat();
        System.out.println(df3.format(d));// 14-8-1
                                          // 下午11:43-->DateFormat.getDateTimeInstance(DateFormat.SHORT,DateFormat.SHORT)

        df3 = new SimpleDateFormat("yyyy-MM-dd E HH:mm:ss");
        System.out.println(df3.format(d));
    }

    // 根据日期字符串，转换成Date对象，会抛出异常
    public static void test002() {
        // 假设有个日期：1995-07-09 15:54:30 的日期，得出这个的毫秒值
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d = null;
        try {
            d = df.parse("1995-07-09 15:54:30");
        } catch (ParseException e) {
            e.printStackTrace();
        }
        System.out.println(d);

        // 转换成java.sql.Date
        java.sql.Date sdate = new java.sql.Date(d.getTime());
        System.out.println(sdate);
    }

    // 获得当前日期时间的long值,有两种方式
    public static void test003() {
        long t1 = System.currentTimeMillis();
        long t2 = new Date().getTime();
        System.out.println(t1);
        System.out.println(t2);
    }

    public static void test004() {
        StringBuffer sb = new StringBuffer("ok");
        sb.append("a");
        System.out.println(sb);
        sb.insert(1, "vv");
        System.out.println(sb);
    }

    // 用一个已知的日期字符串转换成date类型
    public static void test1() {
        String s1 = "2014-12-09 12:25:59";
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date d1 = df.parse(s1);
            System.out.println(d1);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    // 将一个String字符串日期转换成Calendar对象，从而取得各个月份，星期具体值
    public static void test2() {
        String s2 = "2008年8月8日";
        DateFormat df = new SimpleDateFormat("yyyy年M月d日");
        try {
            Date d2 = df.parse(s2);
            System.out.println(d2);
            Calendar c = Calendar.getInstance();
            c.setTime(d2);
            int year = c.get(Calendar.YEAR);
            int month = c.get(Calendar.MONTH) + 1;
            int day = c.get(Calendar.DAY_OF_MONTH);
            int week = c.get(Calendar.DAY_OF_WEEK);
            String str_week = getWeek(week);
            System.out.println(year + "年" + month + "月" + day + "日  " + str_week);
        } catch (ParseException e) {
            e.printStackTrace();
        }

    }

    // 将Date对象格式化为字符串
    public static void test3() {
        Date d = new Date();
        // JDK提供的
        DateFormat dateFormat1 = DateFormat.getDateInstance();// 默认是2013-3-25 MEDIUM格式的
        DateFormat dateFormat2 = DateFormat.getDateInstance(DateFormat.FULL);// 指定Full格式。2013年3月25日 星期一
        DateFormat dateFormat3 = DateFormat.getDateInstance(DateFormat.LONG);// 指定Long格式。2013年3月25日
        DateFormat dateFormat4 = DateFormat.getDateInstance(DateFormat.MEDIUM);// 指定格式。2013-3-25 默认格式。
        DateFormat dateFormat5 = DateFormat.getDateInstance(DateFormat.SHORT);// 指定SHORT格式。13-3-25
        // 自定义的
        DateFormat dateFormat6 = new SimpleDateFormat("yyyy年MM月dd日  HH时mm分ss秒");

        String s1 = dateFormat1.format(d);
        String s2 = dateFormat2.format(d);
        String s3 = dateFormat3.format(d);
        String s4 = dateFormat4.format(d);
        String s5 = dateFormat5.format(d);
        String s6 = dateFormat6.format(d);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        System.out.println(s6);

    }

    // 日期的毫秒值
    public static void test4() {
        // 假设有个日期：1995-07-09 15:54:30 的日期，得出这个的毫秒值
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date d = df.parse("1995-07-09 15:54:30");
            // 可以将 java.util.Date 转换成java.sql.Date
            java.sql.Date sd = new java.sql.Date(d.getTime());
            System.out.println(d);
            System.out.println(sd);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    // 用户注册的时候，直接存入日期
    public static void test5() {
        long time = System.currentTimeMillis();
        Date date1 = new Date(time);
        Date date2 = new Date();
        System.out.println(date1);
        System.out.println(date2);
    }

    public static String getWeek(int i) {
        String[] week = { "", "星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六" };
        return week[i];
    }

}
