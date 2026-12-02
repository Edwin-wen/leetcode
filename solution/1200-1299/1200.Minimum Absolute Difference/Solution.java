// clang-format off
// ============================================================================
// 1200. 最小绝对差 - 方法一：排序 + 两次线性扫描
// 【算法思路】
// 1. 数组元素互不相同，升序排序后任意两元素之差不小于它们之间相邻元素的差，因此最小绝对差一定出现在某对相邻元素之间。
// 2. 先排序，第一遍扫描相邻元素求出全局最小差 mi，第二遍扫描收集所有满足 arr[i+1] - arr[i] == mi 的相邻数对。
// 【图示推演】
// arr = [4, 2, 1, 3] -> 排序后 [1, 2, 3, 4]
// 相邻差: 2-1=1, 3-2=1, 4-3=1 -> 全局最小差 mi = 1
// 收集差为 1 的相邻对: [[1,2], [2,3], [3,4]]
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序主导；空间复杂度：O(log n)（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        // 排序后最小绝对差只会出现在相邻元素之间
        Arrays.sort(arr);
        int n = arr.length;
        int mi = 1 << 30;
        for (int i = 0; i < n - 1; ++i) {
            // 第一遍遍历计算全局最小差值 mi
            mi = Math.min(mi, arr[i + 1] - arr[i]);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n - 1; ++i) {
            // 第二遍遍历收集所有差等于 mi 的相邻对
            if (arr[i + 1] - arr[i] == mi) {
                ans.add(List.of(arr[i], arr[i + 1]));
            }
        }
        return ans;
    }
}