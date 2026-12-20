package cn.test012.t_string;

public class Test003 {
    public static void main(String[] args) {
        t6();

    }

    public static void t1() {
        // 注意，字符串一旦被创建，永远不改变，所以，以下无论用神马方法操作，s2 s3 s4 s5都不改变
        char[] b = new char[] { 'a', '5', '6', '5', '4', '8' };
        sop(new String(b));
        String s2 = "loAakingdniengiaie";
        String s3 = "ie";
        String s4 = "woaini";
        String s5 = "WOAINI";
        String s6 = "Hello World ,Hello Java!";
        String s7 = "      NSINEGLLLEINFIELS      ";
        // 获取字符串长度
        // 数组的length是属性 字符串的length()是方法
        sop(s2.length());
        // charAt(int x)返回索引处的char值，如果参数超过此字符串长度，抛出数组角标越界异常IndexOutOfBoundsException
        sop(s2.charAt(3));
        sop(s2.codePointAt(3));
        // codePointAt( int x); 返回指定索引处的ASCII码值
        // 。如果参数为负数如果参数超过此字符串长度，抛出数组角标越界异常IndexOutOfBoundsException
        sop(s2.codePointBefore(3));
        // codePointBefore(int x);返回指定索引处之前的那个ASCII码值
        /*
         * 所有indexOf都是从0开始
         * 
         * 根据字符查找在字符串中第一次出现位置： int indexOf(int ch)参数是该字符的的ASCII码制 int indexOf(int ch
         * ,int fromIndex)参数是该字符的的ASCII码制,从from开始
         * 
         * 返回子串在此字符串中第一次出现的位置： indexOf(String str); 返回字串在此字符串中第一次出现的位置：从from开始
         * 
         */
        sop(s2.indexOf(97));// 如果没有找到，返回-1
        sop(s2.indexOf(97, 6));
        sop(s2.indexOf("ie"));// 返回字串在此字符串中第一次出现的位置：从from开始
        sop(s2.indexOf("ie", 11));

        // isEmpty()判断字符串长度是否0，为0时返回true.不为零返回false.如果字符串为null。返回空指针异常
        sop(s3.isEmpty());

        // s2.contains(s3) 判断s2中是否包含s3.如果包含，返回true。否则返回false
        // 如果参数是null则返回空指针异常
        sop(s2.contains(s3));

        // s2.startsWith("lo")); 看字符串是否以指定的内容开头
        // 必须熟练，在后面的IO知识中会判断文件名或者文件类型
        sop(s2.startsWith("lo"));

        // sop(s2.endsWith("ie")); 看字符串是否以指定的内容结尾
        sop(s2.endsWith("e"));

        /*
         * contains 和 indexOf 都可以判断字符串中是否包含指定字符串，不同的是，indexOf可以返回第一次出现的位置
         * 所以，在开发的时候，如果仅仅为判断是否包含，就用contains,如果还要找出其位置，就用indexOf
         */
        // 判断s2和s3是否相等。 不忽略大小写。
        sop(s4.equals(s5));

        // 判断s2和s3是否相等。 忽略大小写。
        sop(s4.equalsIgnoreCase(s5));

        /*
         * 3、将字符数组转换成字符串 使用构造方法 char[] b = new char[]{'a','5','6','5','4','8'}; sop(new
         * String(b)); String 构造函数 String(char[] b) 将char字符数组转换成字符串 String(char[] b,int
         * x ,int y)将char字符数组转换成字符串 从下标x开始，长度为y
         * 
         * 使用静态方法： copyValueOf(char[] c)
         * 
         * 
         * 将字符串转换成字符数组
         * 
         * 
         * 将字节数组转换成字符串
         * 
         * 
         * 将字符串转换成字节数组
         * 
         */
        // char[] b = new char[]{'a','5','6','5','4','8'};
        sop(String.copyValueOf(b));// a56548
        sop(String.copyValueOf(b, 1, 3));// 565

        // 和valueOf 一样的功能，不同的是，valueOf()可以将所有转换基本类型 都转换成String
        sop(String.valueOf(5 + "nhj"));

        // 将字符串转换成字符数组
        sop(s2.toCharArray());

        // 替换字符串的某个字符 replace()
        // replace里面要么都是字符串，要么都是字符
        sop(s2.replace("tt", "d"));
        // 如果要替换的字符或字符串不存在，那么返回的还是原字符串
        sop(s2.replace('i', 'd'));

        // 切割字符串：split() 此方法返回一个字符串数组
        String[] arr = s6.split(",");
        for (int i = 0; i < arr.length; i++) {
            sop(i + "split    >" + arr[i]);
        }
        // 此功能可以去除指定字符

        // 获取字串：
        // substring(int x) 从指定位置x到结尾
        // substring(int x,int y)从指定位置到y 包含x,不包含y
        // String s6 = "loAakingdniengiaie";
        sop(s6.substring(3));// akingdniengiaie
        sop(s6.substring(2, 7));// Aakin

        // 转换
        // String toUpperCase()转换成大写
        // String toLowerCase()转换成小写
        sop(s6.toUpperCase());
        sop(s6.toLowerCase());
        sop(s7.length());
        // 去除空格String trim()
        sop(s7.trim().length());

        // 比较：s1.compareTo(s2) 按字典比较，返回的是s1-s2

        //

    }

    public static void t2() {
        String s = "  sdnf  onein    snfi  enl  ";
        sop(trim(s));
    }

    public static void t3() {
        String s = "abcdefg";
        char[] c = s.toCharArray();
        method(c, 2, 5);
        s = String.valueOf(c);
        System.out.println(s);
    }

    // 获取一个字符串在另一个字符串中出现的次数
    public static void t4() {
        String s = "kkkkkakkbkkckkdkkefkks";
        String s1 = "kk";
        System.out.println(method(s, s1));
    }

    // 获取两个字符串中最大相同字串
    public static void t5() {
        String s1 = "abcwerthelloyuiodef";   //m
        String s2 = "cvhellobnm";   //n
        char[] i = new char[6];
        System.out.println(method(s1,s2));
    }
    
    public static void t6() {
        String s1="abc";
        String s2= new String("abc");
        System.out.println(s1==s2);
        //s1存放的是方法区地址，s2存放的是堆内存地址
        //s1==s2结果为false
        System.out.println(s1.equals(s2));
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }

    public static String trim(String s) {
        int m = 0;
        int n = s.length() - 1;
        for (; (s.charAt(m) == ' ' && m < s.length()); m++) {
        }
        for (; (s.charAt(n) == ' ' && n > -1); n--) {
        }
        return s.substring(m, n + 1);
    }

    public static void method(char[] arr, int x, int y) {
        if (x < arr.length && x < y) {
            for (; x < y; x++, y--) {
                char temp;
                temp = arr[x];
                arr[x] = arr[y];
                arr[y] = temp;
            }
        }
    }

    public static int method(String s, String s1) {
        if ((s.indexOf(s1)) != -1) {
            int i = 0;
            for (int label = 0; s.indexOf(s1, label) != -1; i++) {
                label = s1.length() + s.indexOf(s1, label);
            }
            return i;
        } else
            return 0;
    }

    public static String getSubString(String s1, String s2) {
        String[] arr = new String[s2.length()];

        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        int t = 0;
        int i = 0;
        for (int n = 0; n < c2.length; n++) {
            for (int m = 0; m < c1.length; m++) {
                int s = 0;
                while (c1[m] == c2[n]) {
                    s++;
                    m++;
                }
                arr[t] = String.valueOf(c2, m, i);
                t++;
            }
        }
        for (int max = 0; i < arr.length; i++) {
            if (max < arr[i].length()) {
                max = arr[i].length();
            }
        }
        return arr[i];
    }

}
