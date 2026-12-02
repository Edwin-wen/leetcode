// ============================================================================
// 17. 电话号码的字母组合 - 方法一：遍历
//
// 【算法思路】
// 电话按键组合本质上是每一位数字对应字母集合的笛卡尔积；当输入为空串时直接返回空列表。
// 建立数字 '2'-'9' 到对应字母串的映射表，将答案列表初始化为包含一个空串 [「」]。
// 依次读取 digits 中的每一位数字，将当前答案列表中的每个前缀与该数字对应的所有字母两两拼接，生成新一轮前缀列表并替换原列表，遍历完毕即得全部组合。
//
// 【图示推演】
// 示例：digits = 「23」 ('2'->「abc」, '3'->「def」)
// 初始: ans = [「」]
// 读 '2': ans = [「a」, 「b」, 「c」]
// 读 '3': ans = [「ad」, 「ae」, 「af」, 「bd」, 「be」, 「bf」, 「cd」, 「ce」, 「cf」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 4^n)，共最多 4^n 种组合，每种组合构造耗时 O(n)，n 为输入数字长度。
// - 空间复杂度：O(n * 4^n)，每一轮迭代需要存储中间所有前缀字符串（若不计最终返回列表，辅助空间亦为同阶）。
// ============================================================================

public class Solution {
    public IList<string> LetterCombinations(string digits) {
        var ans = new List<string>();
        // 空输入特判直接返回空列表
        if (digits.Length == 0) {
            return ans;
        }
        ans.Add("");
        string[] d = {"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        foreach (char i in digits) {
            string s = d[i - '2'];
            var t = new List<string>();
            // 枚举已有前缀与当前按键字母，构造下一层组合列表
            foreach (string a in ans) {
                foreach (char b in s) {
                    t.Add(a + b);
                }
            }
            // 用新生成的组合列表替换旧列表
            ans = t;
        }
        return ans;
    }
}
