// clang-format off
// ============================================================================
// 524. 通过删除字母匹配到字典里最长单词 - 方法一：双指针判断子序列
//
// 【题目描述】
// 给你一个字符串 s 和一个字符串数组 dictionary ，找出并返回 dictionary 中最长的字符串，该字符串可以通过删除 s 中的某些字符得到。
//
// 如果答案不止一个，返回长度最长且字母序最小的字符串。如果答案不存在，则返回空字符串。
//
// 示例 1：
//
// 输入：s = "abpcplea", dictionary = ["ale","apple","monkey","plea"]
// 输出："apple"
//
// 示例 2：
//
// 输入：s = "abpcplea", dictionary = ["a","b","c"]
// 输出："a"
//
// 提示：
//
// - 1 <= s.length <= 1000
//
// - 1 <= dictionary.length <= 1000
//
// - 1 <= dictionary[i].length <= 1000
//
// - s 和 dictionary[i] 仅由小写英文字母组成
//
// 【算法思路】
// 将问题拆解为：遍历 dictionary 中的每个候选词 t，判断 t 是否能够通过删除 s 中的若干字符得到，即判定 t 是否为 s 的子序列。
// 子序列判定使用双指针：指针 i 指向 t，指针 j 指向 s；当 t[i] == s[j] 时同时右移，否则仅右移 j；最终若 i == len(t) 则匹配成功。
// 在所有匹配成功的单词中，按「长度更长优先、长度相等时字典序更小优先」的规则持续更新答案 ans。
//
// 【图示推演】
// 示例：s = 「abpcplea」, dictionary = [「ale」, 「apple」, 「monkey」, 「plea」]
// t=「ale」   : 子序列匹配成功，ans 更新为 「ale」(len=3)
// t=「apple」 : 子序列匹配成功，len=5 > 3，ans 更新为 「apple」
// t=「monkey」: 匹配失败；t=「plea」: len=4 < 5 不更新 -> 返回 「apple」
//
// 【复杂度分析】
// - 时间复杂度：O(d * (m + n))，其中 d 为字典长度，m = |s|，n 为字典中单词平均长度。
// - 空间复杂度：O(1)，除返回值及少量指针变量外无额外空间开销（Rust 版将字符转为 Vec<char> 占用 O(m + n) 辅助空间）。
// ============================================================================
// clang-format on

class Solution {
public:
    string findLongestWord(string s, vector<string>& dictionary) {
        string ans = "";
        // 双指针函数：判断 s 是否为 t 的子序列
        auto check = [&](const string& s, const string& t) {
            int m = s.size(), n = t.size();
            int i = 0;
            for (int j = 0; i < m && j < n; ++j) {
                if (s[i] == t[j]) {
                    ++i;
                }
            }
            return i == m;
        };
        // 逐一检验字典中的每个单词 t
        for (auto& t : dictionary) {
            int a = ans.size(), b = t.size();
            // 仅当 t 是 s 的子序列，且长度更大或等长但字典序更小时更新 ans
            if (check(t, s) && (a < b || (a == b && ans > t))) {
                ans = t;
            }
        }
        return ans;
    }
};