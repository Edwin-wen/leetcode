// clang-format off
// ============================================================================
// 97. 交错字符串 - 方法三：滚动数组优化
//
// 【算法思路】
// 观察方法二的转移方程，计算第 i 行时 f[i][j] 仅依赖上一行的同列值 f[i-1][j] 以及本行的前一列值 f[i][j-1]，满足滚动压缩条件。
// 只维护一维数组 f[0..n]：外层遍历 i、内层正序遍历 j 时，未覆盖前的 f[j] 即代表上一行的 f[i-1][j]，先按 s1[i-1] == s3[k] 更新为 f[j] && (s1[i-1] == s3[k])（i==0 时保留原值）；接着若 j > 0 且 s2[j-1] == s3[k]，再将 f[j-1]（已更新为当前行的 f[i][j-1]）或入 f[j]。
//
// 【图示推演】
// 示例：s1 = 「ab」, s2 = 「bc」, s3 = 「abbc」，初始 f = [T, F, F]
// i=0: j=0 保持 T; j=1 s2[0]=b!=a -> F; j=2 -> F  => f=[T, F, F]
// i=1(s1[0]=a): j=0 a==a -> T; j=1 f[1]=F, s2[0]=b==s3[1] -> T; j=2 -> F => f=[T, T, F]
// i=2(s1[1]=b): j=0 b!=b -> F; j=1 f[1]=T&(b==b)->T; j=2 s2[1]=c==s3[3]&f[1]->T => f=[F, T, T]
// 返回 f[2] = true
//
// 【复杂度分析】
// 时间复杂度：O(mn)；空间复杂度：O(n)，仅使用长度为 |s2| + 1 的滚动数组。
// ============================================================================
// clang-format on

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        // 若两串长度之和不等于 s3 长度则直接返回 false
        if (m + n != s3.length()) {
            return false;
        }
        boolean[] f = new boolean[n + 1];
        f[0] = true;
        for (int i = 0; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                int k = i + j - 1;
                // 利用覆写前的 f[j]（即上一行同列）完成 s1 方向的转移
                if (i > 0) {
                    f[j] &= s1.charAt(i - 1) == s3.charAt(k);
                }
                // 利用刚更新的 f[j-1]（即本行左侧）完成 s2 方向的转移
                if (j > 0) {
                    f[j] |= (f[j - 1] & s2.charAt(j - 1) == s3.charAt(k));
                }
            }
        }
        return f[n];
    }
}