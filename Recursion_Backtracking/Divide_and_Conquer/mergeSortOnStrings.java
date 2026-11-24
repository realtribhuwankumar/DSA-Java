package Recursion_Backtracking.Divide_and_Conquer;

public class mergeSortOnStrings {
    public static void main(String[] args) {
        String arr[] = {"Ram","Hari","Krishna","Sita","Bharat"};
        mergesortv2(arr,0,arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

    public static void mergesortv2(String []arr, int start, int end) {
        // base case 
        if (start>=end) {
            return; 
        }
        int mid = (start+end)/2;
        mergesortv2(arr, start, mid);
        mergesortv2(arr, mid+1, end);

        mergev2(arr,start,mid,end);
    }
    

    public static void mergev2(String[]arr, int start, int mid,int end) {

        String[] temp = new String[end-start+1];
        int i = start;
        int j = mid+1;
        int k = 0;

        while (i <= mid && j <= end) {
            if (arr[i].compareTo(arr[j])<0) {
                temp[k]=arr[i];
                i++;
            } else {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while (i<=mid) {
            temp[k]=arr[i];
            i++; k++;
            
        }
        while (j<=end) {
            temp[k]=arr[j];
            k++; j++;
            
        }

        for (int k2 = 0; k2 < temp.length; k2++) {
            arr[start+k2]=temp[k2];
            
        }


        
    }

}

    
