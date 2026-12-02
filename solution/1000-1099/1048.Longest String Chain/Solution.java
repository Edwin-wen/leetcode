// clang-format off
// ============================================================================
// 1048. 最长字符串链 - 方法一：动态规划
//
// 【算法思路】
// 将 words 按字符串长度升序排序，使所有可能的前身单词都排在当前单词之前。定义 f[i] 表示以 words[i] 结尾的最长词链长度，初始均为 1。
// 枚举每个 i 及其之前的所有 j < i，用双指针 check(words[j], words[i]) 判断前者是否为后者删去一个字符所得的前身，若是则更新 f[i] = max(f[i], f[j] + 1)。
//
// 【图示推演】
// 示例：words 按长度排序 -> [「a」, 「b」, 「ba」, 「bca」, 「bda」, 「bdca」]
// f[0]=1(「a」), f[1]=1(「b」)
// 「ba」 前身 「a」/「b」 -> f[2]=2
// 「bda」 前身 「ba」 -> f[4]=3 | 「bdca」 前身 「bda」 -> f[5]=4
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * L)，其中 n 为单词数，L 为单词最大长度（<= 16）。
// - 空间复杂度：O(n)，用于存储一维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int longestStrChain(String[] words) {
        // 按单词长度升序排序，保证前身先被计算
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        int n = words.length;
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            f[i] = 1;
            for (int j = 0; j < i; ++j) {
                // 若 words[j] 是 words[i] 的前身，则尝试延长词链
                if (check(words[j], words[i])) {
                    f[i] = Math.max(f[i], f[j] + 1);
                }
            }
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }

    private boolean check(String a, String b) {
        if (a.length() + 1 != b.length()) {
            return false;
        }
        int i = 0;
        // 双指针判断较短串 a 是否为较长串 b 的子序列
        for (int j = 0; j < b.length(); ++j) {
            if (i < a.length() && a.charAt(i) == b.charAt(j)) {
                ++i;
            }
        }
        return i == a.length();
    }
}
