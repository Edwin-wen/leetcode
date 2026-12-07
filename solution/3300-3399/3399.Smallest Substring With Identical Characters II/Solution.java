// clang-format off
// ============================================================================
// 3399. 字符相同的最短子字符串 II - 方法一：二分答案 + 贪心校验
// 【算法思路】
// 与 3398 题题意相同但数据规模扩大至 n <= 10^5。二分答案的时间复杂度为 O(n log n)，依然能轻松通过。
// 校验长度 m 是否可行：m == 1 时分别与「0101...」和「1010...」比对取较小翻转次数；m >= 2 时对每个长度为 k 的极长相同字符段累加 floor(k / (m + 1))，判断总翻转次数是否不超过 numOps。
// 【图示推演】
// 示例 2: s = 「0000」, numOps = 2
// 二分 mid = 1: 与「0101」差 2 位，与「1010」差 2 位 -> min(2, 2) = 2 <= 2 (可行)
// 右边界收缩至 r = 1，循环结束返回 1
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为字符串长度。空间复杂度：O(1)。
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
        // m == 1 时计算变为两种交替串所需翻转次数的较小值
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
                    // m >= 2 时每段连续字符按 k / (m + 1) 计翻转次数
                    cnt += k / (m + 1);
                    k = 0;
                }
            }
        }
        return cnt <= numOps;
    }
}
