// clang-format off
// ============================================================================
// 320. 列举单词的全部缩写 - 方法一：DFS 递归拼接后缀
//
// 【算法思路】
// 由于两个被数字替换的子串不能相邻（否则数字应当合并为一个更大的数字），设计 dfs(i) 返回子串 word[i..] 的全部合法缩写列表。
// 在位置 i 处有两类合法转移（保证数字不连续）：
// 1. 保留字母 word[i]，将其拼接到 dfs(i + 1) 返回的每个后缀缩写前面；
// 2. 将连续子串 word[i..j)（i + 1 <= j <= n）压缩为数字 (j - i)：紧跟在数字后面，若 j < n 则必须紧接保留一个字母 word[j]（作为间隔，防止与下一段数字相邻），再接上 dfs(j + 1) 的全部后缀缩写；若 j == n 则直接结尾。
// 边界条件 i >= n 返回 [「」]。
//
// 【图示推演】
// 示例：word = 「ab」 (n = 2)
// dfs(2) = [「」]
// dfs(1): 留'b'+dfs(2)=「b」;  缩[1..2)为'1'+dfs(3)=「1」 -> [「b」, 「1」]
// dfs(0): 留'a'+dfs(1)=[「ab」,「a1」];
//         缩j=1([0..1)为'1')+'b'+dfs(2)=「1b」;  缩j=2([0..2)为'2')+dfs(3)=「2」
// 合并结果：[「ab」, 「a1」, 「1b」, 「2」]
//
// 【复杂度分析】
// - 时间复杂度：O(n * 2^n)，共生成 2^n 个缩写，每个缩写拼接耗时 O(n)。
// - 空间复杂度：O(n * 2^n)（含结果列表；递归栈深度为 O(n)）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> generateAbbreviations(string word) {
        int n = word.size();
        function<vector<string>(int)> dfs = [&](int i) -> vector<string> {
            if (i >= n) {
                return {""};
            }
            vector<string> ans;
            // 分支一：保留当前字符 word[i]，拼接 dfs(i + 1) 的所有后缀结果
            for (auto& s : dfs(i + 1)) {
                string p(1, word[i]);
                ans.emplace_back(p + s);
            }
            // 分支二：将 [i, j) 压缩为数字 (j - i)，并在 j < n 时保留 word[j] 隔开下一段
            for (int j = i + 1; j <= n; ++j) {
                for (auto& s : dfs(j + 1)) {
                    // 若 j 已到达末尾则不附加字符，否则附加分隔字母 word[j]
                    string p = j < n ? string(1, word[j]) : "";
                    ans.emplace_back(to_string(j - i) + p + s);
                }
            }
            return ans;
        };
        return dfs(0);
    }
};