// clang-format off
// ============================================================================
// 3316. 从原字符串里进行删除操作的最多次数 - 方法一：动态规划
// 【题目描述】
// 给你一个长度为 n 的字符串 source ，一个字符串 pattern 且它是 source 的 子序列 ，和一个 有序 整数数组 targetIndices ，整数数组中的元素是 [0, n - 1] 中 互不相同 的数字。
//
// 定义一次 操作 为删除 source 中下标在 idx 的一个字符，且需要满足：
//
// - idx 是 targetIndices 中的一个元素。
//
// - 删除字符后，pattern 仍然是 source 的一个 子序列 。
//
// 执行操作后 不会 改变字符在 source 中的下标位置。比方说，如果从 "acb" 中删除 'c' ，下标为 2 的字符仍然是 'b' 。
//
// 请你返回 最多 可以进行多少次删除操作。
//
// 子序列指的是在原字符串里删除若干个（也可以不删除）字符后，不改变顺序地连接剩余字符得到的字符串。
//
// 示例 1：
//
// 输入：source = "abbaa", pattern = "aba", targetIndices = [0,1,2]
//
// 输出：1
//
// 解释：
//
// 不能删除 source[0] ，但我们可以执行以下两个操作之一：
//
// - 删除 source[1] ，source 变为 "a_baa" 。
//
// - 删除 source[2] ，source 变为 "ab_aa" 。
//
// 示例 2：
//
// 输入：source = "bcda", pattern = "d", targetIndices = [0,3]
//
// 输出：2
//
// 解释：
//
// 进行两次操作，删除 source[0] 和 source[3] 。
//
// 示例 3：
//
// 输入：source = "dda", pattern = "dda", targetIndices = [0,1,2]
//
// 输出：0
//
// 解释：
//
// 不能在 source 中删除任何字符。
//
// 示例 4：
//
// 输入：source = "yeyeykyded", pattern = "yeyyd", targetIndices = [0,2,3,4]
//
// 输出：2
//
// 解释：
//
// 进行两次操作，删除 source[2] 和 source[3] 。
//
// 提示：
//
// - 1 <= n == source.length <= 3 * 10^3
//
// - 1 <= pattern.length <= n
//
// - 1 <= targetIndices.length <= n
//
// - targetIndices 是一个升序数组。
//
// - 输入保证 targetIndices 包含的元素在 [0, n - 1] 中且互不相同。
//
// - source 和 pattern 只包含小写英文字母。
//
// - 输入保证 pattern 是 source 的一个子序列。
//
// 【算法思路】
// 定义 f[i][j] 表示在 source 的前 i 个字符中匹配 pattern 的前 j 个字符时，最多可以执行的删除操作次数。初始 f[0][0] = 0，其余非法状态设为负无穷。
// 预处理数组/集合 s 标记下标是否在 targetIndices 中。转移时对 source[i - 1] 有两种决策：跳过（若 i - 1 可删则删除次数加 1，即 f[i - 1][j] + s[i - 1]）；或当 j > 0 且 source[i - 1] == pattern[j - 1] 时用它匹配 pattern[j - 1]（不删，转移自 f[i - 1][j - 1]）。最终答案为 f[m][n]。
// 【图示推演】
// source = 「abbaa」, pattern = 「aba」, targetIndices = [0, 1, 2] -> s = [1, 1, 1, 0, 0]
// i=1('a'): 匹配 pattern[0] -> f[1][1] = f[0][0] = 0 (跳过删去得 f[1][0]=1)
// i=2('b'): 可跳过删去 f[2][1] = 1, 或匹配 f[2][2] = 0
// i=3('b'): 跳过删去 f[3][2] = f[2][2]+1 = 1; i=4('a'): 匹配 f[4][3] = 1 => f[5][3] = 1
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m = len(source)，n = len(pattern)。
// 空间复杂度：O(m * n)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
    public int maxRemovals(String source, String pattern, int[] targetIndices) {
        int m = source.length(), n = pattern.length();
        int[][] f = new int[m + 1][n + 1];
        final int inf = Integer.MAX_VALUE / 2;
        for (var g : f) {
            // 初始化 DP 表为负无穷，仅 f[0][0] = 0
            Arrays.fill(g, -inf);
        }
        f[0][0] = 0;
        int[] s = new int[m];
        for (int i : targetIndices) {
            s[i] = 1;
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                // 跳过 source[i-1]，若在 targetIndices 中则删除数加 1
                f[i][j] = f[i - 1][j] + s[i - 1];
                if (j > 0 && source.charAt(i - 1) == pattern.charAt(j - 1)) {
                    // 若与 pattern[j-1] 相等，尝试匹配并取较大值
                    f[i][j] = Math.max(f[i][j], f[i - 1][j - 1]);
                }
            }
        }
        return f[m][n];
    }
}
