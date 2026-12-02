// clang-format off
// ============================================================================
// 821. 字符的最短距离 - 方法一：两次遍历
// 【算法思路】
// 对于字符串中的任意下标 i，离它最近的字符 c 要么在它左侧（含自身），要么在它右侧（含自身）。
// 第一遍从左向右遍历，维护最近一次出现字符 c 的位置 pre（初始为负无穷），记录每个位置到左侧最近 c 的距离 i - pre。
// 第二遍从右向左遍历，维护最近一次出现字符 c 的位置 suf（初始为正无穷），取 ans[i] = min(ans[i], suf - i) 即可得到全局最短距离。
// 【图示推演】
// 以 s = 「aaab」, c = 「b」 为例：
//   下标:         0   1   2   3
//   字符:         a   a   a   b
//   左->右(i-pre): +inf +inf +inf  0   (pre 在下标 3 更新)
//   右->左(suf-i):  3   2   1   0    (suf 在下标 3 更新)
//   取较小值 ans: [3,  2,  1,  0]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，共线性遍历两次。
// 空间复杂度：O(1)，除返回结果数组外仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        final int inf = 1 << 30;
        Arrays.fill(ans, inf);
        // 左向遍历：维护左侧最近出现 c 的下标 pre 并计算 i - pre
        for (int i = 0, pre = -inf; i < n; ++i) {
            if (s.charAt(i) == c) {
                pre = i;
            }
            ans[i] = Math.min(ans[i], i - pre);
        }
        // 右向遍历：维护右侧最近出现 c 的下标 suf 并更新最短距离
        for (int i = n - 1, suf = inf; i >= 0; --i) {
            if (s.charAt(i) == c) {
                suf = i;
            }
            // 取左侧距离与右侧距离 suf - i 的较小值
            ans[i] = Math.min(ans[i], suf - i);
        }
        return ans;
    }
}