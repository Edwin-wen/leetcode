// clang-format off
// ============================================================================
// 68. 文本左右对齐 - 方法一：模拟
//
// 【题目描述】
// 给定一个单词数组 words 和一个长度 maxWidth ，重新排版单词，使其成为每行恰好有 maxWidth 个字符，且左右两端对齐的文本。
//
// 你应该使用 “贪心算法” 来放置给定的单词；也就是说，尽可能多地往每行中放置单词。必要时可用空格 ' ' 填充，使得每行恰好有 maxWidth 个字符。
//
// 要求尽可能均匀分配单词间的空格数量。如果某一行单词间的空格不能均匀分配，则左侧放置的空格数要多于右侧的空格数。
//
// 文本的最后一行应为左对齐，且单词之间不插入额外的空格。
//
// 注意:
//
// - 单词是指由非空格字符组成的字符序列。
//
// - 每个单词的长度大于 0，小于等于 maxWidth。
//
// - 输入单词数组 words 至少包含一个单词。
//
// 示例 1:
//
// 输入: words = ["This", "is", "an", "example", "of", "text", "justification."], maxWidth = 16
// 输出:
// [
// "This is an",
// "example of text",
// "justification. "
// ]
//
// 示例 2:
//
// 输入:words = ["What","must","be","acknowledgment","shall","be"], maxWidth = 16
// 输出:
// [
// "What must be",
// "acknowledgment ",
// "shall be "
// ]
// 解释: 注意最后一行的格式应为 "shall be " 而不是 "shall be",
// 因为最后一行应为左对齐，而不是左右两端对齐。
// 第二行同样为左对齐，这是因为这行只包含一个单词。
//
// 示例 3:
//
// 输入:words = ["Science","is","what","we","understand","well","enough","to","explain","to","a","computer.","Art","is","everything","else","we","do"]，maxWidth = 20
// 输出:
// [
// "Science is what we",
// "understand well",
// "enough to explain to",
// "a computer. Art is",
// "everything else we",
// "do "
// ]
//
// 提示:
//
// - 1 <= words.length <= 300
//
// - 1 <= words[i].length <= 20
//
// - words[i] 由小写英文字母和符号组成
//
// - 1 <= maxWidth <= 100
//
// - words[i].length <= maxWidth
//
// 【算法思路】
// 按贪心策略从左向右逐行收集单词：先放入当前行首词，再只要「当前总长 + 1个空格 + 下一单词长度 <= maxWidth」就继续加入。
// 成行后分两类排版：若已是最后一行或本行仅有一个单词，则左对齐，单词间仅放 1 个空格并在末尾补足空格；
// 否则计算本行需填充的总空格数 spaceWidth，将其均分给 t.size() - 1 个间隙，余数 m 个额外空格按从左到右顺序各多分配 1 个。
//
// 【图示推演】
// 以 words = [「This」, 「is」, 「an」, 「example」, 「of」, 「text」, 「justification.」], maxWidth = 16 为例：
// 第 1 行：装入 [「This」,「is」,「an」]（词长共 8，空格共 8，2 个间隙）-> 每隙 4 空格 -> 「This    is    an」
// 第 2 行：装入 [「example」,「of」,「text」]（词长共 13，空格共 3，2 个间隙）-> 商 1 余 1 -> 「example  of text」
// 第 3 行：末行只含 [「justification.」] -> 左对齐右侧补 2 空格 -> 「justification.  」
//
// 【复杂度分析】
// 时间复杂度：O(L)，L 为所有单词总长度，每个单词仅入行并拼接一次；空间复杂度：O(L)（或计入输出行所需空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> ans = new ArrayList<>();
        for (int i = 0, n = words.length; i < n;) {
            List<String> t = new ArrayList<>();
            t.add(words[i]);
            int cnt = words[i].length();
            ++i;
            // 贪心探测下一单词，加上 1 个必留空格后不超行宽则纳入本行
            while (i < n && cnt + 1 + words[i].length() <= maxWidth) {
                cnt += 1 + words[i].length();
                t.add(words[i++]);
            }
            // 末行或仅含单个单词的行要求左对齐，末尾填充空格
            if (i == n || t.size() == 1) {
                String left = String.join(" ", t);
                String right = " ".repeat(maxWidth - left.length());
                ans.add(left + right);
                continue;
            }
            // 计算本行需插入的空格总数并拆分为商 w 和余数 m
            int spaceWidth = maxWidth - (cnt - t.size() + 1);
            int w = spaceWidth / (t.size() - 1);
            int m = spaceWidth % (t.size() - 1);
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < t.size() - 1; ++j) {
                // 前 m 个单词间隙多加 1 个空格，其余加 w 个空格
                row.append(t.get(j));
                row.append(" ".repeat(w + (j < m ? 1 : 0)));
            }
            row.append(t.get(t.size() - 1));
            ans.add(row.toString());
        }
        return ans;
    }
}