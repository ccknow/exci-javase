package cn.test020.t_sort;

// 插入排序（Insertion Sort）
public class T003InsertionSort {
    public static void main(String args[]) {
        t1();
    }

    public static void t1() {
        int[] i = new int[] { 2, 3, 15, 14, 5, 8, 19 };
        insertionSort(i);
        showArr(i);
    }
    
    private static void insertionSort(int[] arr) {
        int len = arr.length;
        int preIndex, current;
        for(int i = 1; i < len; i++) {
            preIndex = i - 1;
            current = arr[i];
            while(preIndex >= 0 && arr[preIndex] > current) {
                arr[preIndex + 1] = arr[preIndex];
                preIndex--;
            }
            arr[preIndex + 1] = current;
        }
    }
    
    // 输出数组验证
    public static void showArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
