// clang-format off
// ============================================================================
// 2140. 解决智力问题 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i) 表示从第 i 道题开始往后能获得的最高分数；对于第 i 题（得分 p，冷冻期 b），面临「解决」或「跳过」两种选择：
// 若解决第 i 题，获得 p 分并跳至第 i + b + 1 题；若跳过第 i 题，则直接进入第 i + 1 题。用记忆化数组 f 缓存已计算的状态，避免重复递归。
// 【图示推演】
// 以 questions = [[3,2], [4,3], [4,4], [2,5]] 为例：
//   dfs(3) = max(2 + dfs(9), dfs(4)) = 2
//   dfs(2) = max(4 + dfs(7), dfs(3)) = 4
//   dfs(1) = max(4 + dfs(5), dfs(2)) = 4
//   dfs(0) = max(3 + dfs(3), dfs(1)) = max(3 + 2, 4) = 5
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为问题数量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long mostPoints(vector<vector<int>>& questions) {
        int n = questions.size();
        long long f[n];
        memset(f, 0, sizeof(f));
        auto dfs = [&](this auto&& dfs, int i) -> long long {
            // 越界表示所有题目已处理完毕，返回 0
            if (i >= n) {
                return 0;
            }
            // 命中记忆化缓存，直接返回
            if (f[i]) {
                return f[i];
            }
            int p = questions[i][0], b = questions[i][1];
            // 在「解决当前题」与「跳过当前题」之间取较大值并缓存
            return f[i] = max(p + dfs(i + b + 1), dfs(i + 1));
        };
        return dfs(0);
    }
};
