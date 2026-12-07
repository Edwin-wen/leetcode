// clang-format off
// ============================================================================
// 2788. 按分隔符拆分字符串 - 方法一：模拟
//
// 【算法思路】
// 依次遍历字符串数组 words 中的每个字符串 w，按指定字符 separator 将其拆分为若干子串。
// 过滤掉拆分后产生的空字符串，将所有非空子串按原顺序追加到结果数组中。
//
// 【图示推演】
// words = [「$easy$」, 「$problem$」], separator = '$'
// 处理 「$easy$」    -> 拆分得 [「」, 「easy」, 「」]    -> 过滤空串得 [「easy」]
// 处理 「$problem$」 -> 拆分得 [「」, 「problem」, 「」] -> 过滤空串得 [「problem」]
// 最终结果: [「easy」, 「problem」]
//
// 【复杂度分析】
// 时间复杂度 O(nm)，空间复杂度 O(m)，其中 n 为 words 长度，m 为字符串最大长度（不计返回结果空间）。
// ============================================================================
// clang-format on

import java.util.regex.Pattern;

class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> ans = new ArrayList<>();
        for (var w : words) {
            // 使用 Pattern.quote 转义正则元字符后按分隔符拆分
            for (var s : w.split(Pattern.quote(String.valueOf(separator)))) {
                // 过滤空字符串，仅保留非空子串
                if (s.length() > 0) {
                    ans.add(s);
                }
            }
        }
        return ans;
    }
}