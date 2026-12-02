// clang-format off
// ============================================================================
// 2585. 获得分数的方法数 - 方法一：动态规划
//
// 【算法思路】
// 1. 本题是典型的多重背包求方案数问题：定义 f[i][j] 表示仅使用前 i 种类型的题目，恰好获得 j 分的方法数，初始 f[0][0] = 1。
// 2. 枚举第 i 种题目的作答数量 k ∈ [0, count]，当 j >= k * marks 时，从上一层状态 f[i - 1][j - k * marks] 累加方案数并对 10^9 + 7 取模。
// 3. 遍历完所有题目类型后，f[n][target] 即为恰好得到 target 分的总方案数。
//
// 【图示推演】
// 示例: target = 6, types = [[6,1], [3,2], [2,3]]
// 初始 f[0] = [1, 0, 0, 0, 0, 0, 0]
// i=1 (6道1分): f[1] = [1, 1, 1, 1, 1, 1, 1]
// i=2 (3道2分): f[2][6] = f[1][6]+f[1][4]+f[1][2]+f[1][0] = 4
// i=3 (2道3分): f[3][6] = f[2][6]+f[2][3]+f[2][0] = 4+2+1 = 7
//
// 【复杂度分析】
// 时间复杂度：O(n * target * C)，空间复杂度：O(n * target)，其中 C 为单类题目数量上限。
// ============================================================================
// clang-format on

class Solution {
public:
    int waysToReachTarget(int target, vector<vector<int>>& types) {
        int n = types.size();
        const int mod = 1e9 + 7;
        int f[n + 1][target + 1];
        memset(f, 0, sizeof(f));
        // 前 0 种题得到 0 分的方案数为 1
        f[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            int count = types[i - 1][0], marks = types[i - 1][1];
            for (int j = 0; j <= target; ++j) {
                // 枚举第 i 种题目选择的道数 k
                for (int k = 0; k <= count; ++k) {
                    if (j >= k * marks) {
                        // 累加从前 i-1 种题转移过来的方案数并取模
                        f[i][j] = (f[i][j] + f[i - 1][j - k * marks]) % mod;
                    }
                }
            }
        }
        return f[n][target];
    }
};