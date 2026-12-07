// clang-format off
// ============================================================================
// 3661. 可以被机器人摧毁的最大墙壁数目 - 方法一：记忆化搜索
// 【算法思路】
// 将机器人按位置升序排序，墙壁位置也升序排序。定义 dfs(i, j) 表示决策前 i + 1 个机器人、且第 i + 1 个机器人发射方向为 j（0 表示向左，1 表示向右）时最多可摧毁的墙壁数。
// 对于第 i 个机器人：若向左发射，有效射程左界被第 i - 1 个机器人阻挡，用二分统计 [left, pos[i]] 内的墙数并加上 dfs(i - 1, 0)；若向右发射，右界不仅被第 i + 1 个机器人阻挡，当 j == 0 时还需扣除第 i + 1 个机器人向左已摧毁的区间避免重复计数，统计 [pos[i], right] 内墙数并加上 dfs(i - 1, 1)，取两者最大值并记忆化。
// 【图示推演】
// 示例 robots=[2,10], dist=[1,5], walls=[2,5,7]：
//   dfs(1, 1): 机器人10 向左射程 [5,10] 毁墙 {5,7}(2面) + dfs(0, 0)
//   dfs(0, 0): 机器人2 向左射程 [1,2] 毁墙 {2}(1面) + dfs(-1, 0) = 1
//   合计 2 + 1 = 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O((n + m) log m + n log n)，排序及每次状态转移在 walls 上二分；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxWalls(vector<int>& robots, vector<int>& distance, vector<int>& walls) {
        int n = robots.size();
        vector<pair<int, int>> arr(n);
        for (int i = 0; i < n; i++) {
            arr[i] = {robots[i], distance[i]};
        }
        ranges::sort(arr, {}, &pair<int, int>::first);
        ranges::sort(walls);

        vector f(n, vector<int>(2, -1));

        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i < 0) {
                return 0;
            }
            if (f[i][j] != -1) {
                return f[i][j];
            }

            int left = arr[i].first - arr[i].second;
            if (i > 0) {
                // 向左发射时被左侧相邻机器人阻挡，左界不越过 arr[i-1].first + 1
                left = max(left, arr[i - 1].first + 1);
            }
            int l = ranges::lower_bound(walls, left) - walls.begin();
            int r = ranges::lower_bound(walls, arr[i].first + 1) - walls.begin();
            int ans = dfs(i - 1, 0) + (r - l);

            int right = arr[i].first + arr[i].second;
            if (i + 1 < n) {
                if (j == 0) {
                    // 若右侧机器人向左发射(j==0)，截断右界避免重复统计重叠区间的墙
                    right = min(right, arr[i + 1].first - arr[i + 1].second - 1);
                } else {
                    right = min(right, arr[i + 1].first - 1);
                }
            }
            l = ranges::lower_bound(walls, arr[i].first) - walls.begin();
            r = ranges::lower_bound(walls, right + 1) - walls.begin();
            // 在向左发射与向右发射两种选择中取最大摧毁墙数并记忆化
            ans = max(ans, dfs(i - 1, 1) + (r - l));

            return f[i][j] = ans;
        };

        return dfs(n - 1, 1);
    }
};
