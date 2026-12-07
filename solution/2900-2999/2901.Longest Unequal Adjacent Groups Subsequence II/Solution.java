// clang-format off
// ============================================================================
// 2901. 最长相邻不相等子序列 II - 方法一：动态规划
//
// 【算法思路】
// 与 I 题不同，相邻两项除 groups 不同外，还要求单词长度相等且汉明距离恰为 1，需要用动态规划求解最长合法子序列。
// 定义 f[i] 为以第 i 个单词结尾的最长合法子序列长度，g[i] 记录其最优前驱下标（初始 f[i]=1, g[i]=-1）。
// 枚举 j < i，若 groups[i] != groups[j]、f[j] + 1 > f[i] 且两词汉明距离为 1，则更新 f[i] 与 g[i]；最后从最大值下标沿 g 回溯并反转得到结果。
//
// 【图示推演】
// 示例：words = [「bab」, 「dab」, 「cab」], groups = [1, 2, 2]
// i=0: f[0]=1, g[0]=-1
// i=1: 与 0 组别不同且汉明距离=1 -> f[1]=2, g[1]=0
// i=2: 与 0 组别不同且汉明距离=1 -> f[2]=2, g[2]=0；与 1 同组跳过
// 取 f[i]==2（如 i=1）沿 g 回溯：1 -> 0，反转得 [「bab」, 「dab」]
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * L)，n 为单词数，L 为单词最大长度。
// - 空间复杂度：O(n)，用于存储 DP 数组 f 和前驱数组 g。
// ============================================================================
// clang-format on

class Solution {
    public List<String> getWordsInLongestSubsequence(String[] words, int[] groups) {
        int n = groups.length;
        int[] f = new int[n];
        int[] g = new int[n];
        Arrays.fill(f, 1);
        Arrays.fill(g, -1);
        int mx = 1;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                // 组别不同、可更新更长长度且汉明距离为 1 时转移
                if (groups[i] != groups[j] && f[i] < f[j] + 1 && check(words[i], words[j])) {
                    f[i] = f[j] + 1;
                    g[i] = j;
                    mx = Math.max(mx, f[i]);
                }
            }
        }
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (f[i] == mx) {
                // 从达到最大长度的位置沿前驱数组 g 回溯
                for (int j = i; j >= 0; j = g[j]) {
                    ans.add(words[j]);
                }
                break;
            }
        }
        Collections.reverse(ans);
        return ans;
    }

    // 判断两字符串长度相等且恰有一位字符不同
    private boolean check(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int cnt = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) != t.charAt(i)) {
                ++cnt;
            }
        }
        return cnt == 1;
    }
}