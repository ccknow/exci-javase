package cn.test008.t_arithmetic.test001_quicksort;
public class Test001 {
    public static void main(String[] rgsStrings){
        int[] numbers = {6,1,2,7,9,3,4,5,10,8,6};
        //int[] numbers = {6,1,2,7,9,3,4,5,6,10,8,15,6,28,17,13,16,8};
//        for(int t=0;t<numbers.length;t++){
//            System.out.print(numbers[t]+"   ");
//        }
        //System.out.println(middle);

        quickShort(numbers,0,numbers.length-1);
        
        for(int t=0;t<numbers.length;t++){
            System.out.print(numbers[t]+"   ");
        }
        System.out.println();
        
        
        //6,1,2,7,9,3,4,5,10,8
        //6,1,2,5,9,3,4,7,10,8
        
        
        //left = 0  right = 6
        //left = 3  right = 6;
        //6,1,2,5,4,3,9,7,10,8
        
        
        
        //13  38   97  65  49  27  49  76 
        
        
    }

    /*
     * 
     */
    public static void quickShort(int[] array,int i,int j){
        int left = i;
        int right = j;
        int middle = array[left];

        int temp = 0;
        while(left < right){
            while(array[right]>middle){
                right = right-1;
            }
            while(array[left]<middle){
                left = left+1;
            }
            
            
            if(left >= right){
                break;
            }else{
                temp = array[left];
                array[left] = array[right];
                array[right] = temp;
            }
            
//            for(int t=0;t<array.length;t++){
//                System.out.print(array[t]+"   ");
//            }
//            System.out.println();
            ///=======================================
            if(array[left] == middle){
                right--;
            }
            if(array[right] == middle){ 
                left++;
            }
        }

        
//        for(int t=0;t<array.length;t++){
//            System.out.print(array[t]+"   ");
//        }
//        System.out.println();
        
        
        if(left==right){
            left++;
            right--;
        }

        if(i<right) quickShort(array,i,right);//小
        if(j>left) quickShort(array,left,j);//大
    }
        
//        for(int t=0;t<array.length;t++){
//            System.out.print(array[t]+"   ");
//        }
//
//        if(array[l] == middle) --r;
//        if(array[r] == middle) ++l;
//        
//        if(l==r){
//            l++;
//            r--;
//        }
//        
//        if(left<r) quickshort(array,left,r);
//        if(right>l)    quickshort(array,l,right);
        //6   1   2   7   9   3   4   5   10   8
        //6   1   2   5   9   3   4   7   10   8
        
        //6   1   2   5   4   3   9   7   10   8
        
        //
    
}



