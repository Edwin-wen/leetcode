// clang-format off
// ============================================================================
// 1575. 统计所有可行路径 - 方法二：动态规划
//
// 【算法思路】
// 1. 定义 f[i][k] 表示从城市 i 出发、剩余油量为 k 时到达 finish 的路径数；由于到达终点后可直接停止，初始化所有 k ∈ [0, fuel] 均有 f[finish][k] = 1。
// 2. 按剩余油量 k 从小到大枚举（保证转移依赖的更小油量状态已计算），枚举城市 i 与下一城市 j != i。
// 3. 若耗油 cost = |locations[i] - locations[j]| <= k，则转移 f[i][k] = (f[i][k] + f[j][k - cost]) % mod，最终返回 f[start][fuel]。
//
// 【图示推演】
// locations = [2, 3, 6, 8, 4], start = 1, finish = 3, fuel = 5
// 初始化: f[3][0..5] = 1
// k=2: f[2][2] += f[3][0] = 1
// k=4: f[4][4] += f[3][0] + f[2][2] = 2
// k=5: f[1][5] += f[3][0] + f[2][2] + f[4][4] = 1 + 1 + 2 = 4
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * fuel)，三层循环分别枚举油量 k、起点 i 与下一城 j。
// - 空间复杂度：O(n * fuel)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int countRoutes(vector<int>& locations, int start, int finish, int fuel) {
        const int mod = 1e9 + 7;
        int n = locations.size();
        int f[n][fuel + 1];
        memset(f, 0, sizeof(f));
        for (int k = 0; k <= fuel; ++k) {
            // 处于终点时无论剩多少油，都自带 1 条原地结束的路径
            f[finish][k] = 1;
        }
        // 按剩余油量 k 从小到大填表，确保子状态已计算
        for (int k = 0; k <= fuel; ++k) {
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j < n; ++j) {
                    if (j != i && abs(locations[i] - locations[j]) <= k) {
                        // 从城市 i 耗油移动到 j，累加对应子状态路径数
                        f[i][k] = (f[i][k] + f[j][k - abs(locations[i] - locations[j])]) % mod;
                    }
                }
            }
        }
        return f[start][fuel];
    }
};