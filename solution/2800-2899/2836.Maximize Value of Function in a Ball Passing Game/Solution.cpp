// clang-format off
// ============================================================================
// 2836. 在传球游戏中最大化函数值 - 方法一：动态规划 + 倍增
//
// 【算法思路】
// 每个玩家只有唯一的下一跳 receiver[i]，构成内向基环树（函数图），而 k 高达 10^10，适合用倍增求解。
// 定义 f[i][j] 为从玩家 i 出发传球 2^j 次到达的玩家编号，g[i][j] 为这 2^j 步路径上不含终点的玩家编号之和。
// 初始化 f[i][0] = receiver[i], g[i][0] = i；倍增转移 f[i][j] = f[f[i][j-1]][j-1]，g[i][j] = g[i][j-1] + g[f[i][j-1]][j-1]。
// 对每个起点 i，按 k 的二进制位累加 g[p][j] 并跳转 p = f[p][j]，最后加上终点编号 p 即为 f(i)。
//
// 【图示推演】
// 以 receiver = [2, 0, 1], k = 4 (二进制 100) 为例：
//   j=0 (1步): f=[2,0,1], g=[0,1,2]
//   j=1 (2步): f=[1,2,0], g=[2,1,3]
//   j=2 (4步): f=[2,0,1], g=[3,4,5]
//   起点 i=2 走 k=4 步：t = g[2][2] = 5, 终点 p = f[2][2] = 1 -> 总和 5 + 1 = 6
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，预处理倍增表与枚举起点查询均为 O(n log k)。
// 空间复杂度：O(n log k)，存储倍增表 f 与 g。
// ============================================================================
// clang-format on

class Solution {
public:
    long long getMaxFunctionValue(vector<int>& receiver, long long k) {
        // m 为 k 的二进制位数，决定倍增层数
        int n = receiver.size(), m = 64 - __builtin_clzll(k);
        vector<vector<int>> f(n, vector<int>(m));
        vector<vector<long long>> g(n, vector<long long>(m));
        for (int i = 0; i < n; ++i) {
            f[i][0] = receiver[i];
            g[i][0] = i;
        }
        for (int j = 1; j < m; ++j) {
            for (int i = 0; i < n; ++i) {
                // 倍增转移：先走 2^(j-1) 步，再走 2^(j-1) 步
                f[i][j] = f[f[i][j - 1]][j - 1];
                g[i][j] = g[i][j - 1] + g[f[i][j - 1]][j - 1];
            }
        }
        long long ans = 0;
        for (int i = 0; i < n; ++i) {
            int p = i;
            long long t = 0;
            for (int j = 0; j < m; ++j) {
                // 按 k 的二进制位拼接路径和并跳转当前位置
                if (k >> j & 1) {
                    t += g[p][j];
                    p = f[p][j];
                }
            }
            // 加上最终落点 p 的编号，更新最大函数值
            ans = max(ans, p + t);
        }
        return ans;
    }
};