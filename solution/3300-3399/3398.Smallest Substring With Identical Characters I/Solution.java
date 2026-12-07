// clang-format off
// ============================================================================
// 3398. 字符相同的最短子字符串 I - 方法一：二分答案 + 贪心校验
// 【算法思路】
// 最长相同字符子串的长度 m 具有单调性（若 m 可行则 m + 1 必然可行），可在 [1, n] 内二分最小可行的 m。
// 当 m == 1 时，最终串只能是交替串「0101...」或「1010...」，取与原串差异位数的较小值 min(cnt, n - cnt)；当 m >= 2 时，每段长度为 k 的连续相同字符只需每 m + 1 个字符翻转 1 个即可拆碎且不会连成新长段，最少翻转次数为 floor(k / (m + 1))。
// 【图示推演】
// 示例 1: s = 「000001」, numOps = 1
// 二分 mid = 1: 与「010101」差 2 位，与「101010」差 4 位 -> min(2, 4) = 2 > 1 (不可行)
// 二分 mid = 2: 连续段 「00000」(k=5) 需 5 // (2+1) = 1 次，「1」(k=1) 需 0 次 -> 总计 1 <= 1 (可行)
// 最终收敛到最小可行长度 l = 2
// 【复杂度分析】
// 时间复杂度：O(n log n)，二分 O(log n) 次，每次校验 O(n)。空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;
    private int numOps;

    public int minLength(String s, int numOps) {
        this.numOps = numOps;
        this.s = s.toCharArray();
        int l = 1, r = s.length();
        // 二分查找最小可行的最长相同子串长度
        while (l < r) {
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int m) {
        int cnt = 0;
        // m == 1 时比较两种交替串的差异位数取较小值
        if (m == 1) {
            char[] t = {'0', '1'};
            for (int i = 0; i < s.length; ++i) {
                if (s[i] == t[i & 1]) {
                    ++cnt;
                }
            }
            cnt = Math.min(cnt, s.length - cnt);
        } else {
            int k = 0;
            for (int i = 0; i < s.length; ++i) {
                ++k;
                if (i == s.length - 1 || s[i] != s[i + 1]) {
                    // m >= 2 时每段长度 k 至少翻转 k / (m + 1) 次
                    cnt += k / (m + 1);
                    k = 0;
                }
            }
        }
        return cnt <= numOps;
    }
}
