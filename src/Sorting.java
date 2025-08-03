import java.util.Arrays;

public class Sorting {

    public static void main(String[] args) {
        sortTest();
    }

    public static void sortTest() {
//        int[] unSorted = {8,2,4,1,3};
        int[] unSorted = {15,6,3,1,22,10,13};
        System.out.println("unSorted: "+Arrays.toString(unSorted));
//        bubbleSort(unSorted);
//        selectionSort(unSorted);
//        insertionSort(unSorted);
//        System.out.println("Sorted: "+Arrays.toString(quickSort(unSorted)));
//        countingSort(unSorted);
        System.out.println("Sorted: "+Arrays.toString(unSorted));
    }

    public static void bubbleSort(int[] numbers) {
        if(numbers == null)
            return;

        for(int i=0;i<numbers.length;i++) {
            boolean sorted = true;
            for(int j=1;j<numbers.length - i;j++) {
                if(numbers[j-1] > numbers[j]) {
                    sorted = false;
                    swap(numbers, j, j-1);
                }
            }
            if(sorted)
                return;
        }
    }

    private static void swap(int[] numbers, int fromIndex, int toIndex) {
        int temp = numbers[toIndex];
        numbers[toIndex] = numbers[fromIndex];
        numbers[fromIndex] = temp;
    }

    public static void selectionSort(int[] numbers) {
        for(int i=0;i<numbers.length;i++) {
            getMinimum(numbers, i);
        }
    }

    private static void getMinimum(int[] numbers, int startIndex) {
        int minimum = Integer.MAX_VALUE;
        int minIndex = 0;
        for(int i=startIndex;i<numbers.length;i++) {
            if(minimum > numbers[i]) {
                minimum = numbers[i];
                minIndex = i;
            }
        }
        swap(numbers, minIndex, startIndex);
    }

    /**
     * go from front
     * 5-> 1,3,8
     * go from back
     * 5,8 <- 1
     * [0,0,0,0,0] <- 8,5,1
     * @param numbers
     */
    public static void insertionSort(int[] numbers) {
        for(int i=1;i<numbers.length;i++) {
            int current = numbers[i];
            int j = i - 1;
            while(j >= 0 && numbers[j] > current) {
                numbers[j+1] = numbers[j];
                j--;
            }
            numbers[j+1] = current;
        }
    }

    public static int[] mergeSort(int[] numbers) {
        if(numbers.length <= 1)
            return numbers;

        int midIdx = numbers.length / 2;
        int[] firstHalf = new int[midIdx];
        int[] secondHalf = new int[numbers.length - midIdx];

        int i=0;
        int j=0;
        while(j<firstHalf.length) {
            firstHalf[j++] = numbers[i++];
        }
        firstHalf = mergeSort(firstHalf);
        j=0;
        while(j< secondHalf.length) {
            secondHalf[j++] = numbers[i++];
        }
        secondHalf = mergeSort(secondHalf);

        return merge(firstHalf, secondHalf);
    }

    public static int[] mergeSortFunctional(int[] numbers) {
        if(numbers == null || numbers.length <= 1)
            return numbers;

        int midIdx = numbers.length / 2;
        int[] firstHalf = Arrays.copyOfRange(numbers, 0, midIdx);
        int[] secondHalf = Arrays.copyOfRange(numbers, midIdx, numbers.length);

        return merge(mergeSortFunctional(firstHalf), mergeSortFunctional(secondHalf));
    }

    private static int[] merge(int[] firstHalf, int[] secondHalf) {
        int[] merged = new int[firstHalf.length + secondHalf.length];
        int i=0;
        int j=0;
        int k=0;
        while(i< firstHalf.length && j< secondHalf.length) {
            if(firstHalf[i] < secondHalf[j]) {
                merged[k++] = firstHalf[i++];
            } else {
                merged[k++] = secondHalf[j++];
            }
        }
        while(i< firstHalf.length) {
            merged[k++] = firstHalf[i++];
        }
        while (j< secondHalf.length) {
            merged[k++] = secondHalf[j++];
        }
        return merged;
    }

    public static int[] quickSort(int[] numbers) {
        quickSort(numbers, 0,numbers.length -1);
        return numbers;
    }

    private static void quickSort(int[] numbers, int start, int end) {
        if(start>=end)
            return;

        int boundary = partition(numbers, start, end);
        quickSort(numbers, start, boundary-1);
        quickSort(numbers, boundary+1, end);
    }

    private static int partition(int[] numbers, int start, int end) {
        int pivot = numbers[end];
        int boundary = start-1;
        for(int i=start;i<=end;i++) {
            if(numbers[i] <= pivot) {
                int temp = numbers[i];
                numbers[i] = numbers[++boundary];
                numbers[boundary] = temp;
            }
        }
        return boundary;
    }

    public static void countingSort(int[] numbers) {
        if(numbers == null || numbers.length == 0)
            return;

        int[] range = getRange(numbers);
        for(int digit : numbers) {
            range[digit]++;
        }
        int j=0;
        for(int i=0;i< range.length;i++) {
            while (range[i] > 0) {
                numbers[j++] = i;
                range[i]--;
            }
        }
    }

    private static int[] getRange(int[] numbers) {
        int max = Integer.MIN_VALUE;
        for(int digit : numbers) {
            if(max < digit)
                max = digit;
        }
        return new int[max+1];
    }
}
