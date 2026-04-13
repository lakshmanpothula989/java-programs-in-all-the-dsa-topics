// public class divideAndConquer {

//     public static void printArray(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void conquer(int arr[],int si,int mid,int ei){

//         int i = si;int j = mid+1;int k =0;
//         int temp[] = new int[ei-si+1]; 
//         while(i<=mid && j<=ei){
//             if(arr[i]<arr[j]){
//                 temp[k++] = arr[i++]; 
//             }else{
//                 temp[k++] = arr[j++];
//             }
//         }

//         while(i<=mid){
//             temp[k++] = arr[i++];
//         }

//         while(j<=ei){
//             temp[k++] = arr[j++];
//         }
        
//         for(k=0,i=si; k<temp.length; i++,k++){
//             arr[i] = temp[k];
//         }


//     }

//     public static void divide(int arr[],int si,int ei){
        
//         if(si >= ei){
//             return;
//         }
//             int mid = si+(ei-si)/2;
//             divide(arr, si, mid);
//             divide(arr, mid+1, ei);

//             //conquer
//             conquer(arr, si, mid, ei);
//     }
    
//     public static void main(String args[]){
//         int arr[] = {6,3,8,7,2,1};
//         printArray(arr);                  // time complexity = O(nlogn)
//                                           // space complexity = O(n)
//                                           // depth first method
//         divide(arr, 0, arr.length-1);
//         printArray(arr);

//     }
// }





public class divideAndConquer {

    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }


    

    public static int partition(int arr[],int si,int ei){

        int i = si-1;
        int pivot = arr[ei];

        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[i] = arr[j];
                arr[j] = temp;
                
            }
        }

            i++;

        //swap the pivot
            int temp = arr[i];
            arr[i] = pivot;
            pivot = temp;

            return i;   
    }

    public static void quickSort(int arr[],int si,int ei){
        if(si>ei){
            return;
        }
        int pIdx = partition(arr, 0, arr.length-1);

        quickSort(arr, si, pIdx-1);   //left
        quickSort(arr, pIdx+1, ei);   //right



    }
    
    
    public static void main(String args[]){
        int arr[] = {6,3,8,7,2,1};
        printArray(arr);                  // time complexity = O(nlogn)
        quickSort(arr, 0, arr.length-1);
        printArray(arr);

    }
}

// interview question = the worst case time complexity when pivot is 
// always the largest or smallest question



















