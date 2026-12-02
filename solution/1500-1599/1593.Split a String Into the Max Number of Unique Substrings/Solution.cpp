// clang-format off
// ============================================================================
// 1593. 拆分字符串使唯一子字符串的数目最大 - 方法一：回溯 + 剪枝
//
// 【算法思路】
// 字符串长度 n <= 16，可以通过回溯枚举所有合法的拆分方案，并用哈希集合 st 维护当前已拆分出的唯一子串。
// 设计递归函数 dfs(i) 表示从下标 i 开始拆分后缀 s[i:]：若当前已拆分段数 len(st) 加上剩余字符数 n - i 仍不超过已知最大答案 ans，则无论如何细分都无法更优，直接剪枝返回。
// 否则枚举当前段结束位置 j (i < j <= n)，若子串 s[i:j] 未出现在 st 中，则将其加入 st 并递归处理 dfs(j)，回溯时从 st 中移除。
//
// 【图示推演】
// 以 s = 「ababccc」 为例（n = 7）：
//   i=0: 取「a」 -> st={a}
//     i=1: 取「b」 -> st={a, b}
//       i=2: 「a」已存在跳过，取「ab」 -> st={a, b, ab}
//         i=4: 取「c」 -> st={a, b, ab, c}
//           i=5: 「c」已存在跳过，取「cc」 -> st={a, b, ab, c, cc}
//             i=7: 到达末尾，更新 ans = max(ans, 5) = 5
//   回溯尝试其他分支时，若 len(st) + (7 - i) <= 5 则直接剪枝返回。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * 2^n)，最多有 2^(n-1) 种拆分方式，每次切片与哈希操作耗时 O(n)。
// 空间复杂度：O(n)，递归栈与哈希集合中存储的字符总数不超过 n。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxUniqueSplit(string s) {
        unordered_set<string> st;
        int n = s.size();
        int ans = 0;
        auto dfs = [&](this auto&& dfs, int i) -> void {
            // 剪枝：即使剩余每个字符单独成段也无法超过当前最优解
            if (st.size() + n - i <= ans) {
                return;
            }
            // 已拆分至字符串末尾，更新最大唯一子串数目
            if (i >= n) {
                ans = max(ans, (int) st.size());
                return;
            }
            for (int j = i + 1; j <= n; ++j) {
                string t = s.substr(i, j - i);
                // 仅当子串 t 尚未出现过时，将其纳入集合并继续递归
                if (!st.contains(t)) {
                    st.insert(t);
                    dfs(j);
                    // 回溯，撤销当前子串的选择
                    st.erase(t);
                }
            }
        };
        dfs(0);
        return ans;
    }
};
