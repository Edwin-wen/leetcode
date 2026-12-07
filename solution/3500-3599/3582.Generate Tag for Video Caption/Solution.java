// clang-format off
// ============================================================================
// 3582. 为视频标题生成标签 - 方法一：模拟
//
// 【算法思路】
// 按空白字符将标题 caption 拆分为单词列表，初始化结果以 '#' 开头。
// 首个单词全部转为小写，其余每个单词转为首字母大写、后续字母小写的驼峰形式并依次拼接。
// 若拼接过程中或拼接后长度超过 100，则截断保留前 100 个字符返回。
//
// 【图示推演】
// 以 caption = 「can I Go There」 为例：
// 分词结果：[「can」, 「I」, 「Go」, 「There」]
// 首词全小写：#can
// 后续词首字母大写：#can + I + Go + There -> #canIGoThere
// 长度 <= 100，直接返回 #canIGoThere
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为标题字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public String generateTag(String caption) {
        String[] words = caption.trim().split("\\s+");
        StringBuilder sb = new StringBuilder("#");

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            if (word.isEmpty()) {
                continue;
            }

            // 先将当前单词全部转为小写
            word = word.toLowerCase();
            if (i == 0) {
                sb.append(word);
            } else {
                // 非首个单词将首字母转为大写并拼接剩余小写部分
                sb.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    sb.append(word.substring(1));
                }
            }

            if (sb.length() >= 100) {
                break;
            }
        }

        // 若最终标签超过 100 个字符则截断
        return sb.length() > 100 ? sb.substring(0, 100) : sb.toString();
    }
}
