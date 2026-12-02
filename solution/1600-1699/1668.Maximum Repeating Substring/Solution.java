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
    public int maxRepeating(String sequence, String word) {
        // 从最大可能重复次数向下枚举 k
        for (int k = sequence.length() / word.length(); k > 0; --k) {
            // 首次在 sequence 中找到 word.repeat(k) 即可直接返回
            if (sequence.contains(word.repeat(k))) {
                return k;
            }
        }
        return 0;
    }
}