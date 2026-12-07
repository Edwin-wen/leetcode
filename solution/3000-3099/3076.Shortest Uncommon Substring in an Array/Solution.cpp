// clang-format off
// ============================================================================
// 3076. 数组中的最短非公共子字符串 - 方法一：枚举
//
// 【算法思路】
// 1. 数据规模较小（n <= 100，字符串长度 m <= 20），可直接对每个字符串 arr[i] 枚举所有子串。
// 2. 为满足「最短且字典序最小」，按子串长度 j 从 1 到 m 递增枚举；一旦在某个长度找到合法子串，即可在当前长度内取字典序最小者后结束更长长度的枚举。
// 3. 对每个候选子串 sub，仅当它优于当前 ans[i] 时，再检查它是否出现在其他任意 arr[k] (k != i) 中，若均未出现则更新 ans[i]。
//
// 【图示推演】
// 以 arr = [「cab」, 「ad」, 「bad」, 「c」] 为例，求 arr[0] = 「cab」：
// 长度 j = 1：「c」在 arr[3]，「a」在 arr[1]，「b」在 arr[2] -> 均不合法
// 长度 j = 2：「ca」未出现在其他串 -> ans[0] = 「ca」；「ab」也未出现且 「ab」 < 「ca」 -> ans[0] = 「ab」
// 该长度已找到答案，停止枚举，arr[0] 的结果为 「ab」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * m^4)，其中 n 为数组长度，m 为字符串最大长度（m <= 20）。
// 空间复杂度：O(m)，用于存储临时枚举的子串。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> shortestSubstrings(vector<string>& arr) {
        int n = arr.size();
        vector<string> ans(n);
        for (int i = 0; i < n; ++i) {
            int m = arr[i].size();
            // 按子串长度 j 从小到大枚举，一旦找到答案即停止更长长度的搜索
            for (int j = 1; j <= m && ans[i].empty(); ++j) {
                for (int l = 0; l <= m - j; ++l) {
                    string sub = arr[i].substr(l, j);
                    // 剪枝：仅当候选子串字典序更小时才去检查其他字符串
                    if (ans[i].empty() || sub < ans[i]) {
                        bool ok = true;
                        for (int k = 0; k < n && ok; ++k) {
                            // 检查 sub 是否作为子串出现在其他字符串 arr[k] 中
                            if (k != i && arr[k].find(sub) != string::npos) {
                                ok = false;
                            }
                        }
                        if (ok) {
                            ans[i] = sub;
                        }
                    }
                }
            }
        }
        return ans;
    }
};