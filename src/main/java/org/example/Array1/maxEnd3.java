package org.example.Array1;

public class maxEnd3 {

    public int[] maxEnd3(int[] nums) {
        int max;
        if (nums[0] > nums[2]) {
            max = nums[0];
        } else {
            max = nums [2];
        }
        return new int[] {max, max, max};
    }

}
