// clang-format off
// ============================================================================
// 3582. 为视频标题生成标签 - 方法一：模拟
//
// 【题目描述】
// 给你一个字符串 caption，表示一个视频的标题。
//
// 需要按照以下步骤 按顺序 生成一个视频的 有效标签 ：
//
// -
//
// 将 所有单词 组合为单个 驼峰命名字符串 ，并在前面加上 '#'。驼峰命名字符串 指的是除第一个单词外，其余单词的首字母大写，且每个单词的首字母之后的字符必须是小写。
//
// -
//
// 移除 所有不是英文字母的字符，但 保留 第一个字符 '#'。
//
// -
//
// 将结果 截断 为最多 100 个字符。
//
// 对 caption 执行上述操作后，返回生成的 标签 。
//
// 示例 1：
//
// 输入： caption = "Leetcode daily streak achieved"
//
// 输出： "#leetcodeDailyStreakAchieved"
//
// 解释：
//
// 除了 "leetcode" 以外的所有单词的首字母需要大写。
//
// 示例 2：
//
// 输入： caption = "can I Go There"
//
// 输出： "#canIGoThere"
//
// 解释：
//
// 除了 "can" 以外的所有单词的首字母需要大写。
//
// 示例 3：
//
// 输入： caption = "hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
//
// 输出： "#hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh"
//
// 解释：
//
// 由于第一个单词长度为 101，因此需要从单词末尾截去最后两个字符。
//
// 提示：
//
// - 1 <= caption.length <= 150
//
// - caption 仅由英文字母和 ' ' 组成。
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
