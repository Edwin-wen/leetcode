// clang-format off
// ============================================================================
// 2788. 按分隔符拆分字符串 - 方法一：模拟
//
// 【题目描述】
// 给你一个字符串数组 words 和一个字符 separator ，请你按 separator 拆分 words 中的每个字符串。
//
// 返回一个由拆分后的新字符串组成的字符串数组，不包括空字符串 。
//
// 注意
//
// - separator 用于决定拆分发生的位置，但它不包含在结果字符串中。
//
// - 拆分可能形成两个以上的字符串。
//
// - 结果字符串必须保持初始相同的先后顺序。
//
// 示例 1：
//
// 输入：words = ["one.two.three","four.five","six"], separator = "."
// 输出：["one","two","three","four","five","six"]
// 解释：在本示例中，我们进行下述拆分：
//
// "one.two.three" 拆分为 "one", "two", "three"
// "four.five" 拆分为 "four", "five"
// "six" 拆分为 "six"
//
// 因此，结果数组为 ["one","two","three","four","five","six"] 。
//
// 示例 2：
//
// 输入：words = ["$easy$","$problem$"], separator = "$"
// 输出：["easy","problem"]
// 解释：在本示例中，我们进行下述拆分：
//
// "$easy$" 拆分为 "easy"（不包括空字符串）
// "$problem$" 拆分为 "problem"（不包括空字符串）
//
// 因此，结果数组为 ["easy","problem"] 。
//
// 示例 3：
//
// 输入：words = ["|||"], separator = "|"
// 输出：[]
// 解释：在本示例中，"|||" 的拆分结果将只包含一些空字符串，所以我们返回一个空数组 [] 。
//
// 提示：
//
// - 1 <= words.length <= 100
//
// - 1 <= words[i].length <= 20
//
// - words[i] 中的字符要么是小写英文字母，要么就是字符串 ".,|$#@" 中的字符（不包括引号）
//
// - separator 是字符串 ".,|$#@" 中的某个字符（不包括引号）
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

class Solution {
public:
    vector<string> splitWordsBySeparator(vector<string>& words, char separator) {
        vector<string> ans;
        for (const auto& w : words) {
            // 使用字符串流配合 getline 按分隔符拆分当前字符串
            istringstream ss(w);
            string s;
            // 逐段读取以 separator 分隔的子串
            while (getline(ss, s, separator)) {
                // 过滤空字符串，仅将非空子串加入结果
                if (!s.empty()) {
                    ans.push_back(s);
                }
            }
        }
        return ans;
    }
};