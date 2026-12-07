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