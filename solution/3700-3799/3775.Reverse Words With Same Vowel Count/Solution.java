// clang-format off
// ============================================================================
// 3775. 反转元音数相同的单词 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 s，它由小写的英文单词组成，每个单词之间用一个空格隔开。
//
// 请确定 第一个单词 中的元音字母数。然后，对于每个 后续单词 ，如果它们的元音字母数与第一个单词相同，则将它们 反转 。其余单词保持不变。
//
// 返回处理后的结果字符串。
//
// 元音字母包括 'a', 'e', 'i', 'o' 和 'u'。
//
// 示例 1：
//
// 输入： s = "cat and mice"
//
// 输出： "cat dna mice"
//
// 解释：
//
// - 第一个单词 "cat" 包含 1 个元音字母。
//
// - "and" 包含 1 个元音字母，因此将其反转为 "dna"。
//
// - "mice" 包含 2 个元音字母，因此保持不变。
//
// - 最终结果字符串为 "cat dna mice"。
//
// 示例 2：
//
// 输入： s = "book is nice"
//
// 输出： "book is ecin"
//
// 解释：
//
// - 第一个单词 "book" 包含 2 个元音字母。
//
// - "is" 包含 1 个元音字母，因此保持不变。
//
// - "nice" 包含 2 个元音字母，因此将其反转为 "ecin"。
//
// - 最终结果字符串为 "book is ecin"。
//
// 示例 3：
//
// 输入： s = "banana healthy"
//
// 输出： "banana healthy"
//
// 解释：
//
// - 第一个单词 "banana" 包含 3 个元音字母。
//
// - "healthy" 包含 2 个元音字母，因此保持不变。
//
// - 最终结果字符串为 "banana healthy"。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 仅由小写的英文字母和空格组成。
//
// - s 中的单词由 单个空格 隔开。
//
// - s 不包含前导或尾随空格。
//
// 【算法思路】
// 按空格将字符串 s 拆分为单词序列，先统计第一个单词中元音字母（a, e, i, o, u）的个数作为基准 cnt。
// 随后依次遍历其余每个单词，若其元音字母数与 cnt 相等，则将该单词反转，否则保持原样。
// 最后用单个空格将处理后的所有单词重新拼接返回。
// 【图示推演】
// 以 s = 「cat and mice」 为例：
// 首词 「cat」 -> 元音数 cnt = 1（保持不变）
// 单词 「and」 -> 元音数 = 1 == cnt -> 反转为 「dna」
// 单词 「mice」 -> 元音数 = 2 != cnt -> 保持 「mice」
// 拼接结果: 「cat dna mice」
// 【复杂度分析】
// 时间复杂度：O(n)，每个字符在统计元音、反转和拼接中均只处理常数次，其中 n 为字符串长度。
// 空间复杂度：O(n)，用于存储拆分后的单词及结果字符串。
// ============================================================================
// clang-format on

class Solution {
    public String reverseWords(String s) {
        String[] words = s.split("\\s+");

        // 计算第一个单词的元音个数作为基准
        int cnt = calc(words[0]);
        List<String> ans = new ArrayList<>();
        ans.add(words[0]);

        for (int i = 1; i < words.length; i++) {
            String w = words[i];
            // 若后续单词元音数相同，则反转后加入结果列表
            if (calc(w) == cnt) {
                ans.add(new StringBuilder(w).reverse().toString());
            } else {
                ans.add(w);
            }
        }
        return String.join(" ", ans);
    }

    // 辅助函数：统计单词中元音字母的个数
    private int calc(String w) {
        int res = 0;
        for (char c : w.toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                res++;
            }
        }
        return res;
    }
}
