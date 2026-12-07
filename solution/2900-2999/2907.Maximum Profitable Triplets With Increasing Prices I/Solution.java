// clang-format off
// ============================================================================
// 2907. 价格递增的最大利润三元组 I - 方法一：枚举中间元素
//
// 【题目描述】
// 给定两个长度为 n 的 下标从 0 开始 的数组 prices 和 profits。商店里有 n 件商品，其中第 i 件商品的价格为 prices[i]，利润为 profits[i]。
//
// 我们必须按照以下条件选择三件商品：
//
// - prices[i] < prices[j] < prices[k]，其中 i < j < k。
//
// 如果我们选择满足上述条件的索引 i，j 和 k 的商品，那么利润就是 profits[i] + profits[j] + profits[k]。
//
// 返回我们能得到的最大利润，如果无法选择三件满足条件的商品，则返回 -1。
//
// 示例 1：
//
// 输入： prices = [10,2,3,4], profits = [100,2,7,10]
// 输出： 19
// 解释： 我们不能选择索引为 i=0 的商品，因为不存在索引 j 和 k 满足条件。
// 所以我们能选择的唯一三元组是索引为 1，2 和 3 的商品，这是一个有效的选择，因为 prices[1] < prices[2] < prices[3]。
// 答案就是它们的利润之和，即 2 + 7 + 10 = 19。
//
// 示例 2:
//
// 输入： prices = [1,2,3,4,5], profits = [1,5,3,4,6]
// 输出： 15
// 解释： 我们可以选择任意三件商品，因为对于每个索引三元组 i，j 和 k 满足 i < j < k，条件都成立。
// 因此我们能得到的最大利润就是三件最赚钱的商品，它们的索引分别是 1，3 和 4。
// 答案就是它们的利润之和，即 5 + 4 + 6 = 15。
//
// 示例 3:
//
// 输入： prices = [4,3,2,1], profits = [33,20,19,87]
// 输出： -1
// 解释： 我们不能选择任何满足条件的索引三元组，所以我们返回 -1。
//
// 提示：
//
// - 3 <= prices.length == profits.length <= 2000
//
// - 1 <= prices[i] <= 10^6
//
// - 1 <= profits[i] <= 10^6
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