// clang-format off
// ============================================================================
// 788. 旋转数字 - 方法二：数位 DP
// 【算法思路】
// 好数要求每一位只能取自 {0,1,8,2,5,6,9} 且至少包含一个 {2,5,6,9}，条件仅与数位组成有关，适合用记忆化搜索实现数位 DP。
// 将 n 转为十进制字符串 s，定义 dfs(i, ok, limit)：i 为当前填到的数位下标，ok 表示前面是否已出现过 2/5/6/9，limit 表示是否受 n 的上界约束。
// 枚举当前位 j ∈ [0, up]：若 j ∈ {0,1,8} 则保持 ok 不变；若 j ∈ {2,5,6,9} 则将 ok 置为 1；非法数字直接跳过。仅对非受限状态 (!limit) 进行记忆化。
// 【图示推演】
// 以 n = 12 (s = 「12」) 为例，从 dfs(0, 0, true) 出发：
//   i=0 (up=1): 选 j=0 (limit=false) -> i=1 可选 0..9 中合法的 7 个数，其中 {2,5,6,9} 使 ok=1 -> 贡献 4
//   i=0 (up=1): 选 j=1 (limit=true)  -> i=1 (up=2) 可选 0,1,2，仅 j=2 使 ok=1 -> 贡献 1
//   合计 4 + 1 = 5（好数为 2, 5, 6, 9, 12）。
// 【复杂度分析】
// 时间复杂度：O(D * log n)，其中 D = 10 为十进制基数，状态数为 O(log n)。
// 空间复杂度：O(log n)，用于记忆化数组和递归栈。
// ============================================================================
// clang-format on

class Solution {
    private char[] s;
    private Integer[][] f;

    public int rotatedDigits(int n) {
        s = String.valueOf(n).toCharArray();
        f = new Integer[s.length][2];
        return dfs(0, 0, true);
    }

    private int dfs(int i, int ok, boolean limit) {
        if (i >= s.length) {
            return ok;
        }
        // 非上界受限状态直接复用记忆化数组 f[i][ok]
        if (!limit && f[i][ok] != null) {
            return f[i][ok];
        }
        // 计算当前位允许填入的最大数字 up
        int up = limit ? s[i] - '0' : 9;
        int ans = 0;
        for (int j = 0; j <= up; ++j) {
            if (j == 0 || j == 1 || j == 8) {
                ans += dfs(i + 1, ok, limit && j == up);
            } else if (j == 2 || j == 5 || j == 6 || j == 9) {
                // 选择 2/5/6/9 时将好数标记 ok 更新为 1
                ans += dfs(i + 1, 1, limit && j == up);
            }
        }
        if (!limit) {
            f[i][ok] = ans;
        }
        return ans;
    }
}
