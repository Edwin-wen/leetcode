// clang-format off
// ============================================================================
// 1410. HTML 实体解析器 - 方法一：哈希表 + 模拟
// 【题目描述】
// 「HTML 实体解析器」 是一种特殊的解析器，它将 HTML 代码作为输入，并用字符本身替换掉所有这些特殊的字符实体。
//
// HTML 里这些特殊字符和它们对应的字符实体包括：
//
// - 双引号：字符实体为 &quot; ，对应的字符是 " 。
//
// - 单引号：字符实体为 &apos; ，对应的字符是 ' 。
//
// - 与符号：字符实体为 &amp; ，对应对的字符是 & 。
//
// - 大于号：字符实体为 &gt; ，对应的字符是 > 。
//
// - 小于号：字符实体为 &lt; ，对应的字符是 < 。
//
// - 斜线号：字符实体为 &frasl; ，对应的字符是 / 。
//
// 给你输入字符串 text ，请你实现一个 HTML 实体解析器，返回解析器解析后的结果。
//
// 示例 1：
//
// 输入：text = "&amp; is an HTML entity but &ambassador; is not."
// 输出："& is an HTML entity but &ambassador; is not."
// 解释：解析器把字符实体 &amp; 用 & 替换
//
// 示例 2：
//
// 输入：text = "and I quote: &quot;...&quot;"
// 输出："and I quote: \"...\""
//
// 示例 3：
//
// 输入：text = "Stay home! Practice on Leetcode :)"
// 输出："Stay home! Practice on Leetcode :)"
//
// 示例 4：
//
// 输入：text = "x &gt; y &amp;&amp; x &lt; y is always false"
// 输出："x > y && x < y is always false"
//
// 示例 5：
//
// 输入：text = "leetcode.com&frasl;problemset&frasl;all"
// 输出："leetcode.com/problemset/all"
//
// 提示：
//
// - 1 <= text.length <= 10^5
//
// - 字符串可能包含 256 个ASCII 字符中的任意字符。
//
// 【算法思路】
// 题目中合法的 HTML 字符实体仅有 6 种，且最大长度为 7（&frasl;），因此用哈希表存储实体到目标字符的映射。
// 使用指针 i 从左向右扫描 text，在每个位置尝试截取长度 1 到 7 的子串查表：若命中则追加替换字符并将指针跳过该实体长度，否则原样追加 text[i] 并推进 1 位。
// 【图示推演】
// 以 text = 「&amp;gt;」 为例：
// i=0：尝试长度 1..5，命中 「&amp;」 -> 输出 「&」，i 跳至 5
// i=5..7：依次匹配 「g」、「t」、「;」 均未命中实体 -> 原样输出
// 最终得到 「&gt;」（不会被二次解析）
// 【复杂度分析】
// 时间复杂度：O(n * L)，L = 7 为最大实体长度；空间复杂度：O(1)（不含返回值）。
// ============================================================================
// clang-format on

class Solution {
    public String entityParser(String text) {
        Map<String, String> d = new HashMap<>();
        d.put("&quot;", "\"");
        d.put("&apos;", "'");
        d.put("&amp;", "&");
        d.put("&gt;", ">");
        d.put("&lt;", "<");
        d.put("&frasl;", "/");
        StringBuilder ans = new StringBuilder();
        int i = 0;
        int n = text.length();
        while (i < n) {
            boolean found = false;
            // 实体最长为 7，枚举长度 1~7 尝试匹配
            for (int l = 1; l < 8; ++l) {
                int j = i + l;
                if (j <= n) {
                    String t = text.substring(i, j);
                    if (d.containsKey(t)) {
                        // 命中实体映射则追加替换字符并跳过整个实体
                        ans.append(d.get(t));
                        i = j;
                        found = true;
                        break;
                    }
                }
            }
            // 未命中任何实体时原样追加当前字符
            if (!found) {
                ans.append(text.charAt(i++));
            }
        }
        return ans.toString();
    }
}