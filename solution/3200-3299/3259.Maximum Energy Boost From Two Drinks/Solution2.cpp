// clang-format off
// ============================================================================
// 3259. 超级饮料的最大强化能量 - 方法二：动态规划（空间优化）
// 【题目描述】
// 来自未来的体育科学家给你两个整数数组 energyDrinkA 和 energyDrinkB，数组长度都等于 n。这两个数组分别代表 A、B 两种不同能量饮料每小时所能提供的强化能量。
//
// 你需要每小时饮用一种能量饮料来 最大化 你的总强化能量。然而，如果从一种能量饮料切换到另一种，你需要等待一小时来梳理身体的能量体系（在那个小时里你将不会获得任何强化能量）。
//
// 返回在接下来的 n 小时内你能获得的 最大 总强化能量。
//
// 注意 你可以选择从饮用任意一种能量饮料开始。
//
// 示例 1：
//
// 输入：energyDrinkA = [1,3,1], energyDrinkB = [3,1,1]
//
// 输出：5
//
// 解释：
//
// 要想获得 5 点强化能量，需要选择只饮用能量饮料 A（或者只饮用 B）。
//
// 示例 2：
//
// 输入：energyDrinkA = [4,1,1], energyDrinkB = [1,1,3]
//
// 输出：7
//
// 解释：
//
// - 第一个小时饮用能量饮料 A。
//
// - 切换到能量饮料 B ，在第二个小时无法获得强化能量。
//
// - 第三个小时饮用能量饮料 B ，并获得强化能量。
//
// 提示：
//
// - n == energyDrinkA.length == energyDrinkB.length
//
// - 3 <= n <= 10^5
//
// - 1 <= energyDrinkA[i], energyDrinkB[i] <= 10^5
//
// 【算法思路】
// 在方法一的状态转移中，第 i 小时的状态仅依赖第 i - 1 小时的两个状态值。
// 因此只需用两个滚动变量 f、g 分别维护当前时刻处于饮料 A、饮料 B 状态的最大强化能量，每步同步更新 f = max(f + A[i], g) 与 g = max(g + B[i], f)，将空间复杂度降至 O(1)。
// 【图示推演】
// 以 A = [4, 1, 1], B = [1, 1, 3] 为例：
// 初始: f = 4, g = 1
// i=1: ff = max(4+1, 1) = 5, g = max(1+1, 4) = 4, f = 5
// i=2: ff = max(5+1, 4) = 6, g = max(4+3, 5) = 7, f = 6 -> 返回 max(6, 7) = 7。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxEnergyBoost(vector<int>& energyDrinkA, vector<int>& energyDrinkB) {
        int n = energyDrinkA.size();
        long long f = energyDrinkA[0], g = energyDrinkB[0];
        for (int i = 1; i < n; ++i) {
            // 暂存新状态 ff，避免覆盖旧 f 影响 g 的转移
            long long ff = max(f + energyDrinkA[i], g);
            // 同步更新当前处于 B 状态的最大能量 g
            g = max(g + energyDrinkB[i], f);
            f = ff;
        }
        return max(f, g);
    }
};
