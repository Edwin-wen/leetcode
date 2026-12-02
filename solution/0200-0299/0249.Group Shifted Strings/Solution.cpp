// clang-format off
// ============================================================================
// 249. 移位字符串分组 - 方法一：规范化基准串 + 哈希表
//
// 【算法思路】
// 属于同一无限移位序列的字符串长度相等，且相邻字符在字母表上的循环差值序列完全相同。
// 将每个字符串 s 整体左移 diff = s[0] - 'a' 步，使其首字符对齐到 'a'（若字符小于 'a' 则加 26 循环回绕），即可得到该移位等价类的唯一规范表示 t。
// 以规范串 t 为键存入哈希表，将原始字符串 s 追加到对应分组列表，最终返回哈希表全部值列表。
//
// 【图示推演】
// 以 strings = [「abc」, 「bcd」, 「az」, 「ba」] 为例：
//   「abc」: diff='a'-'a'=0 -> 规范键 「abc」
//   「bcd」: diff='b'-'a'=1 -> 整体左移1 -> 规范键 「abc」
//   「az」 : diff='a'-'a'=0 -> 规范键 「az」
//   「ba」 : diff='b'-'a'=1 -> 'b'-1='a', 'a'-1+26='z' -> 规范键 「az」
// 最终分组：[「abc」, 「bcd」] 与 [「az」, 「ba」]
//
// 【复杂度分析】
// 时间复杂度：O(L)，其中 L 为所有字符串的长度之和，每个字符仅处理一次。
// 空间复杂度：O(L)，哈希表存储所有字符串及其规范键。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<string>> groupStrings(vector<string>& strings) {
        unordered_map<string, vector<string>> g;
        for (auto& s : strings) {
            string t;
            // 计算将首字符移位到 'a' 所需的左移步数 diff
            int diff = s[0] - 'a';
            for (int i = 0; i < s.size(); ++i) {
                char c = s[i] - diff;
                // 若左移后越过 'a'，加 26 实现循环字母表回绕
                if (c < 'a') {
                    c += 26;
                }
                t.push_back(c);
            }
            // 按首字符对齐后的规范串 t 归入同一分组
            g[t].emplace_back(s);
        }
        vector<vector<string>> ans;
        for (auto& p : g) {
            ans.emplace_back(move(p.second));
        }
        return ans;
    }
};