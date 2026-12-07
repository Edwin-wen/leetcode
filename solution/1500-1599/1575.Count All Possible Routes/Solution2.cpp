// clang-format off
// ============================================================================
// 1575. 统计所有可行路径 - 方法二：动态规划
//
// 【题目描述】
// 给你一个 互不相同 的整数数组，其中 locations[i] 表示第 i 个城市的位置。同时给你 start，finish 和 fuel 分别表示出发城市、目的地城市和你初始拥有的汽油总量
//
// 每一步中，如果你在城市 i ，你可以选择任意一个城市 j ，满足 j != i 且 0 <= j < locations.length ，并移动到城市 j 。从城市 i 移动到 j 消耗的汽油量为 |locations[i] - locations[j]|，|x| 表示 x 的绝对值。
//
// 请注意， fuel 任何时刻都 不能 为负，且你 可以 经过任意城市超过一次（包括 start 和 finish ）。
//
// 请你返回从 start 到 finish 所有可能路径的数目。
//
// 由于答案可能很大， 请将它对 10^9 + 7 取余后返回。
//
// 示例 1：
//
// 输入：locations = [2,3,6,8,4], start = 1, finish = 3, fuel = 5
// 输出：4
// 解释：以下为所有可能路径，每一条都用了 5 单位的汽油：
// 1 -> 3
// 1 -> 2 -> 3
// 1 -> 4 -> 3
// 1 -> 4 -> 2 -> 3
//
// 示例 2：
//
// 输入：locations = [4,3,1], start = 1, finish = 0, fuel = 6
// 输出：5
// 解释：以下为所有可能的路径：
// 1 -> 0，使用汽油量为 fuel = 1
// 1 -> 2 -> 0，使用汽油量为 fuel = 5
// 1 -> 2 -> 1 -> 0，使用汽油量为 fuel = 5
// 1 -> 0 -> 1 -> 0，使用汽油量为 fuel = 3
// 1 -> 0 -> 1 -> 0 -> 1 -> 0，使用汽油量为 fuel = 5
//
// 示例 3：
//
// 输入：locations = [5,2,1], start = 0, finish = 2, fuel = 3
// 输出：0
// 解释：没有办法只用 3 单位的汽油从 0 到达 2 。因为最短路径需要 4 单位的汽油。
//
// 提示：
//
// - 2 <= locations.length <= 100
//
// - 1 <= locations[i] <= 10^9
//
// - 所有 locations 中的整数 互不相同 。
//
// - 0 <= start, finish < locations.length
//
// - 1 <= fuel <= 200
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