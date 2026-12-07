// clang-format off
// ============================================================================
// 2609. 最长平衡子字符串 - 方法二：枚举优化
// 【算法思路】
// 合法的平衡子串必然由一段连续的 '0' 紧接一段连续的 '1' 构成，因此只需一次遍历并维护当前连续 '0' 的个数 zero 与连续 '1' 的个数 one。
// 遇到 '0' 时，若之前已有 '1'（one > 0），说明开启了新一轮连续段，将 zero 和 one 清零后再令 zero 加 1；
// 遇到 '1' 时，令 one 加 1，当前可构成的最长平衡子串长度为 2 * min(zero, one)，据此更新答案。
// 【图示推演】
// s = 「01000111」：
//   '0' -> zero=1, one=0
//   '1' -> zero=1, one=1, ans=max(0, 2*1)=2
//   '0' -> one>0 清零后 zero=1, one=0；后续两 '0' 使 zero=3
//   '1','1','1' -> one=1,2,3 -> ans 更新为 2*min(3,3) = 6
// 【复杂度分析】
// 时间复杂度：O(n)，仅遍历字符串一次。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int findTheLongestBalancedSubstring(String s) {
        int zero = 0, one = 0;
        int ans = 0, n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '0') {
                // 遇 0 且 one > 0 时开启新的连续 0-1 分段
                if (one > 0) {
                    zero = 0;
                    one = 0;
                }
                // 统计当前连续 0 的个数
                ++zero;
            } else {
                // 遇 1 累加并更新最长平衡子串长度
                ans = Math.max(ans, 2 * Math.min(zero, ++one));
            }
        }
        return ans;
    }
}