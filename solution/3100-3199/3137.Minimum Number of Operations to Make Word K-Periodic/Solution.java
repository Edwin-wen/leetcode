// clang-format off
// ============================================================================
// 3137. K 周期字符串需要的最少操作次数 - 方法一：计数
//
// 【题目描述】
// 给你一个长度为 n 的字符串 word 和一个整数 k ，其中 k 是 n 的因数。
//
// 在一次操作中，你可以选择任意两个下标 i 和 j，其中 0 <= i, j < n ，且这两个下标都可以被 k 整除，然后用从 j 开始的长度为 k 的子串替换从 i 开始的长度为 k 的子串。也就是说，将子串 word[i..i + k - 1] 替换为子串 word[j..j + k - 1] 。
//
// 返回使 word 成为 K 周期字符串 所需的 最少 操作次数。
//
// 如果存在某个长度为 k 的字符串 s，使得 word 可以表示为任意次数连接 s ，则称字符串 word 是 K 周期字符串 。例如，如果 word == "ababab"，那么 word 就是 s = "ab" 时的 2 周期字符串 。
//
// 示例 1：
//
// 输入：word = "leetcodeleet", k = 4
//
// 输出：1
//
// 解释：可以选择 i = 4 和 j = 0 获得一个 4 周期字符串。这次操作后，word 变为 "leetleetleet" 。
//
// 示例 2：
//
// 输入：word = "leetcoleet", k = 2
//
// 输出：3
//
// 解释：可以执行以下操作获得一个 2 周期字符串。
//
// | i |
// | j |
// | word |
//
// | 0 |
// | 2 |
// | etetcoleet |
//
// | 4 |
// | 0 |
// | etetetleet |
//
// | 6 |
// | 0 |
// | etetetetet |
//
// 提示：
//
// - 1 <= n == word.length <= 10^5
//
// - 1 <= k <= word.length
//
// - k 能整除 word.length 。
//
// - word 仅由小写英文字母组成。
//
// 【算法思路】
// 每次操作可用任意一个起始下标为 k 的倍数的长度为 k 的子串，去替换另一个同类型的长度为 k 的子串。
// 将 word 按步长 k 划分为 n / k 个子串块，为使所有块相同且替换次数最少，只需保留出现频次最高的子串块，将其余块全部替换为它，最少操作次数为 n / k - mx。
//
// 【图示推演】
// 示例：word = 「leetcodeleet」, k = 4 (n = 12, 共 3 块)
//   按步长 4 切分：[「leet」, 「code」, 「leet」]
//   哈希表计数：cnt[「leet」] = 2, cnt[「code」] = 1
//   最大频次 mx = 2
//   最少操作次数 = 12 / 4 - 2 = 1（将 「code」 替换为 「leet」）
//
// 【复杂度分析】
// 时间复杂度：O(n)，按步长 k 切分并哈希计数，每个字符处理一次。
// 空间复杂度：O(n)，哈希表存储所有不同的长度为 k 的子串。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        Map<String, Integer> cnt = new HashMap<>();
        int n = word.length();
        int mx = 0;
        for (int i = 0; i < n; i += k) {
            // 统计每个长度为 k 的子串块频次并维护最大值 mx
            mx = Math.max(mx, cnt.merge(word.substring(i, i + k), 1, Integer::sum));
        }
        // 其余所有块均替换为最高频块，操作数为 n/k - mx
        return n / k - mx;
    }
}