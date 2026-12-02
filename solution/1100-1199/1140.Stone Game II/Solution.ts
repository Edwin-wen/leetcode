// ============================================================================
// 1140. 石子游戏 II - 方法一：前缀和 + 记忆化搜索
// 【算法思路】
// 先预处理前缀和数组 s，则从下标 i 到末尾剩余石子总数为 s[n] - s[i]。
// 定义 dfs(i, m) 表示从第 i 堆开始、当前参数 M = m 时，先手玩家能获得的最大石子数：若 2m >= n - i，可直接拿完剩余全部 s[n] - s[i]；否则枚举拿取堆数 x ∈ [1, 2m]，当前玩家收益为 (s[n] - s[i]) - dfs(i + x, max(m, x))，取最大值并记忆化。
// 【图示推演】
// 示例：piles = [2, 7, 9, 4, 4]，前缀和 s = [0, 2, 9, 18, 22, 26]
// dfs(0, 1): 枚举 x=1 -> 26 - dfs(1, 1); 枚举 x=2 -> 26 - dfs(2, 2)
//   x=2 时 2*2 >= 5-2，对手 dfs(2,2) 拿走全部 17 -> Alice 得 26-17=9
//   x=1 时对手 dfs(1,1) 最优拿 16 -> Alice 得 26-16=10 -> 返回 10
// 【复杂度分析】
// 时间复杂度：O(n^3)，状态数 O(n^2)，每个状态最多枚举 O(n) 个 x。
// 空间复杂度：O(n^2)，用于记忆化数组 f 与递归栈。
// ============================================================================

function stoneGameII(piles: number[]): number {
    const n = piles.length;
    const f = Array.from({ length: n }, _ => new Array(n + 1).fill(0));
    const s = new Array(n + 1).fill(0);
    for (let i = 0; i < n; ++i) {
        // 预处理前缀和数组 s
        s[i + 1] = s[i] + piles[i];
    }
    const dfs = (i: number, m: number) => {
        // 若 2m >= 剩余堆数，直接取走剩余全部石子
        if (m * 2 >= n - i) {
            return s[n] - s[i];
        }
        if (f[i][m]) {
            return f[i][m];
        }
        let res = 0;
        for (let x = 1; x <= m * 2; ++x) {
            // 枚举 x，用后缀和减去对手最优解更新最大值
            res = Math.max(res, s[n] - s[i] - dfs(i + x, Math.max(m, x)));
        }
        return (f[i][m] = res);
    };
    return dfs(0, 1);
}
