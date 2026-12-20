package cn.test020.t_sort;

// 希尔排序（Shell Sort）
public class T004ShellSort {
    public static void main(String args[]) {
        t1();
    }

    public static void t1() {
        int[] i = new int[] { 2, 3, 15, 14, 5, 8, 19 };
        shellSort(i);
        showArr(i);
    }
    
    private static void shellSort(int[] arr) {
        int len = arr.length;
        for(int gap = (int) Math.floor(len / 2); gap > 0; gap = (int) Math.floor(gap / 2)) {
            // 注意：这里和动图演示的不一样，动图是分组执行，实际操作是多个分组交替执行
            for(int i = gap; i < len; i++) {
                int j = i;
                int current = arr[i];
                while(j - gap >= 0 && current < arr[j - gap]) {
                     arr[j] = arr[j - gap];
                     j = j - gap;
                }
                arr[j] = current;
            }
        }
        return;
    }

    // 输出数组验证
    public static void showArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
