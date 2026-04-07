interface Sorter{
    int[] sort(int[] arr);
}

class LegacySorter {
    
    public int[] quickSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }
        quickSortHelper(arr, 0, arr.length - 1);
        return arr;
    }

    private void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
}
class SorterAdapter implements Sorter{
    private LegacySorter legacySorter = new LegacySorter();

    @Override
    public int[] sort(int[] arr) {
        return legacySorter.quickSort(arr);
    }
}
public class Main {
    public static void main(String[] args) {
        Sorter sorterAdapter = new SorterAdapter();
        int[] data = {42, 15, 8, 99, 23, 4, 16};

        int[] sortingData = sorterAdapter.sort(data);
        for (int i = 0; i < sortingData.length; i++)
            System.out.print(sortingData[i] + " ");
    }
}