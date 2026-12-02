// clang-format off
// ============================================================================
// 764. 最大加号标志 - 方法一：动态规划
// 【算法思路】
// 以网格 (i, j) 为中心的最大加号阶数，等于该点向上、下、左、右四个方向连续 1 的长度（含自身）的最小值。定义 dp[i][j] 初始为 n，先将所有地雷位置 mines 标记为 0。
// 对每一行/列 i，使用双指针 j（从 0 到 n-1）和 k（从 n-1 到 0）在一趟循环内同步维护四个方向的连续 1 计数 left、right、up、down，并将对应位置的 dp 值与四向计数逐一取最小值。最终全表 dp 的最大值即为答案。
// 【图示推演】
// 以 n = 3, mines = [[0, 0]] 为例：
//   网格：0 1 1 / 1 1 1 / 1 1 1
//   中心 (1, 1) 四方向连续 1 长度：left=2, right=2, up=2, down=2 -> dp[1][1] = 2
//   其余边缘点至少有一个方向长度为 1（或自身为 0），故最大加号阶数为 2。
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个格子在四个方向各被线性扫描一次。
// 空间复杂度：O(n^2)，用于存储 n x n 的状态数组 dp。
// ============================================================================
// clang-format on

class Solution {
public:
    int orderOfLargestPlusSign(int n, vector<vector<int>>& mines) {
        vector<vector<int>> dp(n, vector<int>(n, n));
        // 将所有地雷格子置为 0，其余格子初始化为 n
        for (auto& e : mines) dp[e[0]][e[1]] = 0;
        for (int i = 0; i < n; ++i) {
            int left = 0, right = 0, up = 0, down = 0;
            // 双指针 j、k 同步扫描，一趟内更新左/右/上/下四向连续 1 长度
            for (int j = 0, k = n - 1; j < n; ++j, --k) {
                left = dp[i][j] ? left + 1 : 0;
                right = dp[i][k] ? right + 1 : 0;
                up = dp[j][i] ? up + 1 : 0;
                down = dp[k][i] ? down + 1 : 0;
                // 将每个格子的 dp 值与四个方向的臂长取最小值
                dp[i][j] = min(dp[i][j], left);
                dp[i][k] = min(dp[i][k], right);
                dp[j][i] = min(dp[j][i], up);
                dp[k][i] = min(dp[k][i], down);
            }
        }
        int ans = 0;
        for (auto& e : dp) ans = max(ans, *max_element(e.begin(), e.end()));
        return ans;
    }
};