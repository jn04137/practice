package example;

import java.util.Arrays;

public class MergeSort {

	public static void mergeSort(int[] inputArr, int leftIndex, int rightIndex) {

		if(leftIndex < rightIndex) {
			
			// midIndex calculated this way to address integer overflow
			int midIndex = leftIndex + (rightIndex - leftIndex) / 2;

			mergeSort(inputArr, leftIndex, midIndex);
			mergeSort(inputArr, midIndex+1, rightIndex);
			
			merge(inputArr, leftIndex, midIndex, rightIndex);
		}
	}

	public static void merge(int[] arr, int leftIndex, int midIndex, int rightIndex) {
		
		// Need to add one more as second half would start at mid+1
		// 
		// For example list of 10, first half would be 0-4 and the second half would need to be 5-9
		// 9 / 2 = 4.5; first half right boundary (mid) would be 4, 4 is 
		// already taken care of by first list. second list needs to start at
		// one element to the right of mid

		// Needs to be plus one on the end in order to account for the exlusive boundary with copyOfRange 
		int[] newLeftArr = Arrays.copyOfRange(arr, leftIndex, midIndex + 1);
		int[] newRightArr = Arrays.copyOfRange(arr, midIndex + 1, rightIndex + 1); 

		int leftPointer = 0;
		int rightPointer = 0;
		int mergePointer = leftIndex;

		while(leftPointer < newLeftArr.length && rightPointer < newRightArr.length) {

			if(newLeftArr[leftPointer] <= newRightArr[rightPointer]) {
				arr[mergePointer] = newLeftArr[leftPointer];
				leftPointer++;
			} else {
				arr[mergePointer] = newRightArr[rightPointer];
				rightPointer++;
			}

			// Move pointer in forward original array forward after replacing
			mergePointer++;
		}
	

		while(leftPointer < newLeftArr.length) {
			arr[mergePointer] = newLeftArr[leftPointer];
			leftPointer++;
			mergePointer++;
		}
		
		while(rightPointer < newRightArr.length) {
			arr[mergePointer] = newRightArr[rightPointer];
			rightPointer++;
			mergePointer++;
		}
	}

	/*
	 * 
	 * Array of 10 elements
	 * {5, 12, 6, 2, 7, 8, 9, 29, 3, 1}
	 * mid = left + (right - left) / 2
	 *
	 * first iteration: 0 + (10-1 - 0)/2 = 5 (right would be 5 [non-inclusive])
	 *
	 * Second run on the left: 0 + (5-1 - 0) / 2 = 2 
	 * second run on the right: 5 + (10-1 - 5) / 2
	 *
	 * */
}
