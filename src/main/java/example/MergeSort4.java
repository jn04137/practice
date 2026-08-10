package example;

import java.util.Arrays;

public class MergeSort4 {

	public static void mergeSort(int[] arr, int left, int right) {

		if(left >= right) {
			return;
		}

		int mid = left + (right - left)/2;

		mergeSort(arr, left, mid);
		mergeSort(arr, mid+1, right);
		
		merge(arr, left, mid, right);
	}
	
	public static void merge(int[] arr, int left, int mid, int right) {

		int[] leftArr = Arrays.copyOfRange(arr, left, mid+1);
		int[] rightArr = Arrays.copyOfRange(arr, mid+1, right+1);

		int leftP = 0, rightP = 0, mergeP = left;

		while(leftP < leftArr.length && rightP < rightArr.length) {
			if(leftArr[leftP] < rightArr[rightP]) {
				arr[mergeP] = leftArr[leftP];
				leftP++;
			} else {
				arr[mergeP] = rightArr[rightP];
				rightP++;
			}

			mergeP++;
		}

		while(leftP < leftArr.length) {
			arr[mergeP] = leftArr[leftP];
			leftP++;
			mergeP++;
		}
		
		while(rightP < rightArr.length) {
			arr[mergeP] = rightArr[rightP];
			rightP++;
			mergeP++;
		}
	}

}
