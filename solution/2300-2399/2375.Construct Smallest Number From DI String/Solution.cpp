// clang-format off
// ============================================================================
// 2375. 根据模式串构造最小数字 - 方法一：DFS 回溯
//
// 【算法思路】
// 模式串长度 n <= 8，数字 1~9 每个至多使用一次。定义 dfs(u) 表示正在构造结果串的第 u 位（共需填 n + 1 位）。
// 每层按数字 1 到 9 从小到大枚举未使用的数字 i，检查其是否满足 pattern[u-1] 对应的上升 ('I') 或下降 ('D') 约束；由于从小到大尝试，首次填满 n + 1 位得到的字符串必然字典序最小，立即记录并剪枝返回。
//
// 【图示推演】
// 示例：pattern = 「DDD」
//   尝试首位 1,2,3 均无法连续下降 3 次 -> 回溯
//   首位取 4 -> 依次尝试最小合法下降序列 4 -> 3 -> 2 -> 1
//   首次达到长度 4，得到最小字典序解 「4321」 并终止搜索
//
// 【复杂度分析】
// 时间复杂度：O(n!)，最坏情况下枚举排列，实际因严格剪枝与首解即停极快。
// 空间复杂度：O(n)，用于访问标记数组、临时路径与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    string ans = "";
    string pattern;
    vector<bool> vis;
    string t = "";

    string smallestNumber(string pattern) {
        this->pattern = pattern;
        vis.assign(10, false);
        dfs(0);
        return ans;
    }

    void dfs(int u) {
        // 已找到字典序最小的首个合法解，直接剪枝返回
        if (ans != "") return;
        if (u == pattern.size() + 1) {
            ans = t;
            return;
        }
        for (int i = 1; i < 10; ++i) {
            if (!vis[i]) {
                // 根据前一位模式 'I'/'D' 校验当前候选数字的升降约束
                if (u && pattern[u - 1] == 'I' && t.back() - '0' >= i) continue;
                if (u && pattern[u - 1] == 'D' && t.back() - '0' <= i) continue;
                vis[i] = true;
                t += to_string(i);
                // 递归构造下一位并在返回后撤销选择（回溯）
                dfs(u + 1);
                t.pop_back();
                vis[i] = false;
            }
        }
    }
};