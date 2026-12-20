package cn.test018.t_regular;

/*
 * regex正则表达式：
 * 作用：用于专门操作字符串
 * 用与对一些特定的符号表示代码操作
 */
public class T001 {
    public static void main(String[] args) {
        checkPhone();
    }

    public static void checkPhone() {
        String s1 = "15625456335";
        method(s1);
    }
    
    public static void method(String s) {
        if (s.matches("[1][3,4,5,8]\\d{9}")) {
            if (s.matches(".[3][^0123].*") || s.matches(".[4][7].*") || s.matches(".[5][^3456].*") || s.matches(".[8][23478].*")) {
                System.out.println("这是移动手机号码");
            } else if (s.matches(".[3][012].*") || s.matches(".[4][5].*") || s.matches(".[5][56].*")  || s.matches(".[8][56].*")) {
                System.out.println("这是联通手机号码");
            } else if (s.matches(".[3][3].*") || s.matches(".[5][3].*") || s.matches(".[8][019].*")) {
                System.out.println("这是电信手机号码");
            } else
                System.out.println("这是无效的手机号码");
        } else {
            System.out.println("这是无效的手机号码");
        }
    }

    public static void t1() {
        /*
         * 对QQ号码进行校验 要求：5……15位 matches 判断此字符串是否符合正则表达式的规则
         */
        String s = "8818042288288";
        String qq = "222222201";
        String regex = "[1-9]\\d+";
        // sop(s.matches(regex));
        // matches :将字符串和参数中的规则进行匹配，正确是true 错误 false
        // 只要不匹配，马上结束
    }

    public static void sop(Object obj) {
        System.out.println(obj);
    }

}
