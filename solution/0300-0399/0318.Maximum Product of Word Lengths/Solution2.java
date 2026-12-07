// clang-format off
// ============================================================================
// 318. 最大单词长度乘积 - 方法二：位掩码哈希表去重优化
//
// 【题目描述】
// 给你一个字符串数组 words ，找出并返回 length(words[i]) * length(words[j]) 的最大值，并且这两个单词不含有公共字母。如果不存在这样的两个单词，返回 0 。
//
// 示例 1：
//
// 输入：words = ["abcw","baz","foo","bar","xtfn","abcdef"]
// 输出：16
// 解释：这两个单词为 "abcw", "xtfn"。
//
// 示例 2：
//
// 输入：words = ["a","ab","abc","d","cd","bcd","abcd"]
// 输出：4
// 解释：这两个单词为 "ab", "cd"。
//
// 示例 3：
//
// 输入：words = ["a","aa","aaa","aaaa"]
// 输出：0
// 解释：不存在这样的两个单词。
//
// 提示：
//
// - 2 <= words.length <= 1000
//
// - 1 <= words[i].length <= 1000
//
// - words[i] 仅包含小写字母
//
// 【算法思路】
// 如果多个单词由完全相同的字母集合组成（例如 「ab」 与 「aabb」），它们的位掩码完全相同；若要与其他单词匹配求最大长度乘积，只需保留该位掩码对应的「最大单词长度」即可。
// 维护哈希表 mask（键为 26 位字符掩码，值为该掩码下的最长单词长度）。遍历每个单词算出其掩码 x 和长度 a 后，先与哈希表中已有掩码 y 检查 (x & y) == 0 并更新最大乘积，再用 a 更新 mask[x] = max(mask[x], a)。
//
// 【图示推演】
// 示例：words = [「a」, 「aa」, 「aaa」, 「d」]
// 「a」,「aa」,「aaa」 掩码均为 0b1，哈希表只保留 mask[0b1] = 3
// 遍历到「d」(掩码 0b1000, 长 1): 与表中 0b1 按位与为 0 -> 直接算出最优乘积 3 * 1 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(L + n * min(n, 2^26))，按掩码去重后实际内层比较次数大幅减少。
// - 空间复杂度：O(min(n, 2^26))，哈希表至多存放不同掩码的个数。
// ============================================================================
// clang-format on

class Solution {
    public int maxProduct(String[] words) {
        Map<Integer, Integer> mask = new HashMap<>();
        int ans = 0;
        for (var s : words) {
            int a = s.length();
            int x = 0;
            for (char c : s.toCharArray()) {
                // 生成单词的字母存在位掩码 x
                x |= 1 << (c - 'a');
            }
            for (var e : mask.entrySet()) {
                int y = e.getKey(), b = e.getValue();
                // 仅对掩码按位与为 0 的已有记录计算乘积并更新最大值
                if ((x & y) == 0) {
                    ans = Math.max(ans, a * b);
                }
            }
            // 相同掩码仅保存最大长度以减少后续比较次数
            mask.merge(x, a, Math::max);
        }
        return ans;
    }
}