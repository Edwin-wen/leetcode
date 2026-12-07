// clang-format off
// ============================================================================
// 3445. 奇偶频次间的最大差值 II - 方法一：枚举字符对 + 滑动窗口 + 前缀状态压缩
//
// 【算法思路】
// 字符集仅为 '0'..'4'，枚举所有 20 种不同字符对 (a, b)，目标是找长度 >= k 的子串使 a 出现奇数次、b 出现非零偶数次，并最大化 (curA - preA) - (curB - preB) = (curA - curB) - (preA - preB)。
// 用二维数组 t[2][2] 记录满足条件的合法左边界前缀中，各奇偶组合 (preA & 1, preB & 1) 对应的最小 preA - preB。
// 右指针 r 推进时，只要窗口长度 r - l >= k 且窗口内 b 至少出现 2 次（curB - preB >= 2），就右移 l 并将该前缀状态纳入 t；随后用 (curA - curB) - t[(curA & 1) ^ 1][curB & 1] 更新答案（a 奇偶不同、b 奇偶相同）。
//
// 【图示推演】
// 子串 [l+1, r] 频次差分解:
//   freq[a] = curA - preA (需为奇 -> preA 与 curA 奇偶相反)
//   freq[b] = curB - preB (需为正偶 -> preB 与 curB 奇偶相同且 curB - preB >= 2)
//   目标: max((curA - curB) - min(preA - preB))
//   通过 t[preA & 1][preB & 1] O(1) 查询合法最小前缀差。
//
// 【复杂度分析】
// 时间复杂度：O(|Σ|^2 * n)，其中 |Σ| = 5，枚举 20 对字符各线性扫描一次。
// 空间复杂度：O(1)，仅使用 2x2 状态表与常数个计数变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxDifference(String S, int k) {
        char[] s = S.toCharArray();
        int n = s.length;
        final int inf = Integer.MAX_VALUE / 2;
        int ans = -inf;
        // 枚举目标奇数频次字符 a 与目标偶数频次字符 b
        for (int a = 0; a < 5; ++a) {
            for (int b = 0; b < 5; ++b) {
                if (a == b) {
                    continue;
                }
                int curA = 0, curB = 0;
                int preA = 0, preB = 0;
                int[][] t = {{inf, inf}, {inf, inf}};
                for (int l = -1, r = 0; r < n; ++r) {
                    curA += s[r] == '0' + a ? 1 : 0;
                    curB += s[r] == '0' + b ? 1 : 0;
                    // 当窗口长度 >= k 且 b 出现至少 2 次时，将合法前缀纳入状态表 t
                    while (r - l >= k && curB - preB >= 2) {
                        t[preA & 1][preB & 1] = Math.min(t[preA & 1][preB & 1], preA - preB);
                        ++l;
                        preA += s[l] == '0' + a ? 1 : 0;
                        preB += s[l] == '0' + b ? 1 : 0;
                    }
                    // 查询互补奇偶状态的最小前缀差并更新最大频次差
                    ans = Math.max(ans, curA - curB - t[curA & 1 ^ 1][curB & 1]);
                }
            }
        }
        return ans;
    }
}