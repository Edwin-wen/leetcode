// clang-format off
// ============================================================================
// 2052. 将句子分隔成行的最低成本 - 方法二：前缀和 + 动态规划
// 【题目描述】
// 给定一个由空格分隔的单词组成的字符串 sentence 和一个整数 k。你的任务是将 sentence 分成多行，每行中的字符数最多为 k。你可以假设 sentence 不以空格开头或结尾，并且 sentence 中的单词由单个空格分隔。
//
// 你可以通过在 sentence 中的单词间插入换行来分隔 sentence 。一个单词不能被分成两行。每个单词只能使用一次，并且单词顺序不能重排。同一行中的相邻单词应该由单个空格分隔，并且每行都不应该以空格开头或结尾。
//
// 一行长度为 n 的字符串的分隔成本是 (k - n)^2 ，总成本就是除开最后一行以外的其它所有行的分隔成本之和。
//
// - 以 sentence = "i love leetcode" 和k = 12为例：
//
// - 将sentence 分成 "i", "love", 和"leetcode" 的成本为 (12 - 1)^2 + (12 - 4)^2 = 185。
//
// - 将sentence 分成 "i love", 和"leetcode" 的成本为 (12 - 6)^2 = 36。
//
// - 将sentence 分成 "i", 和"love leetcode" 是不可能的，因为 "love leetcode" 的长度大于 k。
//
// 返回将sentence分隔成行的最低的可能总成本。
//
// 示例 1:
//
// 输入: sentence = "i love leetcode", k = 12
// 输出: 36
// 解释:
// 将 sentence 分成"i", "love", 和"leetcode" 的成本为 (12 - 1)^2 + (12 - 4)^2 = 185.
// 将 sentence 分成"i love", 和"leetcode" 的成本为 (12 - 6)^2 = 36.
// 将 sentence 分成"i", "love leetcode" 是不可能的，因为 "love leetcode" 的长度为 13.
// 36是最低的可能总成本，因此返回它
//
// 示例 2:
//
// 输入: sentence = "apples and bananas taste great", k = 7
// 输出: 21
// 解释:
// 将 sentence 分成"apples", "and", "bananas", "taste", 和"great" 的成本为 (7 - 6)^2 + (7 - 3)^2 + (7 - 7)^2 + (7 - 5)^2 = 21.
// 21是最低的可能总成本，因此返回它
//
// 示例 3:
//
// 输入: sentence = "a", k = 5
// 输出: 0
// 解释:
// 最后一行的成本不包括在总成本中，而sentence只有一行，所以返回0
//
// 提示:
//
// - 1 <= sentence.length <= 5000
//
// - 1 <= k <= 5000
//
// - sentence 中每个单词长度最大为 k.
//
// - sentence 只包含小写字母和空格.
//
// - sentence 不会以空格开头或结尾.
//
// - sentence 中的单词以单个空格分隔.
//
// 【算法思路】
// 将记忆化搜索改为自底向上的迭代动态规划，避免单词数较多时递归过深。设 f[i] 表示从第 i 个单词开始排版的最小总成本。
// 从 i = n - 1 倒序递推至 0：若从 i 到末尾可放入最后一行则 f[i] = 0；否则枚举下一行起点 j（满足当前行宽度 m <= k），转移 f[i] = min(f[i], f[j] + (k - m)^2)，最终答案为 f[0]。
// 【图示推演】
// 示例：sentence = 「i love leetcode」, k = 12，s = [0, 1, 5, 13]
//   i=2（「leetcode」, 宽 8 <= 12）：f[2] = 0
//   i=1（「love leetcode」, 宽 13 > 12）：仅 j=2 合法，m=4 -> f[1] = f[2] + (12-4)^2 = 64
//   i=0：j=1 得 121+64=185；j=2 得 36+0=36 -> f[0] = 36。
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为单词数。
// 空间复杂度：O(n)，用于存储前缀和与 DP 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCost(string sentence, int k) {
        istringstream iss(sentence);
        vector<int> s = {0};
        string w;
        while (iss >> w) {
            // 构建单词长度前缀和数组 s
            s.push_back(s.back() + (int) w.size());
        }
        int n = s.size() - 1;
        vector<int> f(n);
        for (int i = n - 1; i >= 0; --i) {
            // 从 i 到末尾可作为最后一行，f[i] 保持为 0
            if (s[n] - s[i] + n - i - 1 <= k) {
                continue;
            }
            int ans = INT_MAX;
            for (int j = i + 1; j < n && s[j] - s[i] + j - i - 1 <= k; ++j) {
                int m = s[j] - s[i] + j - i - 1;
                // 倒序 DP 转移：当前行成本 (k - m)^2 加上后续最小成本 f[j]
                ans = min(ans, f[j] + (k - m) * (k - m));
            }
            f[i] = ans;
        }
        return f[0];
    }
};
