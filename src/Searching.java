import java.util.Arrays;

public class Searching {
    public static void main(String[] args) {
        searchTest();
    }

    public static void searchTest() {
        int num = 15;
        int[] numbers = {1,3,6,10,13,15,22,61};
        System.out.println("numbers: "+ Arrays.toString(numbers));
        System.out.println("indexOf: "+num+": "+binarySearch(new int[]{17,15}, num));
    }

    public static int binarySearch(int[] numbers, int searched) {
        return binarySearch(numbers, searched, 0 , numbers.length - 1);
    }

    private static int binarySearch(int[] numbers, int searched, int start, int end) {
        if(start > end)
            return -1;

        int midIdx = (start + end) / 2;
        int mid = numbers[midIdx];
        if(mid == searched)
            return midIdx;

        if(mid < searched)
            return binarySearch(numbers, searched, midIdx + 1, end);

        return binarySearch(numbers, searched, start, midIdx - 1);
    }

    public static int binarySearchIterative(int[] numbers, int searched) {
        int start = 0;
        int end = numbers.length - 1;

        while(start <= end) {
            int midIdx = (start + end) / 2;
            int mid = numbers[midIdx];

            if(mid == searched)
                return midIdx;

            if(searched > mid) {
                start = midIdx + 1;
            } else {
                end = midIdx - 1;
            }
        }

        return -1;
    }
}
