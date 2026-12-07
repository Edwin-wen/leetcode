// clang-format off
// ============================================================================
// 2981. 找出出现至少三次的最长特殊子字符串 I - 方法一：二分查找 + 滑动窗口计数
//
// 【算法思路】
// 若存在长度为 x 且出现至少 3 次的特殊子串，则长度为 x - 1 的特殊子串也必然存在，具有单调性，故可二分答案 x ∈ [0, n]。
// 判定 check(x) 时，用双指针将 s 划分为若干极长连续相同字符段，长度为 L = j - i 的段可贡献 max(0, L - x + 1) 个长度为 x 的该字符特殊子串。
// 按字母累加所有段的贡献，只要任一字母累计达到 3 即返回 true。
//
// 【图示推演】
// 以 s = 「aaaa」, n = 4 为例：
//   整段连续 'a' 长度 L = 4：
//   二分 mid = 2: 贡献 4 - 2 + 1 = 3 >= 3 -> 可行，l = 2
//   二分 mid = 3: 贡献 4 - 3 + 1 = 2 <  3 -> 不可行，r = 2
//   最终返回最长长度 2
//
// 【复杂度分析】
// 时间复杂度：O((n + |Sigma|) log n)，|Sigma| = 26，二分 O(log n) 轮，每轮线性扫描字符串。
// 空间复杂度：O(|Sigma|)，仅需长度为 26 的计数数组。
// ============================================================================
// clang-format on

class Solution {
    private String s;
    private int n;

    public int maximumLength(String s) {
        this.s = s;
        n = s.length();
        int l = 0, r = n;
        while (l < r) {
            // 二分枚举最长特殊子串长度 mid
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l == 0 ? -1 : l;
    }

    private boolean check(int x) {
        int[] cnt = new int[26];
        for (int i = 0; i < n;) {
            int j = i + 1;
            // 双指针找出极长连续相同字符段 [i, j)
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            int k = s.charAt(i) - 'a';
            // 累加长度为 j - i 的连续段对长为 x 的特殊子串的贡献
            cnt[k] += Math.max(0, j - i - x + 1);
            if (cnt[k] >= 3) {
                return true;
            }
            i = j;
        }
        return false;
    }
}