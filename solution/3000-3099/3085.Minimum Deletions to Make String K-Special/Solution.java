// clang-format off
// ============================================================================
// 3085. 成为 K 特殊字符串需要删除的最少字符数 - 方法一：计数 + 枚举
//
// 【题目描述】
// 给你一个字符串 word 和一个整数 k。
//
// 如果 |freq(word[i]) - freq(word[j])| <= k 对于字符串中所有下标 i 和 j 都成立，则认为 word 是 k 特殊字符串。
//
// 此处，freq(x) 表示字符 x 在 word 中的出现频率，而 |y| 表示 y 的绝对值。
//
// 返回使 word 成为 k 特殊字符串 需要删除的字符的最小数量。
//
// 示例 1：
//
// 输入：word = "aabcaba", k = 0
//
// 输出：3
//
// 解释：可以删除 2 个 "a" 和 1 个 "c" 使 word 成为 0 特殊字符串。word 变为 "baba"，此时 freq('a') == freq('b') == 2。
//
// 示例 2：
//
// 输入：word = "dabdcbdcdcd", k = 2
//
// 输出：2
//
// 解释：可以删除 1 个 "a" 和 1 个 "d" 使 word 成为 2 特殊字符串。word 变为 "bdcbdcdcd"，此时 freq('b') == 2，freq('c') == 3，freq('d') == 4。
//
// 示例 3：
//
// 输入：word = "aaabaaa", k = 2
//
// 输出：1
//
// 解释：可以删除 1 个 "b" 使 word 成为 2特殊字符串。因此，word 变为 "aaaaaa"，此时每个字母的频率都是 6。
//
// 提示：
//
// - 1 <= word.length <= 10^5
//
// - 0 <= k <= 10^5
//
// - word 仅由小写英文字母组成。
//
// 【算法思路】
// 1. 统计 word 中 26 种小写字母的出现频次，收集所有非零频次到数组 nums 中（长度不超过 26）。
// 2. 最终保留下来的字符频次必落在某个区间 [v, v + k] 内；若枚举下界 v（0 <= v <= n），则频次 x < v 的字母必须全部删完（代价 x），频次 x > v + k 的字母删至 v + k（代价 x - v - k）。
// 3. 枚举所有可能的下界 v，计算总删除代价 f(v) 并取最小值。
//
// 【图示推演】
// 以 word = 「aabcaba」, k = 0 为例，频次 nums = [4, 2, 1]（a:4, b:2, c:1）：
// v = 1（区间 [1,1]）：删 (4-1) + (2-1) + 0 = 4
// v = 2（区间 [2,2]）：删 (4-2) + 0 + 1 = 3
// v = 4（区间 [4,4]）：删 0 + 2 + 1 = 3
// 遍历所有 v 后最小删除次数为 3。
//
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|)，其中 n 为字符串长度，|Σ| <= 26 为字符集大小。
// 空间复杂度：O(|Σ|)，用于存储各字母频次。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer> nums = new ArrayList<>();

    public int minimumDeletions(String word, int k) {
        int[] freq = new int[26];
        int n = word.length();
        // 统计 26 个小写字母的出现频次
        for (int i = 0; i < n; ++i) {
            ++freq[word.charAt(i) - 'a'];
        }
        for (int v : freq) {
            if (v > 0) {
                nums.add(v);
            }
        }
        int ans = n;
        // 枚举保留频次区间的下界 i，更新最小删除次数
        for (int i = 0; i <= n; ++i) {
            ans = Math.min(ans, f(i, k));
        }
        return ans;
    }

    private int f(int v, int k) {
        int ans = 0;
        for (int x : nums) {
            // 频次 < v 的全部删除，> v+k 的削减至 v+k
            if (x < v) {
                ans += x;
            } else if (x > v + k) {
                ans += x - v - k;
            }
        }
        return ans;
    }
}