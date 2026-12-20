package cn.test012.t_string;

public class Test001 {
    public static void main(String[] args) {
        t1();
        t2();
    }
    
    public static void t1() {
        /*
         * 字符串 String 字符串是常量，一旦被创建就不能改变
         */
        String s = "abc";
        s = s + "d";
        System.out.println(s);
        
        
//      s = s+"d";
//      System.out.println(s);
        
        String s1 = "abc";
        System.out.println(s1==s);
        
        String s2 = new String("abc");
        System.out.println(s2==s);
    }
    
    public static void t2() {
        int num = 47;
        int x=num&15;
        System.out.println((char)(x>9?(char)(x-10+'A'):x));
    }
    
    public static void t3() {
     // TODO Auto-generated method stub

        /*
         * 字符串的功能：
         * "abcde";
         * 1,字符个数。int 无参数 int length();
         * 
         * 2,查找一个字符出现的位置。如果没有这个字符呢？
         *      int  char  indexOf
         *      lastIndexOf
         * 
         * 3,根据位置获取字符。如果没有该位置呢？
         * 
         * 4,将字符串转成大写。
         * 
         * 5,判断字符串的开头，结尾。
         * 
         * 6,字符串中是否包含指定字符串。
         * 
         * 7,截取一部分字符串。
         * 
         * 8,将字符串中的c替换成n。如果字符串中没有c呢？
         *      string replace(char char)
         *      
         * 思考：字符串可以比大小吗？
         * 
         * 
         *
         */
    }
    
    public static void t4() {
     // TODO Auto-generated method stub

        /*
         * 1，获取一个字符串中指定子串出现的次数。
         * "nbaernbatynbauklnba"
         * 
         * 2，去除字符串两端的空白。
         * "   ab c" --> "ab c"
         * 
         * 3，将一个字符串中的字符进行排序。"cba"-->"abc";
         */
    }
    
    //打印99乘法表
    public static void t5(){
        for(int i=1;i<=9;i++){//3
            for(int j=1;j<=i;j++){
                System.out.print(j+"*"+i+"="+j*i+"\t");
            }
            System.out.println();
        }
    }
    
    //根据给定的月份，使用if结构 输出对应的季节
    public static void t6(){
        int a = 2;
        if(a>=1 && a<=3){
            System.out.println("春");//1--3
        }
        if(a>=4 && a<=6){
            System.out.println("夏");//4--6
        }
        if(a>=7 && a<=9){
            System.out.println("秋");//7--9
        }
        if(a>=10 && a<=12){
            System.out.println("冬");//10--12
        }   
    }
}
