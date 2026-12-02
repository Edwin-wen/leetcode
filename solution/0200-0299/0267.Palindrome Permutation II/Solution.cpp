// clang-format off
// ============================================================================
// 267. 回文排列 II - 方法一：频次校验 + 由中心向两侧回溯
//
// 【算法思路】
// 首先统计 s 中各字符出现次数：若出现奇数次的字符超过 1 个，则无法构成任何回文排列，直接返回空列表；否则将唯一出现奇数次的字符（若存在）取出作为回文中心 mid（否则 mid 为空串）。
// 随后从中心串 mid 出发执行回溯 dfs(t)：遍历所有剩余次数大于 1 的不同字符 c，将其可用次数减 2 并左右对称拼接为 c + t + c 后继续递归，返回时恢复次数。
// 由于每次枚举的是「不同的字符键」而非下标位置，天然避免了重复排列；当 t 长度等于原串长度 n 时收集一个有效结果。
//
// 【图示推演】
// 以 s = 「aabb」 为例（cnt={'a':2, 'b':2}, mid=「」）：
//   dfs(「」):
//     选 'a' (cnt['a']-=2): dfs(「aa」) -> 选 'b' -> dfs(「baab」) 收录「baab」
//     选 'b' (cnt['b']-=2): dfs(「bb」) -> 选 'a' -> dfs(「abba」) 收录「abba」
// 最终返回 [「baab」, 「abba」]
//
// 【复杂度分析】
// 时间复杂度：O((n/2 + 1) * (n/2)!) 级别，最多生成 (n/2)! 个半边排列，每次拼接耗时 O(n)。
// 空间复杂度：O(n)，递归栈深度不超过 n/2 + 1，字符计数表为常数空间 O(|Σ|)。
// ============================================================================
// clang-format on

class Solution {
public:
    int n;
    vector<string> ans;
    unordered_map<char, int> cnt;

    vector<string> generatePalindromes(string s) {
        n = s.size();
        for (char c : s) ++cnt[c];
        string mid = "";
        for (auto& [k, v] : cnt) {
            // 若存在超过一个奇数次字符，直接返回空结果集
            if (v & 1) {
                if (mid != "") {
                    return ans;
                }
                mid += k;
            }
        }
        dfs(mid);
        return ans;
    }

    void dfs(string t) {
        // 当前回文串长度达到 n 时，收录一个不重复的完整回文排列
        if (t.size() == n) {
            ans.push_back(t);
            return;
        }
        // 按字符种类枚举剩余不少于 2 个的字符，向左右对称包裹并回溯
        for (auto& [k, v] : cnt) {
            if (v > 1) {
                v -= 2;
                dfs(k + t + k);
                v += 2;
            }
        }
    }
};