package cn.test018.t_regular;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * 字符串切割 split
 */
public class T002 {
    public static void main(String[] args) {
        method();
    }

    public static void method() {
        String str = "if.you.forget.me.i.want.you.to.know.one";
        String s1 = "c:\\abc\\a.txt";
        String s3 = "eeigooneaalengglsskkdnnnnnffie";
        String Regex = ".{2}";
        String s2 = "doogeeosejjep";
        String s4 = "ming tian fang jia le ,da jia";
        String[] arr = s1.split(Regex);
        // System.out.println(arr.length);
        s3 = s3.replaceAll("(.)\\1+", "$1");
        String reg = "\\b[a-z]{4}\\b";

        Pattern p = Pattern.compile(reg);
        Matcher m = p.matcher(s4);

        while (m.find()) {
            System.out.println(m.start() + "   " + m.group() + "   " + m.end());
        }
    }
}
