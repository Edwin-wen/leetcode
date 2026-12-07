// clang-format off
// ============================================================================
// 2565. 最少得分子序列 - 方法一：前后缀预处理 + 二分查找
//
// 【题目描述】
// 给你两个字符串 s 和 t 。
//
// 你可以从字符串 t 中删除任意数目的字符。
//
// 如果没有从字符串 t 中删除字符，那么得分为 0 ，否则：
//
// - 令 left 为删除字符中的最小下标。
//
// - 令 right 为删除字符中的最大下标。
//
// 字符串的得分为 right - left + 1 。
//
// 请你返回使 t 成为 s 子序列的最小得分。
//
// 一个字符串的 子序列 是从原字符串中删除一些字符后（也可以一个也不删除），剩余字符不改变顺序得到的字符串。（比方说 "ace" 是 "abcde" 的子序列，但是 "aec" 不是）。
//
// 示例 1：
//
// 输入：s = "abacaba", t = "bzaa"
// 输出：1
// 解释：这个例子中，我们删除下标 1 处的字符 "z" （下标从 0 开始）。
// 字符串 t 变为 "baa" ，它是字符串 "abacaba" 的子序列，得分为 1 - 1 + 1 = 1 。
// 1 是能得到的最小得分。
//
// 示例 2：
//
// 输入：s = "cde", t = "xyz"
// 输出：3
// 解释：这个例子中，我们将下标为 0， 1 和 2 处的字符 "x" ，"y" 和 "z" 删除（下标从 0 开始）。
// 字符串变成 "" ，它是字符串 "cde" 的子序列，得分为 2 - 0 + 1 = 3 。
// 3 是能得到的最小得分。
//
// 提示：
//
// - 1 <= s.length, t.length <= 10^5
//
// - s 和 t 都只包含小写英文字母。
//
// 【算法思路】
// 删除下标范围 [left, right] 内的字符得分为 right - left + 1，因此最优方案等价于删除 t 的一个连续子串，
// 使剩余的 t 前缀与 t 后缀能分别作为 s 的不相交前缀子序列与后缀子序列。
// 预处理两个贪心匹配数组：f[j] 表示匹配 t[0..j] 所需的最左 s 结束下标，g[j] 表示匹配 t[j..n-1] 所需的最右 s 起始下标。
// 由于删除长度 len 具有单调性，二分枚举 len：只要存在起点 k 使 f[k-1] < g[k+len]，说明删去 t[k..k+len-1] 可行。
//
// 【图示推演】
// 以 s = 「abacaba」, t = 「bzaa」 为例（m=7, n=4）：
//   前缀匹配 f: t[0]='b'->1, t[1]='z'->inf -> f = [1, inf, inf, inf]
//   后缀匹配 g: t[3]='a'->6, t[2]='a'->4, t[1]='z'->-1 -> g = [-1, -1, 4, 6]
//   二分 len=1: 取 k=1 删去 t[1]='z'，检查 f[0]=1 < g[2]=4 成立 -> 最小得分 1。
//
// 【复杂度分析】
// 时间复杂度：O(m + n log n)，其中 m、n 为 s、t 长度，前后缀预处理 O(m+n)，二分验证 O(n log n)。
// 空间复杂度：O(n)，数组 f 与 g 各占 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[] f;
    private int[] g;

    public int minimumScore(String s, String t) {
        m = s.length();
        n = t.length();
        f = new int[n];
        g = new int[n];
        for (int i = 0; i < n; ++i) {
            f[i] = 1 << 30;
            g[i] = -1;
        }
        for (int i = 0, j = 0; i < m && j < n; ++i) {
            if (s.charAt(i) == t.charAt(j)) {
                // 贪心计算 t 各前缀在 s 中的最左匹配位置 f[j]
                f[j] = i;
                ++j;
            }
        }
        for (int i = m - 1, j = n - 1; i >= 0 && j >= 0; --i) {
            if (s.charAt(i) == t.charAt(j)) {
                // 贪心计算 t 各后缀在 s 中的最右匹配位置 g[j]
                g[j] = i;
                --j;
            }
        }
        int l = 0, r = n;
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

    private boolean check(int len) {
        for (int k = 0; k < n; ++k) {
            int i = k - 1, j = k + len;
            int l = i >= 0 ? f[i] : -1;
            int r = j < n ? g[j] : m + 1;
            // 检验删除长度为 len 的子串后剩余前后缀是否在 s 中不重叠
            if (l < r) {
                return true;
            }
        }
        return false;
    }
}