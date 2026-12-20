package cn.test017.t_array;

public class Test002 {
    public static void main(String[] args) {
        t1();
    }

    //冒泡排序
    public static void t1() {
        int[] arr = { 2, 3, 4, 6, 2, 1, 1, 5, 0, 3, 5 };
        int[] arr_temp = new int[arr.length + 1];
        int realLength = arr.length;
        if (arr.length > 1) {
//          if(arr[arr.length-1]==0){
//              arr_temp[arr.length-1] = -1;
//          }else{
//              arr_temp[arr.length-1] = 0;
//          }
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 1; j < arr.length; j++) {
                    if (arr[j] == arr[i]) {
                        t_change(i, arr);
                        realLength = realLength - 1;
                    }
                }
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + "   ");
            }

        }
    }

    private static void t_change(int index, int[] arr) {
        for (; index < arr.length - 1; index++) {
            arr[index] = arr[index + 1];
        }
        // arr[arr.length-1] = -100;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + "   ");
        }
        System.out.println();
    }
}
