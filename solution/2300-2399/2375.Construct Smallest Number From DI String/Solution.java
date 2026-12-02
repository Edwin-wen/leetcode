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
    private boolean[] vis = new boolean[10];
    private StringBuilder t = new StringBuilder();
    private String p;
    private String ans;

    public String smallestNumber(String pattern) {
        p = pattern;
        dfs(0);
        return ans;
    }

    private void dfs(int u) {
        // 已得到字典序最小的解，直接剪枝返回
        if (ans != null) {
            return;
        }
        if (u == p.length() + 1) {
            ans = t.toString();
            return;
        }
        for (int i = 1; i < 10; ++i) {
            if (!vis[i]) {
                // 剪枝：不满足 'I' 递增或 'D' 递减约束的数字跳过
                if (u > 0 && p.charAt(u - 1) == 'I' && t.charAt(u - 1) - '0' >= i) {
                    continue;
                }
                if (u > 0 && p.charAt(u - 1) == 'D' && t.charAt(u - 1) - '0' <= i) {
                    continue;
                }
                vis[i] = true;
                t.append(i);
                // 递归填下一位并在返回后回溯状态
                dfs(u + 1);
                t.deleteCharAt(t.length() - 1);
                vis[i] = false;
            }
        }
    }
}