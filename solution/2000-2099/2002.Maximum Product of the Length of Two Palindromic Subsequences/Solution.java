// clang-format off
// ============================================================================
// 2002. 两个回文子序列长度的最大乘积 - 方法一：二进制枚举 + 子集枚举
// 【算法思路】
// 由于 n <= 12，可用长度为 n 的二进制掩码 k 表示 s 的一个子序列；预处理数组 p[k] 标记掩码 k 对应的子序列是否为回文串（双指针跳过未选中的位）。
// 枚举所有回文掩码 i，其补集 mx = ((1 << n) - 1) ^ i 表示所有与 i 不相交的下标集合。
// 使用经典子集枚举技巧 j = (j - 1) & mx 枚举 mx 的所有非空子掩码 j，若 p[j] 为真，则用 popcount(i) * popcount(j) 更新最大乘积。
// 【图示推演】
// 以 s = 「bb」 (n=2) 为例，全集 11(二进制)：
//   回文预处理：p[01]=true(「b」), p[10]=true(「b」), p[11]=true(「bb」)
//   枚举 i=01(长1)：补集 mx=10 -> 子掩码 j=10(长1, 回文) -> 乘积 1*1 = 1
//   枚举 i=10(长1)：补集 mx=01 -> 子掩码 j=01(长1, 回文) -> 乘积 1*1 = 1
//   最终最大乘积 ans = 1
// 【复杂度分析】
// 时间复杂度：O(2^n * n + 3^n)，其中 n 为字符串 s 的长度。
// 空间复杂度：O(2^n)。
// ============================================================================
// clang-format on

class Solution {
    public int maxProduct(String s) {
        int n = s.length();
        boolean[] p = new boolean[1 << n];
        Arrays.fill(p, true);
        // 枚举每个子序列掩码 k，双指针检验其是否构成回文
        for (int k = 1; k < 1 << n; ++k) {
            for (int i = 0, j = n - 1; i < n; ++i, --j) {
                while (i < j && (k >> i & 1) == 0) {
                    ++i;
                }
                while (i < j && (k >> j & 1) == 0) {
                    --j;
                }
                // 对应字符不相等则标记为非回文并提前结束
                if (i < j && s.charAt(i) != s.charAt(j)) {
                    p[k] = false;
                    break;
                }
            }
        }
        int ans = 0;
        for (int i = 1; i < 1 << n; ++i) {
            if (p[i]) {
                int a = Integer.bitCount(i);
                // 求掩码 i 的补集 mx，枚举其所有非空子掩码 j
                int mx = ((1 << n) - 1) ^ i;
                for (int j = mx; j > 0; j = (j - 1) & mx) {
                    if (p[j]) {
                        int b = Integer.bitCount(j);
                        // 若 j 也是回文子序列，则用两者长度乘积更新答案
                        ans = Math.max(ans, a * b);
                    }
                }
            }
        }
        return ans;
    }
}