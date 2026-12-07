// clang-format off
// ============================================================================
// 4043. 恰好有 K 对相等相邻字符的循环移位数量 - 方法一：模拟
// 【算法思路】
// 先线性扫描原串 s 计算初始得分 score（满足 s[i] == s[i+1] 的相邻对数），若 score == k 则答案加 1。
// 每次循环左移 1 位，仅两处相邻关系发生变化：原串首部断开失去一对 (s[t], s[t+1])，串尾拼接新增一对 (s[t-1], s[t])（下标模 n）。
// 据此在 O(1) 时间内增量更新 score，遍历全部 n - 1 次移位统计 score == k 的次数。
// 【图示推演】
// 示例 s = 「aab」, k = 1：
//   初始 「aab」: score = 1 == k -> ans = 1
//   左移 1 次 -> 「aba」: 尾部新增 (b,a) 不等 +0，首部断开 (a,a) 相等 -1 -> score = 0
//   左移 2 次 -> 「baa」: 尾部新增 (a,a) 相等 +1，首部断开 (a,b) 不等 -0 -> score = 1 == k -> ans = 2
//   返回 2
// 【复杂度分析】
// 时间复杂度：O(n)，计算初始得分与模拟 n - 1 次移位各 O(n)。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();
        int score = 0;

        // 计算原串的初始得分 score
        for (int i = 0; i < n - 1; i++) {
            score += s.charAt(i) == s.charAt(i + 1) ? 1 : 0;
        }

        int ans = score == k ? 1 : 0;

        for (int i = n; i < n * 2 - 1; i++) {
            // 加上循环移位后在尾部新产生的相邻字符对贡献
            score += s.charAt(i % n) == s.charAt((i - 1) % n) ? 1 : 0;
            // 减去原首部断开的相邻字符对贡献
            score -= s.charAt(i % n) == s.charAt((i + 1) % n) ? 1 : 0;
            ans += score == k ? 1 : 0;
        }

        return ans;
    }
}