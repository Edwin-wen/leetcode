// clang-format off
// ============================================================================
// 1531. 压缩字符串 II - 方法一：记忆化搜索
// 【算法思路】
// 定义 dp[i][k] 表示对后缀 s[i..n-1] 至多删除 k 个字符后能得到的最短行程长度编码长度。
// 枚举当前编码段的右端点 j：为了把 s[i..j] 压缩成同一字符，只需保留区间内出现次数最多的字符（频次 maxFreq），删除其余 (j - i + 1 - maxFreq) 个字符。
// 状态转移为 dp[i][k] = min(getLength(maxFreq) + compression(j + 1, k - del))，利用记忆化数组避免重复计算。
// 【图示推演】
// 以 s = 「aaabcccd」, k = 2 为例：
//   i=0, k=2: 选段 s[0..2]=「aaa」(maxFreq=3, del=0) -> 长度 2 + compression(3, 2)
//   i=3, k=2: 选段 s[3..6]=「bccc」(maxFreq=3, del=1) -> 长度 2 + compression(7, 1)
//   i=7, k=1: 剩余长度 1 <= k=1 可全删 -> 返回 0
//   总计最短编码长度 = 2 + 2 + 0 = 4 (「a3c3」)。
// 【复杂度分析】
// 时间复杂度：O(n^2 * k)，共 O(n * k) 个状态，每个状态枚举右端点 j 耗时 O(n)。
// 空间复杂度：O(n * k)，用于存储记忆化数组 dp。
// ============================================================================
// clang-format on

class Solution {
    public int getLengthOfOptimalCompression(String s, int k) {
        // dp[i][k] := the length of the optimal compression of s[i..n) with at most
        // k deletion
        dp = new int[s.length()][k + 1];
        Arrays.stream(dp).forEach(A -> Arrays.fill(A, K_MAX));
        return compression(s, 0, k);
    }

    private static final int K_MAX = 101;
    private int[][] dp;

    private int compression(final String s, int i, int k) {
        if (k < 0) {
            return K_MAX;
        }
        // 到达串尾或剩余字符可全部删除时，编码长度为 0
        if (i == s.length() || s.length() - i <= k) {
            return 0;
        }
        if (dp[i][k] != K_MAX) {
            return dp[i][k];
        }
        int maxFreq = 0;
        int[] count = new int[128];
        // Make letters in s[i..j] be the same.
        // Keep the letter that has the maximum frequency in this range and remove
        // the other letters.
        for (int j = i; j < s.length(); ++j) {
            // 维护区间 s[i..j] 中出现次数最多的字符频次
            maxFreq = Math.max(maxFreq, ++count[s.charAt(j)]);
            // 保留众数字符并删去其余字符，转移到后续子问题
            dp[i][k] = Math.min(
                dp[i][k], getLength(maxFreq) + compression(s, j + 1, k - (j - i + 1 - maxFreq)));
        }
        return dp[i][k];
    }

    // Returns the length to compress `maxFreq`.
    // 根据连续相同字符频次计算行程编码所占长度
    private int getLength(int maxFreq) {
        if (maxFreq == 1) {
            return 1; // c
        }
        if (maxFreq < 10) {
            return 2; // [1-9]c
        }
        if (maxFreq < 100) {
            return 3; // [1-9][0-9]c
        }
        return 4; // [1-9][0-9][0-9]c
    }
}