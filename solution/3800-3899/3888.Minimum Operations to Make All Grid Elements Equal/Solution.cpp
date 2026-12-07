// clang-format off
// ============================================================================
// 3888. 使所有网格元素相等的最小操作次数 - 方法一：二维差分 + 贪心
// 【算法思路】
// 由于每次操作只能将 k x k 子矩阵全体加 1，最终目标值 T 至少为网格最大值 mx；从左上到右下扫描时，位置 (i, j) 无法被后续更靠右下的操作覆盖，因此若当前值小于 T，必须以 (i, j) 为左上角执行 T - cur 次操作。
// 使用二维差分数组 diff 实时维护二维前缀和以 O(1) 读取累计增量，并以 O(1) 标记 k x k 区域增量；只需尝试 T = mx 和 T = mx + 1，若均不可行则返回 -1。
// 【图示推演】
// 以 grid = [[3, 3, 5], [3, 3, 5]], k = 2 为例（mx = 5）：
//   尝试 T = 5：(1,1) 当前值 3 < 5，以 (1,1) 为左上角执行 2 次 2x2 加 1 操作
//   二维差分标记 diff[1][1]+=2, diff[3][1]-=2, diff[1][3]-=2, diff[3][3]+=2
//   后续 (1,2), (2,1), (2,2) 累加增量后均为 5，(1,3), (2,3) 原值为 5 -> 总操作数 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m、n 为网格行列数；空间复杂度：O(m * n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minOperations(vector<vector<int>>& grid, int k) {
        int m = grid.size();
        int n = grid[0].size();
        int mx = grid[0][0];
        for (auto& row : grid) {
            for (int val : row) {
                mx = max(mx, val);
            }
        }

        auto check = [&](int target) -> long long {
            vector<vector<long long>> diff(m + 2, vector<long long>(n + 2, 0));
            long long total_ops = 0;

            for (int i = 1; i <= m; ++i) {
                for (int j = 1; j <= n; ++j) {
                    // 通过二维前缀和实时还原当前格子的累计增量
                    diff[i][j] += diff[i - 1][j] + diff[i][j - 1] - diff[i - 1][j - 1];
                    long long cur_val = grid[i - 1][j - 1] + diff[i][j];

                    if (cur_val > target) {
                        return -1;
                    }

                    if (cur_val < target) {
                        // 以 (i, j) 为左上角的 k x k 子矩阵越界则当前目标值不可行
                        if (i + k - 1 > m || j + k - 1 > n) {
                            return -1;
                        }

                        long long needed = target - cur_val;
                        total_ops += needed;
                        // 在二维差分数组上 O(1) 标记 k x k 区域的增量 needed
                        diff[i][j] += needed;
                        diff[i + k][j] -= needed;
                        diff[i][j + k] -= needed;
                        diff[i + k][j + k] += needed;
                    }
                }
            }

            return total_ops;
        };

        // 只需尝试目标值 mx 与 mx + 1，首个可行结果即为最少操作数
        for (int t = mx; t <= mx + 1; ++t) {
            long long res = check(t);
            if (res != -1) {
                return res;
            }
        }

        return -1;
    }
};
