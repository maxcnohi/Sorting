public class InsertionSort
{
    public static void insertionSort(int[] arr)
    {
        for (int i = 1; i <arr.length; i++)
        {
            int current =arr[i];
            int pos = i -1;

            while (pos>= 0 && arr[pos] > current)
            {
                arr[pos+1] =arr[pos];
                pos--;
            }

            arr[pos + 1]=current;
        }
    }

    public static void main(String[] args)
    {
        int[] nums = {8, 3, 5, 2, 6, 4};
        insertionSort(nums);

        for (int i = 0; i < nums.length; i++)
        {
            System.out.print(nums[i] +" ");
        }
    }
}
