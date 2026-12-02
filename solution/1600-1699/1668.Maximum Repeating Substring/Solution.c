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
//
// 【语言实现说明】
// 本 C 实现采用枚举起点 + 递归向后连续匹配 word 的方式统计最大重复次数。
// ============================================================================
// clang-format on

#define max(a, b) (((a) > (b)) ? (a) : (b))

int findWord(int i, char* sequence, char* word) {
    int n = strlen(word);
    for (int j = 0; j < n; j++) {
        // 逐字符比对从位置 i 开始的长度为 m 的子串是否等于 word
        if (sequence[j + i] != word[j]) {
            return 0;
        }
    }
    // 当前段匹配成功，递归向后跳跃 n 位继续累加连续重复次数
    return 1 + findWord(i + n, sequence, word);
}

int maxRepeating(char* sequence, char* word) {
    int n = strlen(sequence);
    int m = strlen(word);
    int ans = 0;
    for (int i = 0; i <= n - m; i++) {
        // 枚举每个起始下标 i，取最大连续重复值
        ans = max(ans, findWord(i, sequence, word));
    }
    return ans;
}