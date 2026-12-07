// clang-format off
// ============================================================================
// 3259. 超级饮料的最大强化能量 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][0] 表示第 i 小时处于饮用饮料 A 状态（或刚切换完准备喝 A）时的最大总能量，f[i][1] 表示第 i 小时对应饮料 B 的最大总能量。
// 对于第 i 小时，选 A 可以由第 i-1 小时继续喝 A 加上 energyDrinkA[i]，或者第 i-1 小时在喝 B、第 i 小时用来切换（不获能量）即 f[i-1][1]，两者取大；选 B 对称转移。
// 【图示推演】
// 以 A = [4, 1, 1], B = [1, 1, 3] 为例：
// i=0: f[0][0] = 4, f[0][1] = 1
// i=1: f[1][0] = max(4+1, 1) = 5, f[1][1] = max(1+1, 4) = 4（切换空档）
// i=2: f[2][0] = max(5+1, 4) = 6, f[2][1] = max(4+3, 5) = 7 -> 答案 7。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxEnergyBoost(vector<int>& energyDrinkA, vector<int>& energyDrinkB) {
        int n = energyDrinkA.size();
        vector<vector<long long>> f(n, vector<long long>(2));
        f[0][0] = energyDrinkA[0];
        f[0][1] = energyDrinkB[0];
        for (int i = 1; i < n; ++i) {
            // 第 i 小时保持喝 A 或由 B 切换空档而来
            f[i][0] = max(f[i - 1][0] + energyDrinkA[i], f[i - 1][1]);
            // 第 i 小时保持喝 B 或由 A 切换空档而来
            f[i][1] = max(f[i - 1][1] + energyDrinkB[i], f[i - 1][0]);
        }
        return max(f[n - 1][0], f[n - 1][1]);
    }
};
