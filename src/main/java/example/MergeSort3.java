package example;

import java.util.Arrays;

public class MergeSort3 {

	public static void mergeSort(int[] arr, int left, int right) {

		if(left >= right) {
			return;
		}

		int mid = left + (right - left) / 2;
		mergeSort(arr, left, mid);
		mergeSort(arr, mid+1, right);

		merge(arr, left, mid, right);
	}

	public static void merge(int[] arr, int left, int mid, int right) {
		int[] leftArr = Arrays.copyOfRange(arr, left, mid+1);
		int[] rightArr = Arrays.copyOfRange(arr, mid+1, right+1);

		int leftPointer = 0, rightPointer = 0, mergePointer = left;

		while(leftPointer < leftArr.length && rightPointer < rightArr.length) {
			if(leftArr[leftPointer] < rightArr[rightPointer]) {
				arr[mergePointer] = leftArr[leftPointer];
				leftPointer++;
			} else {
				arr[mergePointer] = rightArr[rightPointer];
				rightPointer++;
			}
			mergePointer++;
		}

		while(leftPointer < leftArr.length) {
			arr[mergePointer] = leftArr[leftPointer];
			leftPointer++;
			mergePointer++;
		}

		while(rightPointer < rightArr.length) {
			arr[mergePointer] = rightArr[rightPointer];
			rightPointer++;
			mergePointer++;
		}
	}
}
