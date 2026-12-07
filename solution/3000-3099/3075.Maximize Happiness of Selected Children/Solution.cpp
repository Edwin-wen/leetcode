// clang-format off
// ============================================================================
// 3075. 幸福值最大化的选择方案 - 方法一：贪心 + 排序
//
// 【算法思路】
// 1. 每轮选出一个孩子后，其余未选孩子的幸福值都会减 1（最低减至 0），因此后选的孩子损失更大，应贪心地优先选择初始幸福值最大的孩子。
// 2. 将数组 happiness 按降序排列（或升序后从末尾倒序遍历），第 i（0-based）个被选中的孩子实际贡献为 max(happiness[i] - i, 0)。
// 3. 累加前 k 个孩子的实际贡献即为最大幸福值之和。
//
// 【图示推演】
// 以 happiness = [1, 2, 3], k = 2 为例，降序排序得 [3, 2, 1]：
// i = 0：选 3，实际贡献 max(3 - 0, 0) = 3，累加 ans = 3
// i = 1：选 2，实际贡献 max(2 - 1, 0) = 1，累加 ans = 4
// 共选 2 个孩子，返回最大幸福值和 4。
//
// 【复杂度分析】
// 时间复杂度：O(n log n + k)，其中 n 为数组 happiness 的长度。
// 空间复杂度：O(log n)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maximumHappinessSum(vector<int>& happiness, int k) {
        // 按幸福值降序排列，优先选择幸福值最大的孩子
        sort(happiness.rbegin(), happiness.rend());
        long long ans = 0;
        for (int i = 0, n = happiness.size(); i < k; ++i) {
            // 第 i 轮被选中的孩子此前已衰减 i 次，与 0 取最大值累加
            int x = happiness[i] - i;
            ans += max(x, 0);
        }
        return ans;
    }
};