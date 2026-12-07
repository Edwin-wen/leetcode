// clang-format off
// ============================================================================
// 3259. 超级饮料的最大强化能量 - 方法二：动态规划（空间优化）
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
