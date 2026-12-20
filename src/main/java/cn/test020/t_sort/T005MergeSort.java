package cn.test020.t_sort;

import java.util.ArrayList;
import java.util.List;

// 归并排序（Merge Sort）
public class T005MergeSort {
    public static void main(String args[]) {
        t1();
    }

    public static void t1() {
        int[] i = new int[] { 2, 3, 15, 14, 5, 8, 19 };
        List<Integer> list = custToList(i);
        List<Integer> result = mergeSort(list);
        System.out.println(result);
    }

    private static List<Integer> mergeSort(List<Integer> list) {
        int listLen = list.size();
        if(listLen < 2) {
           return list; 
        }
        int middle = listLen / 2;
        List<Integer> leftList = list.subList(0, middle);
        List<Integer> rightList = list.subList(middle, list.size());
        return merge(mergeSort(leftList), mergeSort(rightList));
    }
     
    private static List<Integer> merge(List<Integer> leftList, List<Integer> rightList) {
        List<Integer> result = new ArrayList<>();
        
        while(leftList.size()>0 && rightList.size()>0) {
            if(leftList.get(0) <= rightList.get(0)) {
                Integer i = leftList.get(0);
                leftList.remove(0);
                result.add(i);
            }else{
                Integer i = rightList.get(0);
                rightList.remove(0);
                result.add(i);
            }
        }

        while(leftList.size()>0) {
            for(int i=0;i<leftList.size();i++) {
                
            }
            
            Integer i = leftList.get(0);
            leftList.remove(0);
            result.add(i);
        }

        while(rightList.size()>0) {
            Integer i = rightList.get(0);
            rightList.remove(0);
            result.add(i);
        }
        return result;
    }
    
    // 输出数组验证
    public static void showArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
    
    // 输出list验证
    public static void showList(List<Integer> list) {
        System.out.println(list);
    }
    
    private static List<Integer> custToList(int[] array) {
        List<Integer> result = new ArrayList<>();
        if(array == null || array.length == 0) {
            return result;
        }
        
        for(int i : array) {
            result.add(i);
        }
        return result;
    }
}
