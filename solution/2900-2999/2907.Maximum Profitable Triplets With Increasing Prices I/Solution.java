// clang-format off
// ============================================================================
// 2907. 价格递增的最大利润三元组 I - 方法一：枚举中间元素
//
// 【算法思路】
// 合法三元组 (i, j, k) 要求 i < j < k 且 prices[i] < prices[j] < prices[k]，固定中间下标 j 后，左右两侧的选择相互独立。
// 对每个中间位置 j，分别线性扫描左侧寻找价格更小的最大利润 left，以及右侧寻找价格更大的最大利润 right；若两侧均存在合法元素，则用 left + profits[j] + right 更新答案。
//
// 【图示推演】
// 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10] 为例：
//   j=0 (price=10): 左侧无元素 -> 无效
//   j=1 (price=2):  左侧无 price<2 -> 无效
//   j=2 (price=3):  左侧 price<3 的最大利润 left=2 (i=1)，右侧 price>3 的最大利润 right=10 (k=3) -> ans = 2+7+10 = 19
//   j=3 (price=4):  右侧无元素 -> 无效
//   最终返回 19
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为数组长度，外层枚举中间元素 j，内层线性扫描左右两侧。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxProfit(int[] prices, int[] profits) {
        int n = prices.length;
        int ans = -1;
        for (int j = 0; j < n; ++j) {
            int left = 0, right = 0;
            for (int i = 0; i < j; ++i) {
                // 筛选左侧价格严格小于当前商品的项并维护最大利润
                if (prices[i] < prices[j]) {
                    left = Math.max(left, profits[i]);
                }
            }
            for (int k = j + 1; k < n; ++k) {
                // 筛选右侧价格严格大于当前商品的项并维护最大利润
                if (prices[j] < prices[k]) {
                    right = Math.max(right, profits[k]);
                }
            }
            // 左右两侧均存在合法商品时，更新三元组最大利润和
            if (left > 0 && right > 0) {
                ans = Math.max(ans, left + profits[j] + right);
            }
        }
        return ans;
    }
}