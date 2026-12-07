// clang-format off
// ============================================================================
// 233. 数字 1 的个数 - 方法一：数位 DP
//
// 【题目描述】
// 给定一个整数 n，计算所有小于等于 n 的非负整数中数字 1 出现的个数。
//
// 示例 1：
//
// 输入：n = 13
// 输出：6
//
// 示例 2：
//
// 输入：n = 0
// 输出：0
//
// 提示：
//
// - 0 <= n <= 10^9
//
// 【算法思路】
// 题目要求统计 [0, n] 内所有整数中数字 「1」 出现的总次数，直接枚举 0..n 会超时。将 n 转为长度为 m 的十进制数字串 s，按从高位到低位的顺序使用数位 DP 记忆化搜索。
// 设计状态 dfs(i, cnt, limit)：表示当前构造到第 i 位、前面已累计填入了 cnt 个 「1」、且当前前缀是否贴合 n 的上界（limit）。若 i >= m 直接返回 cnt；否则枚举当前位 j ∈ [0, up]（limit 为真时 up = s[i]，否则 up = 9），并向状态 (i+1, cnt+(j==1), limit && j==up) 转移累加结果。
//
// 【图示推演】
// 以 n = 13 (s=「13」, m=2) 为例：
//   dfs(0, 0, true): 第 0 位可选 0 或 1
//     ├─ j=0 (limit=false) -> dfs(1, 0, false): 第 1 位选 0..9
//     │     其中 j=1 贡献 1 个「1」，其余贡献 0 => 共 1
//     └─ j=1 (limit=true)  -> dfs(1, 1, true): 第 1 位受限可选 0..3
//           j=0 -> 1, j=1 -> 2, j=2 -> 1, j=3 -> 1 => 共 5
//   总计 = 1 + 5 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(m^2 * D)，其中 m = O(log10 n) 为位数、D = 10 为十进制基数，状态数 O(m^2) 每个枚举 D 个数字。
// 空间复杂度：O(m^2)，用于存储记忆化表格 f[m][m] 及递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private char[] s;
    private Integer[][] f;

    public int countDigitOne(int n) {
        s = String.valueOf(n).toCharArray();
        m = s.length;
        f = new Integer[m][m];
        return dfs(0, 0, true);
    }

    private int dfs(int i, int cnt, boolean limit) {
        // 搜索完所有数位后，返回已累计的「1」的数目 cnt
        if (i >= m) {
            return cnt;
        }
        // 未受上界约束的状态可以直接命中记忆化缓存
        if (!limit && f[i][cnt] != null) {
            return f[i][cnt];
        }
        int up = limit ? s[i] - '0' : 9;
        int ans = 0;
        for (int j = 0; j <= up; ++j) {
            // 向下一位转移：若当前填 1 则 cnt+1，且仅当贴界并选了上限 up 时保持 limit
            ans += dfs(i + 1, cnt + (j == 1 ? 1 : 0), limit && j == up);
        }
        if (!limit) {
            f[i][cnt] = ans;
        }
        return ans;
    }
}
