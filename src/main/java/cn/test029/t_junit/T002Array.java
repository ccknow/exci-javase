package cn.test029.t_junit;

public class T002Array {
    public static void main(String[] args) {
        t1();
    }
    
    public static void t1(){
        int[] a = {};
        T002Array a1 = new T002Array();
        try {
            a1.getLarget(a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public int getLarget(int[] array) throws Exception {
        if (array == null || array.length == 0)
            throw new Exception("数组不能为空");
        else {
            int i = 0;
            int max = array[i];
            while (i < array.length) {
                if (array[i] > max)
                    max = array[i];
                i++;
            }
            System.out.println("最大值为:" + max);
            return max;
        }
    }
}
