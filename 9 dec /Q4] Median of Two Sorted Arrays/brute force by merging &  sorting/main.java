class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[] All = new int[m + n];
        System.arraycopy(nums1, 0, All, 0, m);
        System.arraycopy(nums2, 0, All, m, n);
        java.util.Arrays.sort(All);

        int Len = All.length;
        if (Len % 2 == 1) {
            return All[Len / 2];
        }
        return (All[Len / 2 - 1] + All[Len / 2]) / 2.0;
    }
}
