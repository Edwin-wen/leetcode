// clang-format off
// ============================================================================
// 2463. 最小移动总距离 - 方法一：记忆化搜索
//
// 【算法思路】
// 由邻项交换法可知，将机器人位置与工厂位置均按坐标升序排序后，最优方案中每个工厂维修的机器人必然是排序后的一段连续区间（不会出现路径交叉）。
// 定义 dfs(i, j) 表示从第 i 个机器人开始、仅使用第 j 个及之后的工厂维修全部剩余机器人的最小总移动距离，答案为 dfs(0, 0)。
// 对当前工厂 j，可以选择不修任何机器人（转移到 dfs(i, j+1)），或者枚举维修连续的 1..limit[j] 个机器人，累加移动距离 t 并转移到 t + dfs(i + k + 1, j + 1)，记忆化存储状态 (i, j)。
//
// 【图示推演】
// 示例：robot = [0, 4, 6], factory = [[2, 2], [6, 2]]
// dfs(0, 0) 考虑工厂0(位置2, 上限2):
//   ├─ 修0个 -> dfs(0, 1)
//   ├─ 修1个(机器人0) -> |0-2| + dfs(1, 1) = 2 + (|4-6|+|6-6|) = 4
//   └─ 修2个(机器人0,1) -> (|0-2|+|4-2|) + dfs(2, 1) = 4 + |6-6| = 4
// 最小总移动距离为 4
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n)，状态数 O(m * n)，每个状态最多枚举 O(m) 个机器人，m、n 分别为机器人与工厂数。
// - 空间复杂度：O(m * n)，用于记忆化表与递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumTotalDistance(vector<int>& robot, vector<vector<int>>& factory) {
        // 将机器人和工厂按坐标升序排列，保证最优分配不交叉
        ranges::sort(robot);
        ranges::sort(factory);
        using ll = long long;
        vector<vector<ll>> f(robot.size(), vector<ll>(factory.size(), -1));

        auto dfs = [&](this auto&& dfs, int i, int j) -> ll {
            if (i == robot.size()) {
                return 0;
            }
            if (j == factory.size()) {
                return 1e15;
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }
            // 决策1：第 j 个工厂不维修任何机器人，直接跳到下一工厂
            ll ans = dfs(i, j + 1);
            ll t = 0;
            for (int k = 0; k < factory[j][1]; ++k) {
                if (i + k >= robot.size()) {
                    break;
                }
                // 决策2：枚举第 j 个工厂连续维修 1..limit 个机器人并累加移动距离
                t += abs(robot[i + k] - factory[j][0]);
                ans = min(ans, t + dfs(i + k + 1, j + 1));
            }
            f[i][j] = ans;
            return ans;
        };
        return dfs(0, 0);
    }
};
