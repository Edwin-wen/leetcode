// clang-format off
// ============================================================================
// 2983. 回文串重新排列查询 - 方法一：前缀和 + 分类讨论
//
// 【算法思路】
// 将偶数长度串 s 均分为前半段 s[0..m-1] 与反转后的后半段 t = reverse(s[m..n-1])，原查询右半区间 [c, d] 映射为 t 中区间 [n - 1 - d, n - 1 - c]。问题转化为：分别重排 s[a..b] 和 t[c..d] 后能否使 s == t。
// 预处理 s、t 各字母的前缀计数 pre1、pre2，以及两串逐位不等的前缀和 diff；不妨令 a <= c（否则交换两串与区间角色）。
// 先检查不可重排的前缀 [0, a-1] 与后缀 [max(b, d)+1, m-1] 是否无差异，再按两区间关系分三种情况讨论：包含 (d <= b)、不相交 (b < c)、部分重叠 (c <= b < d，扣除各自必须填补对方不可动区域的字符后比对剩余多重集)。
//
// 【图示推演】
// 以 s = 「abcabc」, query = [1, 1, 3, 5] 为例（m = 3）：
//   前半 s = 「abc」，反转后半 t = 「cba」，diff = [0, 1, 1, 2]
//   映射区间：[a,b] = [1,1], [c,d] = [5-5, 5-3] = [0,2] -> 交换使 a <= c，即 t[0..2] 包含 s[1..1]
//   区间外无差异，且 [0..2] 内两串字符计数均为 {a:1, b:1, c:1} -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O((n + q) * |Sigma|)，|Sigma| = 26，预处理前缀和 O(n * |Sigma|)，每次查询 O(|Sigma|)。
// 空间复杂度：O(n * |Sigma|)，存储 pre1、pre2 和 diff 数组。
// ============================================================================
// clang-format on

class Solution {
    public boolean[] canMakePalindromeQueries(String s, int[][] queries) {
        int n = s.length();
        int m = n / 2;
        // 将后半段反转得到 t，把回文问题转化为两等长串相等
        String t = new StringBuilder(s.substring(m)).reverse().toString();
        s = s.substring(0, m);
        int[][] pre1 = new int[m + 1][0];
        int[][] pre2 = new int[m + 1][0];
        int[] diff = new int[m + 1];
        pre1[0] = new int[26];
        pre2[0] = new int[26];
        for (int i = 1; i <= m; ++i) {
            pre1[i] = pre1[i - 1].clone();
            pre2[i] = pre2[i - 1].clone();
            ++pre1[i][s.charAt(i - 1) - 'a'];
            ++pre2[i][t.charAt(i - 1) - 'a'];
            // 预处理前缀字符计数与逐位差异前缀和 diff
            diff[i] = diff[i - 1] + (s.charAt(i - 1) == t.charAt(i - 1) ? 0 : 1);
        }
        boolean[] ans = new boolean[queries.length];
        for (int i = 0; i < queries.length; ++i) {
            int[] q = queries[i];
            int a = q[0], b = q[1];
            // 映射右半区间到 t 的坐标并规范化使 a <= c
            int c = n - 1 - q[3], d = n - 1 - q[2];
            ans[i] = a <= c ? check(pre1, pre2, diff, a, b, c, d)
                            : check(pre2, pre1, diff, c, d, a, b);
        }
        return ans;
    }

    private boolean check(int[][] pre1, int[][] pre2, int[] diff, int a, int b, int c, int d) {
        // 检查区间外不可重排的前缀与后缀是否存在差异
        if (diff[a] > 0 || diff[diff.length - 1] - diff[Math.max(b, d) + 1] > 0) {
            return false;
        }
        if (d <= b) {
            return Arrays.equals(count(pre1, a, b), count(pre2, a, b));
        }
        if (b < c) {
            return diff[c] - diff[b + 1] == 0 && Arrays.equals(count(pre1, a, b), count(pre2, a, b))
                && Arrays.equals(count(pre1, c, d), count(pre2, c, d));
        }
        // 部分重叠情形：扣除各自填补对方不可动部分的字符后比对剩余计数
        int[] cnt1 = sub(count(pre1, a, b), count(pre2, a, c - 1));
        int[] cnt2 = sub(count(pre2, c, d), count(pre1, b + 1, d));
        return cnt1 != null && cnt2 != null && Arrays.equals(cnt1, cnt2);
    }

    private int[] count(int[][] pre, int i, int j) {
        int[] cnt = new int[26];
        for (int k = 0; k < 26; ++k) {
            cnt[k] = pre[j + 1][k] - pre[i][k];
        }
        return cnt;
    }

    private int[] sub(int[] cnt1, int[] cnt2) {
        int[] cnt = new int[26];
        for (int i = 0; i < 26; ++i) {
            cnt[i] = cnt1[i] - cnt2[i];
            if (cnt[i] < 0) {
                return null;
            }
        }
        return cnt;
    }
}