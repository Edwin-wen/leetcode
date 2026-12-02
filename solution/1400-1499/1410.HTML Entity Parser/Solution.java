// clang-format off
// ============================================================================
// 1410. HTML 实体解析器 - 方法一：哈希表 + 模拟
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