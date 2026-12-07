// clang-format off
// ============================================================================
// 2609. 最长平衡子字符串 - 方法一：暴力枚举
// 【算法思路】
// 由于字符串长度 n <= 50，可以直接双重循环枚举所有子串 s[i..j]，并编写 check(i, j) 检验其是否平衡。
// 检验时从左到右扫描子串统计 '1' 的个数 cnt：一旦在出现 '1' 之后又遇到 '0' 则非法，
// 扫描结束后若 cnt * 2 == j - i + 1 说明 0 和 1 数量相等且所有 0 都在 1 之前，用子串长度更新答案。
// 【图示推演】
// s = 「01000111」：
//   check(0, 1) 「01」: cnt=1, 2*1==2 -> 合法，ans=2
//   check(2, 7) 「000111」: 先三个 0 后三个 1, cnt=3, 2*3==6 -> 合法，ans=6
//   check(0, 3) 「0100」: 遇 '1' 后又遇 '0' -> 立即返回 false
// 【复杂度分析】
// 时间复杂度：O(n^3)，枚举 O(n^2) 个子串，每次检查 O(n)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findTheLongestBalancedSubstring(string s) {
        int n = s.size();
        int ans = 0;
        auto check = [&](int i, int j) -> bool {
            int cnt = 0;
            for (int k = i; k <= j; ++k) {
                if (s[k] == '1') {
                    ++cnt;
                // 已经出现过 1 后又遇到 0，不满足所有 0 在 1 之前
                } else if (cnt) {
                    return false;
                }
            }
            // 1 的数量恰为子串长度一半时才是平衡子串
            return cnt * 2 == j - i + 1;
        };
        // 枚举所有子串区间 [i, j] 并更新最大长度
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (check(i, j)) {
                    ans = max(ans, j - i + 1);
                }
            }
        }
        return ans;
    }
};