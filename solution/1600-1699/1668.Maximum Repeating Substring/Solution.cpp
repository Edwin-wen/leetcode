// clang-format off
// ============================================================================
// 1668. 最大重复子字符串 - 方法一：直接枚举
//
// 【算法思路】
// 由于 sequence 和 word 的长度均不超过 100，最大可能重复次数为 floor(len(sequence) / len(word))。
// 枚举重复次数 k（从大到小或从小到大），将 word 重复 k 次构造模式串，
// 判断其是否为 sequence 的子串；若从大到小枚举，首次命中即可直接返回 k。
//
// 【图示推演】
// 示例：sequence = 「ababc」, word = 「ab」
//   最大可能次数：5 / 2 = 2
//   k = 2: word * 2 = 「abab」，是 「ababc」 的子串 -> 直接返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为 sequence 长度，最多枚举 n / m 次，每次匹配 O(n * m) 或线性匹配。
// 空间复杂度：O(n)，构造重复子串占用的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxRepeating(string sequence, string word) {
        int ans = 0;
        string t = word;
        int x = sequence.size() / word.size();
        // 从小到大枚举重复次数 k，逐步拼接 word 并查找是否为子串
        for (int k = 1; k <= x; ++k) {
            if (sequence.find(t) != string::npos) {
                // 若当前重复串存在于 sequence 中，更新最大重复值 ans
                ans = k;
            }
            t += word;
        }
        return ans;
    }
};