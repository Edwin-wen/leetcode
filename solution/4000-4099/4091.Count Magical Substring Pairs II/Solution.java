// clang-format off
// ============================================================================
// 4091. 统计神奇子字符串对 II - 方法一：滑动窗口
// 【算法思路】
// 定义 f[r][k] 为以 r 结尾、不同字符数不超过 k 的最长子串长度，则以 r 结尾且不同字符数恰好为 k 的子串个数为 f[r][k] - f[r][k - 1]。
// 对每个 k ∈ [1, 26] 用滑动窗口线性求出原串的 left 和反转串的 right（对应原串从 j + 1 向右延伸的子串），最后枚举分割点 j 和字符数 k 将两侧计数相乘累加。
// 【图示推演】
// 以 s = 「aba」 为例：
// 原串 left: j=0(「a」) 恰1种=1; j=1(「ab」) 恰1种=1, 恰2种=1
// 反转串 「aba」 right: j=0 对应 r=1(「ba」) 恰1种=1, 恰2种=1; j=1 对应 r=0(「a」) 恰1种=1
// 汇总: j=0 贡献 1*1=1, j=1 贡献 1*1=1 -> ans = 2
// 【复杂度分析】
// 时间复杂度：O(|Σ| * n)，对 26 种字符数上限各做一次双指针扫描。
// 空间复杂度：O(|Σ| * n)，用于存储 left 和 right 两个二维数组。
// ============================================================================
// clang-format on

class Solution {
    private long[][] calc(String s) {
        int n = s.length();
        long[][] f = new long[n][27];
        for (int k = 1; k <= 26; k++) {
            int[] cnt = new int[26];
            int l = 0, distinct = 0;
            for (int r = 0; r < n; r++) {
                if (cnt[s.charAt(r) - 'a']++ == 0) {
                    distinct++;
                }
                // 窗口内不同字符数超出 k 时右移左指针
                while (distinct > k) {
                    if (--cnt[s.charAt(l++) - 'a'] == 0) {
                        distinct--;
                    }
                }
                // 保存以 r 结尾、至多 k 种字符的最长子串长度
                f[r][k] = r - l + 1L;
            }
        }
        return f;
    }

    public long countMagicalPairs(String s) {
        int n = s.length();
        long[][] left = calc(s);
        long[][] right = calc(new StringBuilder(s).reverse().toString());
        long ans = 0;
        for (int j = 0; j < n - 1; j++) {
            int r = n - 2 - j;
            for (int k = 1; k <= 26; k++) {
                // 两侧恰好含 k 种字符的子串数相乘并累加进答案
                ans += (left[j][k] - left[j][k - 1]) * (right[r][k] - right[r][k - 1]);
            }
        }
        return ans;
    }
}