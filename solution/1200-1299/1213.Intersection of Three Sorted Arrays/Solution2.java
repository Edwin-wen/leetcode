// clang-format off
// ============================================================================
// 1213. 三个有序数组的交集 - 方法二：二分查找
// 【算法思路】
// 1. 三个数组均严格递增，无需额外计数数组：直接遍历 arr1 中的每个元素 x。
// 2. 分别在 arr2 与 arr3 中二分查找 x，若均存在则将 x 加入结果数组，自然保持升序。
// 【图示推演】
// arr1=[1,2,3,4,5], arr2=[1,2,5,7,9], arr3=[1,3,4,5,8]
// x=1: 在 arr2、arr3 中均二分命中 -> 加入 1
// x=2,3,4: 至少在一侧未命中; x=5: 两侧均命中 -> 结果 [1, 5]
// 【复杂度分析】
// 时间复杂度：O(n1 * (log n2 + log n3))；空间复杂度：O(1)（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
        List<Integer> ans = new ArrayList<>();
        for (int x : arr1) {
            // 在有序数组 arr2、arr3 中执行二分查找
            int i = Arrays.binarySearch(arr2, x);
            int j = Arrays.binarySearch(arr3, x);
            // 两次二分查找均返回非负下标说明共同存在
            if (i >= 0 && j >= 0) {
                ans.add(x);
            }
        }
        return ans;
    }
}