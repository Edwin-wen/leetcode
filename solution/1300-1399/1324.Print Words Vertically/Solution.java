// clang-format off
// ============================================================================
// 1324. 竖直打印单词 - 方法一：模拟
// 【题目描述】
// 给你一个字符串 s。请你按照单词在 s 中的出现顺序将它们全部竖直返回。
//
// 单词应该以字符串列表的形式返回，必要时用空格补位，但输出尾部的空格需要删除（不允许尾随空格）。
//
// 每个单词只能放在一列上，每一列中也只能有一个单词。
//
// 示例 1：
//
// 输入：s = "HOW ARE YOU"
// 输出：["HAY","ORO","WEU"]
// 解释：每个单词都应该竖直打印。
// "HAY"
// "ORO"
// "WEU"
//
// 示例 2：
//
// 输入：s = "TO BE OR NOT TO BE"
// 输出：["TBONTB","OEROOE"," T"]
// 解释：题目允许使用空格补位，但不允许输出末尾出现空格。
// "TBONTB"
// "OEROOE"
// " T"
//
// 示例 3：
//
// 输入：s = "CONTEST IS COMING"
// 输出：["CIC","OSO","N M","T I","E N","S G","T"]
//
// 提示：
//
// - 1 <= s.length <= 200
//
// - s 仅含大写英文字母。
//
// - 题目数据保证两个单词之间只有一个空格。
//
// 【算法思路】
// 先按空格将字符串 s 拆分为单词数组 words，并求出最长单词的长度 n（即竖直打印后的行数）。
// 对每一行 j（0 <= j < n），依次取出每个单词的第 j 个字符（长度不足时补空格），再去除该行末尾多余的空格后加入结果列表。
// 【图示推演】
// 示例：s = 「TO BE OR NOT TO BE」 -> words = [TO, BE, OR, NOT, TO, BE], n = 3
// j = 0: 「TBONTB」
// j = 1: 「OEROOE」
// j = 2: 「   T  」 -> 去除尾随空格 -> 「   T」
// 【复杂度分析】
// 时间复杂度：O(w * n)，其中 w 为单词数，n 为最长单词长度。
// 空间复杂度：O(w * n)，用于存储拆分后的单词与构造结果。
// ============================================================================
// clang-format on

class Solution {
    public List<String> printVertically(String s) {
        String[] words = s.split(" ");
        int n = 0;
        for (var w : words) {
            // 求最长单词长度 n
            n = Math.max(n, w.length());
        }
        List<String> ans = new ArrayList<>();
        for (int j = 0; j < n; ++j) {
            StringBuilder t = new StringBuilder();
            for (var w : words) {
                // 依次取每个单词的第 j 位，不足补空格
                t.append(j < w.length() ? w.charAt(j) : ' ');
            }
            // 删除行末所有尾随空格
            while (t.length() > 0 && t.charAt(t.length() - 1) == ' ') {
                t.deleteCharAt(t.length() - 1);
            }
            ans.add(t.toString());
        }
        return ans;
    }
}