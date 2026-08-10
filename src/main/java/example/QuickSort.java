package example;

public class QuickSort {

	public static void quickSort(int[] arr, int low, int high) {
		if(low < high) {
			int partitionIndex = partition(arr, low, high);
			// Looking like we're skipping the partition index as it
			// has already been put in the right place
			quickSort(arr, low, partitionIndex-1);
			quickSort(arr, partitionIndex+1, high);
		}

	}

	public static void swap(int[] arr, int pos1, int pos2) {
		int tempVal =  arr[pos1];
		arr[pos1] = arr[pos2];
		arr[pos2] = tempVal;
	}

	public static int partition(int[] arr, int low, int high) {

		int pivot = arr[high];
		int i = low - 1;

		for(int j = low; j <= high; j++) {

			if(arr[j] < pivot)
			i++;
		}

		return 0;
	}
}
