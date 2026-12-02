// clang-format off
// ============================================================================
// 2070. 每一个查询的最大美丽值 - 方法二：排序 + 二分查找
// 【算法思路】
// 先将物品按价格升序排序，然后从左到右预处理前缀最大美丽值，使第 i 个位置保存所有价格 <= items[i][0] 的最大美丽值。
// 对于每个查询 q，在有序的价格序列中二分查找第一个价格严格大于 q 的位置 j，
// 则 j - 1 即为最后一个价格 <= q 的物品下标；若 j - 1 < 0 说明无满足条件的物品，答案为 0，否则取预处理的前缀最大值。
// 【图示推演】
// 排序后 items:   [1,2]  [2,4]  [3,2]  [3,5]  [5,6]
// 前缀最大美丽值:   2      4      4      5      6
// 查询 q=3: 首个价格 > 3 的下标为 4 -> 取下标 3 的前缀最大值 5
// 查询 q=0: 首个价格 > 0 的下标为 0 -> 下标 -1 < 0 -> 答案为 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，排序耗时 O(n log n)，每次二分查询耗时 O(log n)。
// 空间复杂度：O(n)（若原地复用 items 则为 O(log n)）。
// ============================================================================
// clang-format on

class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        // 按价格升序排序物品
        Arrays.sort(items, (a, b) -> a[0] - b[0]);
        int n = items.length;
        int m = queries.length;
        int[] prices = new int[n];
        prices[0] = items[0][0];
        for (int i = 1; i < n; ++i) {
            prices[i] = items[i][0];
            // 原地预处理前缀最大美丽值，并提取有序价格数组
            items[i][1] = Math.max(items[i - 1][1], items[i][1]);
        }
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            // 二分查找 q + 1 的插入位置，换算为最后一个价格 <= q 的下标 j
            int j = Arrays.binarySearch(prices, queries[i] + 1);
            j = j < 0 ? -j - 2 : j - 1;
            ans[i] = j < 0 ? 0 : items[j][1];
        }
        return ans;
    }
}