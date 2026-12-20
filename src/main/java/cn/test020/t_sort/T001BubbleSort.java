package cn.test020.t_sort;

// https://www.cnblogs.com/onepixel/articles/7674659.html
// 冒泡排序（Bubble Sort）
public class T001BubbleSort {
    public static void main(String args[]) {
        t1();
    }

    public static void t1() {
        int[] i = new int[] { 2, 3, 15, 14, 5, 8, 19 };
        bubbleSort(i);
        showArr(i);
    }

    // 冒泡排序，从小到大排序 ,本例子用到了函数封装。
    // 冒泡排序是一种简单的排序算法。它重复地走访过要排序的数列，一次比较两个元素，如果它们的顺序错误就把它们交换过来。
    // 走访数列的工作是重复地进行直到没有再需要交换，也就是说该数列已经排序完成。
    // 这个算法的名字由来是因为越小的元素会经由交换慢慢“浮”到数列的顶端。

    // 算法描述
    // 比较相邻的元素。如果第一个比第二个大，就交换它们两个；
    // 对每一对相邻元素作同样的工作，从开始第一对到结尾的最后一对，这样在最后的元素应该会是最大的数；
    // 针对所有的元素重复以上的步骤，除了最后一个；
    // 重复步骤1~3，直到排序完成。
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }

    // 输出数组验证
    public static void showArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
