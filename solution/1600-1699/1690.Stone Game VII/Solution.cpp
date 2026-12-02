// clang-format off
// ============================================================================
// 1690. 石子游戏 VII - 方法一：记忆化搜索
// 【算法思路】
// 预处理前缀和数组 s，以便 O(1) 计算移除左端或右端石子后剩余区间的石子和。
// 定义 dfs(i, j) 表示剩余石子区间为 [i, j] 时，当前先手与后手的最大得分差值；先手移除左端或右端后，对手在子区间上变为先手，故取剩余和减去子区间结果的最大值，并用 f[i][j] 记忆化。
// 【图示推演】
// 以 stones = [5, 3, 1, 4, 2] 为例，前缀和 s = [0, 5, 8, 9, 13, 15]：
// dfs(0, 4)：
//   移除左端 5 -> 得分 10 - dfs(1, 4)
//   移除右端 2 -> 得分 13 - dfs(0, 3)
//   子区间 dfs(0, 3) = 7，故移除右端净胜 13 - 7 = 6
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n^2)，其中 n 为石子数量。
// ============================================================================
// clang-format on

class Solution {
public:
    int stoneGameVII(vector<int>& stones) {
        int n = stones.size();
        vector<vector<int>> f(n, vector<int>(n));
        vector<int> s(n + 1);
        for (int i = 0; i < n; ++i) {
            // 构建前缀和数组，便于 O(1) 查询区间和
            s[i + 1] = s[i] + stones[i];
        }
        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            if (i > j) {
                return 0;
            }
            if (f[i][j]) {
                return f[i][j];
            }
            // 移除左端石子 stones[i]，获得剩余区间 [i+1, j] 的和并减去对手优势
            int a = s[j + 1] - s[i + 1] - dfs(i + 1, j);
            // 移除右端石子 stones[j]，获得剩余区间 [i, j-1] 的和并减去对手优势
            int b = s[j] - s[i] - dfs(i, j - 1);
            return f[i][j] = max(a, b);
        };
        return dfs(0, n - 1);
    }
};
