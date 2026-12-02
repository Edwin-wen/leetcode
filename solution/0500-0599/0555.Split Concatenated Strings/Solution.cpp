// clang-format off
// ============================================================================
// 555. 分割连接字符串 - 方法一：贪心反转 + 枚举切分串与切点
//
// 【算法思路】
// 所有字符串依次首尾相接成环，再从某处切开拉直。对于最终没有被切刀划开的其余所有完整字符串，为了使整个结果字符串字典序最大，每个字符串都应该事先取「原串与反转串中字典序更大的那一个」。
// 而切点恰好落在其中的那个字符串 strs[i] 则无法直接贪心决定方向（因为它的后半段在最前面、前半段在最末尾），因此需同时考虑 strs[i] 保持当前方向与再次反转两种情况。
// 先将每个 strs[i] 贪心更新为 max(s, reverse(s))；再枚举被切开的串 i（其余串按环状拼接为 t = strs[i+1:] + strs[:i]），以及串内的每个切分下标 j，取 a + t + b 与 reverse(b) + t + reverse(a) 的最大值。
//
// 【图示推演】
// 示例：strs = [「abc」, 「xyz」]
// 第 1 步各自取最大字典序方向：strs 变为 [「cba」, 「zyx」]
// 第 2 步枚举切点：
//   切在 i=1 「zyx」、j=0 (a=「zyx」, b=「」), t=「cba」 -> 「zyxcba」
//   其余切法如 「xyzcba」 等字典序均更小 -> 最终返回 「zyxcba」
//
// 【复杂度分析】
// - 时间复杂度：O(L^2)，其中 L 为所有字符串的总长度，枚举总计 L 个切分位置，每次拼接与比较耗时 O(L)。
// - 空间复杂度：O(L)，用于存储拼接后的中间字符串 t 和候选结果串。
// ============================================================================
// clang-format on

class Solution {
public:
    string splitLoopedString(vector<string>& strs) {
        for (auto& s : strs) {
            // 预处理贪心：未切开的字符串必然取自身与反转串中字典序较大者
            string t{s.rbegin(), s.rend()};
            s = max(s, t);
        }
        int n = strs.size();
        string ans = "";
        for (int i = 0; i < strs.size(); ++i) {
            auto& s = strs[i];
            string t;
            // 按环形顺序拼接除当前串 strs[i] 之外的所有其余字符串为 t
            for (int j = i + 1; j < n; ++j) {
                t += strs[j];
            }
            for (int j = 0; j < i; ++j) {
                t += strs[j];
            }
            for (int j = 0; j < s.size(); ++j) {
                // 分别尝试当前串正放切分 (a+t+b) 与反转后切分 (rev(b)+t+rev(a)) 并更新最大字典序
                auto a = s.substr(j);
                auto b = s.substr(0, j);
                auto cur = a + t + b;
                if (ans < cur) {
                    ans = cur;
                }
                reverse(a.begin(), a.end());
                reverse(b.begin(), b.end());
                cur = b + t + a;
                if (ans < cur) {
                    ans = cur;
                }
            }
        }
        return ans;
    }
};