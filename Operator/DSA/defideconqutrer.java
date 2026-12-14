package DSA;
public class defideconqutrer {
    //merge sort we convert unsorted array from sorted array;
    public static void main(String args[]){
        int arr[]={2,4,5,29,73};
        Quicksort(arr,0,arr.length-1);
        printArr(arr);
    }
    public static void printArr(int arr[]){
        for( int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"");
        }
        System.out.println();
    }
    public static void mergeShort(int arr[],int si, int ei){
        if(si>=ei){
            return;
        }
        // kaam 
        int mid= si+(si-si)/2;
        mergeShort(arr,si,mid);//left part
        mergeShort(arr,mid+1,ei);//right part
        merge(arr,si,mid,ei);

    }//compare the index of both array 
    public static void merge(int arr[],int si,int mid,int ei){
        int temp[] = new int [ei-si+1];//because our index is start from index 0:
        int i = si;// iterator fot the left part after the divide into two part:
        int j= mid+1;// iteratot for the right side after the divide into two part:
        int k = 0;// iterator for temp arr
        while(i<=mid&& j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;//k++;
            }else{
                temp[k]=arr[j];
                j++;//k++;

                
            }
            k++;
        }//left part
        while(i<=mid){
            temp[k++]=arr[i++];//uniart operator
        }

        
        while(i<=ei){
            temp[k++]=arr[j++];//uniart operator
        }
    

        //copy temp to original arr
        for(k=0,i=si;k<temp.length;k++,i++)
           arr[i]=temp[k];

    }
    
    // quick sort  means pivot and partiotion;

    public static void printArr(int arr[]){
      for( int i=0; i<=arr.length;i++){

      
      System.out.print(arr[i]+"");
    }
      System.out.println();
    }
    public static void main(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        //last element
        int pidx=partition(arr,si,ei);
        Quicksort(arr,si,pidx-1);//left
        Quicksort(arr,pidx+1,ei);//right
    }
    public static int partition(int arr[],int si, int ei){
        int pivot = arr[ei];
        int i = si-1;//  to make for smaller than pivot
        for(int j=si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei]=arr[i];
        arr[i]=temp;
        return i;
      
    }
    // serch in rotates sorted array :
    // solve by yourself thid code after solve here go on leetcode and solve the question :
    


    

}
