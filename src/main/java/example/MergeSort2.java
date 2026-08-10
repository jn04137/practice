package example;

import java.util.Arrays;

public class MergeSort2 {

	public static void mergeSort(int[] arr, int left, int right) {

		if(left < right) {
			int mid = left + (right - left) / 2;


			// list of { 3, 7, 8, 2, 3, 0 }
			mergeSort(arr, left, mid);
			mergeSort(arr, mid+1, right);
		

			merge(arr, left, mid, right);
		}
	}

	public static void merge(int[] arr, int left, int mid, int right) {

		int[] leftList = Arrays.copyOfRange(arr, left, mid+1);
		int[] rightList = Arrays.copyOfRange(arr, mid+1, right+1);

		int leftPointer = 0;
		int rightPointer = 0;
		int mergePointer = left;

		while(leftPointer < leftList.length && rightPointer < rightList.length) {
			if(leftList[leftPointer] <= rightList[rightPointer]) {
				arr[mergePointer] = leftList[leftPointer];
				leftPointer++;
			} else {
				arr[mergePointer] = rightList[rightPointer];
				rightPointer++;
			}
			mergePointer++;
		}

		while(leftPointer < leftList.length) {
			arr[mergePointer] = leftList[leftPointer];
			leftPointer++;
			mergePointer++;
		}
		
		while(rightPointer < rightList.length) {
			arr[mergePointer] = rightList[rightPointer];
			rightPointer++;
			mergePointer++;
		}
	}
}
