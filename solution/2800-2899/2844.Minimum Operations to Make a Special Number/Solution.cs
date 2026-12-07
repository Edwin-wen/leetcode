// ============================================================================
// 2844. 生成特殊数字的最少操作 - 方法一：记忆化搜索
//
// 【算法思路】
// 能被 25 整除等价于最终留下的数字模 25 余数为 0（全部删除视为 0，余数也为 0）。
// 定义记忆化搜索 dfs(i, k)：处理到第 i 位且当前已保留前缀模 25 的余数为 k 时，使剩余部分合法所需的最少删除次数。
// 边界 i == n 时，若 k == 0 返回 0，否则返回 n（表示不合法）。
// 转移有两种选择：删除第 i 位（dfs(i+1, k) + 1）或保留第 i 位（dfs(i+1, (k*10 + num[i]) % 25)），取最小值。
//
// 【图示推演】
// 以 num = 「2245047」 为例：
//   保留 2,2,4,5,0 -> 余数依次 2 -> 22 -> 24 -> 20 -> 0
//   删除末尾 4, 7（操作数 +2），最终 i=7, k=0 -> 返回 0
//   总删除次数为 2（得到 「22450」，可被 25 整除）
//
// 【复杂度分析】
// 时间复杂度：O(25 * n)，共有 n × 25 个状态，每个状态 O(1) 转移。
// 空间复杂度：O(25 * n)，用于存储记忆化数组与递归栈。
// ============================================================================

public class Solution {
    private int[,] memo;
    private string num;
    private int n;

    public int MinimumOperations(string num) {
        this.num = num;
        n = num.Length;
        memo = new int[n, 25];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 25; j++) {
                memo[i, j] = -1;
            }
        }

        return Dfs(0, 0);
    }

    private int Dfs(int i, int k) {
        if (i == n) {
            // 遍历完所有位后，仅余数为 0 合法，否则返回 n
            return k == 0 ? 0 : n;
        }

        if (memo[i, k] != -1) {
            return memo[i, k];
        }

        // delete current digit
        // 选择删除当前位，操作次数 +1
        int res = Dfs(i + 1, k) + 1;

        // keep current digit
        int digit = num[i] - '0';
        int nk = (k * 10 + digit) % 25;
        // 选择保留当前位，更新模 25 余数并取较小值
        res = Math.Min(res, Dfs(i + 1, nk));

        memo[i, k] = res;
        return res;
    }
}