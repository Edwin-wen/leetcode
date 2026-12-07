// clang-format off
// ============================================================================
// 2982. 找出出现至少三次的最长特殊子字符串 II - 方法一：二分查找 + 滑动窗口计数
//
// 【算法思路】
// 与 2981 题题意相同，但数据范围扩大到 n <= 5 * 10^5，必须使用 O(n log n) 算法。答案长度具有单调性，二分枚举长度 mid ∈ [0, n]。
// 判定 check(x) 时线性扫描极长连续相同字符段 [i, j)，长度为 L = j - i 的段对字符 s[i] 的长为 x 的特殊子串贡献 max(0, L - x + 1) 次。
// 一旦某字符累计次数 >= 3 即返回 true，否则返回 false。
//
// 【图示推演】
// 以 s = 「abcaba」, n = 6 为例：
//   连续段：'a'(1), 'b'(1), 'c'(1), 'a'(1), 'b'(1), 'a'(1)
//   二分 mid = 1: 'a' 累计 1+1+1 = 3 >= 3 -> 可行，l = 1
//   二分 mid = 2: 所有段长均为 1 < 2，累计 0 < 3 -> 不可行，r = 1
//   最终返回 1
//
// 【复杂度分析】
// 时间复杂度：O((n + |Sigma|) log n)，|Sigma| = 26，二分 O(log n) 轮，每轮 O(n) 扫描。
// 空间复杂度：O(|Sigma|)，仅使用长度为 26 的计数数组。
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
            // 二分枚举最长合法特殊子串长度 mid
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
            // 累加该连续段对长为 x 的特殊子串的贡献次数
            cnt[k] += Math.max(0, j - i - x + 1);
            if (cnt[k] >= 3) {
                return true;
            }
            i = j;
        }
        return false;
    }
}