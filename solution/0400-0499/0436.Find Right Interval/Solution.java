// clang-format off
// ============================================================================
// 436. 寻找右区间 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 对于每个区间 [start_i, end_i]，需要找出起点 start_j >= end_i 且 start_j 最小的区间下标 j。
// 将所有区间的 (起点, 原下标) 存入数组 arr 并按起点升序排序（保留原下标避免排序打乱索引）。
// 随后遍历每个区间，以当前终点 end_i 为目标在有序数组 arr 中二分查找第一个满足 arr[j].start >= end_i 的位置；若存在则返回 arr[j].index，否则返回 -1。
//
// 【图示推演】
// 以 intervals = [[3,4], [2,3], [1,2]] 为例：
//   带下标提取起点并排序: arr = [(1, 2), (2, 1), (3, 0)]
//   区间 0 [3,4]: 二分 >= 4 -> 越界 -> -1
//   区间 1 [2,3]: 二分 >= 3 -> (3, 0) -> 0
//   区间 2 [1,2]: 二分 >= 2 -> (2, 1) -> 1 -> 结果 [-1, 0, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，n 次二分查找耗时 O(n log n)。
// 空间复杂度：O(n)，辅助数组 arr 存放 n 个 (起点, 下标) 二元组。
// ============================================================================
// clang-format on

class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int n = intervals.length;
        int[][] arr = new int[n][0];
        // 保存每个区间的左端点及其原始索引
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {intervals[i][0], i};
        }
        // 按左端点升序排序
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 对每个区间的右端点执行二分下界查询
            int j = search(arr, intervals[i][1]);
            ans[i] = j < n ? arr[j][1] : -1;
        }
        return ans;
    }

    private int search(int[][] arr, int x) {
        int l = 0, r = arr.length;
        while (l < r) {
            // 标准二分模板：查找首个满足 arr[mid][0] >= x 的位置
            int mid = (l + r) >> 1;
            if (arr[mid][0] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}