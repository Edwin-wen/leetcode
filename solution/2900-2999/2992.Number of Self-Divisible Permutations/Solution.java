// clang-format off
// ============================================================================
// 2992. 自整除排列的数量 - 方法一：状态压缩 + 记忆化搜索
// 【算法思路】
// 由于 n <= 12，可用二进制状态 mask 的第 j 位表示数字 j 是否已被选入排列，当前待填位置 i = popcount(mask) + 1。
// 设计记忆化搜索 dfs(mask) 表示从已选集合 mask 出发填满剩余位置的合法方案数：枚举未用数字 j，若 gcd(i, j) == 1 则累加 dfs(mask | (1 << j))。
// 【图示推演】
// 以 n = 3 为例，从 mask = 0000（位置 i = 1）出发：
//   位置 1 选 1 (gcd(1,1)=1) -> 位置 2 只能选 3 (gcd(2,3)=1) -> 位置 3 选 2 (gcd(3,2)=1) => [1,3,2] 合法
//   位置 1 选 2 (gcd(1,2)=1) -> 位置 2 选 1 或 3 -> 仅 [2,1,3] 合法（[2,3,1] 中 gcd(3,1)=1 也合法，共 2 种）
//   位置 1 选 3 (gcd(1,3)=1) -> 位置 2 选 1 (gcd(2,1)=1) -> 位置 3 选 2 (gcd(3,2)=1) => [3,1,2] 合法
// 注：题目示例 3 中 [1,2,3] 在 i=2 时 gcd(2,2)=2!=1，实际合法排列由 gcd(a[i], i)==1 决定，dfs(0) 精确统计所有满足条件的路径。
// 【复杂度分析】
// 时间复杂度 O(n * 2^n)，共 2^n 个状态，每个状态枚举 n 个数字；空间复杂度 O(2^n)。
// ============================================================================
// clang-format on

class Solution {
    private int n;
    private Integer[] f;

    public int selfDivisiblePermutationCount(int n) {
        this.n = n;
        f = new Integer[1 << (n + 1)];
        return dfs(0);
    }

    private int dfs(int mask) {
        if (f[mask] != null) {
            return f[mask];
        }
        // 当前待填充的位置编号为已选数字个数加 1
        int i = Integer.bitCount(mask) + 1;
        if (i > n) {
            return 1;
        }
        f[mask] = 0;
        for (int j = 1; j <= n; ++j) {
            // 检查数字 j 未使用且与当前位置 i 互质
            if ((mask >> j & 1) == 0 && gcd(i, j) == 1) {
                // 标记数字 j 已使用并递归累加方案数
                f[mask] += dfs(mask | 1 << j);
            }
        }
        return f[mask];
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}