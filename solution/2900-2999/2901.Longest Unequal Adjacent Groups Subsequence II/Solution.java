// clang-format off
// ============================================================================
// 2901. 最长相邻不相等子序列 II - 方法一：动态规划
//
// 【题目描述】
// 给定一个字符串数组 words ，和一个数组 groups ，两个数组长度都是 n 。
//
// 两个长度相等字符串的 汉明距离 定义为对应位置字符 不同 的数目。
//
// 你需要从下标 [0, 1, ..., n - 1] 中选出一个 最长子序列 ，将这个子序列记作长度为 k 的 [i_0, i_1, ..., i_k - 1] ，它需要满足以下条件：
//
// - 相邻 下标对应的 groups 值 不同。即，对于所有满足 0 < j + 1 < k 的 j 都有 groups[i_j] != groups[i_j + 1] 。
//
// - 对于所有 0 < j + 1 < k 的下标 j ，都满足 words[i_j] 和 words[i_j + 1] 的长度 相等 ，且两个字符串之间的 汉明距离 为 1 。
//
// 请你返回一个字符串数组，它是下标子序列 依次 对应 words 数组中的字符串连接形成的字符串数组。如果有多个答案，返回任意一个。
//
// 子序列 指的是从原数组中删掉一些（也可能一个也不删掉）元素，剩余元素不改变相对位置得到的新的数组。
//
// 注意：words 中的字符串长度可能 不相等 。
//
// 示例 1：
//
// 输入：words = ["bab","dab","cab"], groups = [1,2,2]
// 输出：["bab","cab"]
// 解释：一个可行的子序列是 [0,2] 。
// - groups[0] != groups[2]
// - words[0].length == words[2].length 且它们之间的汉明距离为 1 。
// 所以一个可行的答案是 [words[0],words[2]] = ["bab","cab"] 。
// 另一个可行的子序列是 [0,1] 。
// - groups[0] != groups[1]
// - words[0].length = words[1].length 且它们之间的汉明距离为 1 。
// 所以另一个可行的答案是 [words[0],words[1]] = ["bab","dab"] 。
// 符合题意的最长子序列的长度为 2 。
//
// 示例 2：
//
// 输入：words = ["a","b","c","d"], groups = [1,2,3,4]
// 输出：["a","b","c","d"]
// 解释：我们选择子序列 [0,1,2,3] 。
// 它同时满足两个条件。
// 所以答案为 [words[0],words[1],words[2],words[3]] = ["a","b","c","d"] 。
// 它是所有下标子序列里最长且满足所有条件的。
// 所以它是唯一的答案。
//
// 提示：
//
// - 1 <= n == words.length == groups.length <= 1000
//
// - 1 <= words[i].length <= 10
//
// - 1 <= groups[i] <= n
//
// - words 中的字符串 互不相同 。
//
// - words[i] 只包含小写英文字母。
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