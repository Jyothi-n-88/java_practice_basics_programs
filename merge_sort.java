//Merge Sort Algorithm in Java
//TC : O(n log n)
//SC : O(n) {as temp array is used}
public class MergeSort 
{
    public static void merge(int arr[],int si, int mid, int ei)
    {
        int temp[] = new int[ei - si + 1];//temporary array used to store the merged array
        int i = si;//indx for left subarray
        int j = mid + 1;//indx for right subarray
        int k = 0;//indx for temp array

        while(i <= mid && j <= ei)
        {
            if(arr[i] < arr[j])
            {
                temp[k] = arr[i];
                i++;
            }
            else
            {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while(i <= mid)//if any elements are left in the left subarray
        {
            temp[k++] = arr[i++];
        }

        while(j <= ei)//if any elements are left in the right subarray
        {
            temp[k++] = arr[j++];
        }

        for(k = 0, i = si; k < temp.length; k++, i++)//copying the elements from temp array to original array
        {
            arr[i] = temp[k];
        }
    }
    public static void mergeSort(int arr[], int si, int ei)
    {
        if(si >= ei)//base case if the array has only one element or no elements
        {
            return;
        }
        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid);//sorting the left subarray
        mergeSort(arr, mid + 1, ei);//sorting the right subarray
        merge(arr, si, mid, ei);//merging the two sorted subarrays
    }
    public static void main(String[] args) 
    {
        int arr[] = {6, 3, 9, 5, 2, 8};
        int n = arr.length;
        mergeSort(arr, 0, n - 1);
        for(int i = 0; i < n; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}