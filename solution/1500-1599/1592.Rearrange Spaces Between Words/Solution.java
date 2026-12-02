// clang-format off
// ============================================================================
// 1592. 重新排列单词间的空格 - 方法一：字符串模拟
//
// 【算法思路】
// 1. 统计原字符串 text 中的空格总数 spaces，并按空白切分出所有单词列表 words。
// 2. 若仅包含 1 个单词，则将全部 spaces 个空格追加在该单词末尾。
// 3. 否则共有 m = words.length - 1 个间隔：每个间隔分配 cnt = spaces / m 个空格，剩余 mod = spaces % m 个空格追加到字符串末尾。
//
// 【图示推演】
// text = 「  practice   makes   perfect」
// spaces = 7, words = [「practice」, 「makes」, 「perfect」] (间隔数 m = 2)
// 每间隔空格 cnt = 7 / 2 = 3，末尾余数 mod = 7 % 2 = 1
// 拼接结果: 「practice   makes   perfect 」
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为字符串 text 的长度。
// - 空间复杂度：O(n)，用于存储切分后的单词与拼接结果。
// ============================================================================
// clang-format on

class Solution {
    public String reorderSpaces(String text) {
        int spaces = 0;
        for (char c : text.toCharArray()) {
            if (c == ' ') {
                ++spaces;
            }
        }
        // 去除首尾空格并按连续空白切分出所有单词
        String[] words = text.trim().split("\\s+");
        if (words.length == 1) {
            // 仅有一个单词时，所有空格全部放在末尾
            return words[0] + " ".repeat(spaces);
        }
        // 计算相邻单词间均分的空格数 cnt 与末尾余数 mod
        int cnt = spaces / (words.length - 1);
        int mod = spaces % (words.length - 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; ++i) {
            sb.append(words[i]);
            if (i < words.length - 1) {
                sb.append(" ".repeat(cnt));
            }
        }
        sb.append(" ".repeat(mod));
        return sb.toString();
    }
}
