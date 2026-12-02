// clang-format off
// ============================================================================
// 1682. 最长回文子序列 II - 方法一：记忆化搜索
//
// 【算法思路】
// 「好的回文子序列」要求长度为偶数，且相邻两对配对字符不能相同。
// 定义 dfs(i, j, x) 表示在区间 [i, j] 内、上一对已选外层字符为 x 时的最长合法回文子序列长度，初始调用 dfs(0, n-1, 26)。
// 当 i >= j 返回 0；若 s[i] == s[j] 且 s[i] != x，可配对贡献 2 并递归 dfs(i+1, j-1, s[i])；否则分别尝试收缩左端或右端取最大值。
//
// 【图示推演】
// 以 s = 「bbabab」 为例：
//   dfs(0, 5, 无)：s[0]=s[5]='b' != 无 -> 配对 'b'，+2 + dfs(1, 4, 'b')
//   dfs(1, 4, 'b')：s[1]='b', s[4]='a' 不等 -> max(dfs(2,4,'b'), dfs(1,3,'b'))
//   dfs(2, 4, 'b')：s[2]=s[4]='a' != 'b' -> 配对 'a'，+2 + dfs(3,3,'a') = 2
//   总计 2 + 2 = 4（对应 「baab」）
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * C)，其中 n 为字符串长度，C = 26 为字符集大小。
// 空间复杂度：O(n^2 * C)，记忆化数组占用空间。
// ============================================================================
// clang-format on

class Solution {
    private int[][][] f;
    private String s;

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        this.s = s;
        f = new int[n][n][27];
        for (var a : f) {
            for (var b : a) {
                Arrays.fill(b, -1);
            }
        }
        return dfs(0, n - 1, 26);
    }

    private int dfs(int i, int j, int x) {
        // 区间内不足两个字符，返回 0
        if (i >= j) {
            return 0;
        }
        if (f[i][j][x] != -1) {
            return f[i][j][x];
        }
        int ans = 0;
        // 两端字符相等且不同于上一对字符 x，配对贡献 2
        if (s.charAt(i) == s.charAt(j) && s.charAt(i) - 'a' != x) {
            ans = dfs(i + 1, j - 1, s.charAt(i) - 'a') + 2;
        } else {
            // 否则分别收缩左右边界取最大值
            ans = Math.max(dfs(i + 1, j, x), dfs(i, j - 1, x));
        }
        f[i][j][x] = ans;
        return ans;
    }
}