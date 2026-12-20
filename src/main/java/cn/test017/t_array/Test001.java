package cn.test017.t_array;

public class Test001 {
    public static void main(String[] args) {
        t1();
    }

    public static void t1() {
        int[] arr = new int[] { 5, 6, 7, 8, 9, 10, 11, 12, 13 };
        method(arr, 3, 8);

    }

    public static void t2() {
        int[][] arr = { { 1, 3, 4, 5, 7 }, { 3, 4, 1 }, { 64, 21, 55 }, { 1, 11, 45 }, { 33, 22 }, { 15, 16, 17 } };

        // System.out.println(arr[3][2]);
        int max = arr[0][0];
        int sum = 0;
        System.out.println(max);
        for (int i = 0; i < arr.length; i++) {

//          for(int j=0;j<arr[i].length;j++){
//              
//
//          }
            sum = arr[i].length + sum;

        }

        System.out.println(sum);
        int[] temarr = new int[19];

        for (int i = 0; i < temarr.length; i++) {

        }
    }
    
    public static void t3(){
        int[] arr = {0,0,0,1,3,5,9,3,3,2,0,0,0,0};
        int start = 0;
        int end = arr.length-1;
        for(;start<arr.length;start++){
            if(arr[start]!=0){
                break;
            }
        }
        
        for(;end>=0;end--){
            if(arr[end]!=0){
                break;
            }
        }
        System.out.println(start);
        System.out.println(end);
    }

    public static void method(int[] arr, int x, int y) {
        if (x < arr.length && x < y) {
            for (; x < y; x++, y--) {
                int temp;
                temp = arr[x];
                arr[x] = arr[y];
                arr[y] = temp;
            }
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
