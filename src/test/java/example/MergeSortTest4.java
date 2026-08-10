package example;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class MergeSortTest4 {
	
	@Test
	public void testMergeSort1() {
		int[] arr1 = {9, 8, 3, 10, 7, 6};
		MergeSort4.mergeSort(arr1, 0, arr1.length-1);
		System.out.println(arr1);

		System.out.println(Arrays.toString(arr1));

		assertArrayEquals(new int[]{3, 6, 7, 8, 9, 10}, arr1);
	}

	@Test
	public void testMergeSort() {
		int[] arr1 = {5, 12, 6, 2, 7, 8, 9, 29, 3, 1};
		MergeSort4.mergeSort(arr1, 0, arr1.length-1);
		System.out.println(Arrays.toString(arr1));

		System.out.println(Arrays.toString(arr1));

		assertArrayEquals(new int[]{1, 2, 3, 5, 6, 7, 8, 9, 12, 29}, arr1);
	}
}
