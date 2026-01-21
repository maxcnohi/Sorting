public class SelectionSort
{
    public static void selectionSort(int[] arr)
    {
        sort(arr, 0);
    }

    private static void sort(int[] arr, int start)
    {
        if (start == arr.length - 1)
        {
            return;
        }

        int minPos = start;

        for (int i = start + 1; i < arr.length; i++)
        {
            if (arr[i] < arr[minPos])
            {
                minPos = i;
            }
        }

        int temp = arr[start];
        arr[start] = arr[minPos];
        arr[minPos] = temp;

        sort(arr, start + 1);
    }

    public static void main(String[] args)
    {
        int[] nums = {4, 7, 1, 3, 2};
        selectionSort(nums);

        for (int i = 0; i < nums.length; i++)
        {
            System.out.print(nums[i] + " ");
        }
    }
}
