// clang-format off
// ============================================================================
// 960. 删列造序 III - 方法一：动态规划（最长不下降子序列）
// 【算法思路】
// 删除最少列使每一行各自按字典序非降，等价于保留最多列使得被保留的列在每一行上都满足非严格递增，即多行共同的「最长不下降子序列（LIS）」。
// 定义 f[i] 表示以第 i 列结尾的最长合法保留列数（初始全为 1）。枚举 j < i，若所有字符串 s 都满足 s[j] <= s[i]，则第 i 列可接在第 j 列之后，更新 f[i] = max(f[i], f[j] + 1)。最终答案为 n - max(f)。
// 【图示推演】
// 例：strs = [「babca」, 「bbazb」]（共 5 列）
// 列 0(b,b) -> f[0]=1；列 1(a,b) -> f[1]=1；列 2(b,a) -> f[2]=1
// 列 3(c,z) 可接在列 0,1,2 后 -> f[3]=2；列 4(a,b) 可接在列 1 后 -> f[4]=2
// 最长保留列数 max(f)=2，最少删除列数 = 5 - 2 = 3。
// 【复杂度分析】
// 时间复杂度：O(n^2 * m)，n 为列数、m 为行数。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int minDeletionSize(String[] strs) {
        int n = strs[0].length();
        int[] f = new int[n];
        Arrays.fill(f, 1);
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                boolean ok = true;
                for (String s : strs) {
                    // 若存在任意一行 s[j] > s[i]，则第 i 列不能接在第 j 列后
                    if (s.charAt(j) > s.charAt(i)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    // 更新以第 i 列结尾的最长不下降列数
                    f[i] = Math.max(f[i], f[j] + 1);
                }
            }
        }
        // 总列数减去最大保留列数即为答案
        return n - Arrays.stream(f).max().getAsInt();
    }
}
