// ============================================================================
// 1444. 切披萨的方案数 - 方法一：二维前缀和 + 记忆化搜索
// 【算法思路】
// 每次只能水平切掉上方一块或垂直切掉左边一块，因此剩余披萨始终是以 (i, j) 为左上角、(m-1, n-1) 为右下角的子矩形。
// 先预处理二维前缀和 s，在 O(1) 内判断任意子矩形是否包含至少一个苹果。
// 定义 dfs(i, j, k) 为将剩余矩形 (i, j) ~ (m-1, n-1) 再切 k 刀的合法方案数：k=0 时判断剩余块有无苹果；k>0 时枚举所有合法的水平切线 x 与垂直切线 y，切掉部分含苹果则累加子问题方案数并记忆化。
// 【图示推演】
// pizza = [「A..」, 「AAA」, 「...」], k = 3 (需切 2 刀)
// dfs(0, 0, 2):
//   水平切 x=1 (上方 「A..」 含苹果) -> dfs(1, 0, 1): 垂直切 y=1, y=2 各得 1 种 -> 共 2 种
//   垂直切 y=1 (左方 「AA.」 含苹果) -> dfs(0, 1, 1): 垂直切 y=2 得 1 种 -> 共 1 种
// 总计 2 + 1 = 3 种方案
// 【复杂度分析】
// 时间复杂度 O(m * n * k * (m + n))，空间复杂度 O(m * n * k)，其中 m、n 为披萨行列数。
// ============================================================================

function ways(pizza: string[], k: number): number {
    const mod = 1e9 + 7;
    const m = pizza.length;
    const n = pizza[0].length;
    const f = new Array(m).fill(0).map(() => new Array(n).fill(0).map(() => new Array(k).fill(-1)));
    const s = new Array(m + 1).fill(0).map(() => new Array(n + 1).fill(0));
    for (let i = 1; i <= m; ++i) {
        for (let j = 1; j <= n; ++j) {
            const x = pizza[i - 1][j - 1] === 'A' ? 1 : 0;
            // 预处理二维前缀和数组 s
            s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + x;
        }
    }
    const dfs = (i: number, j: number, k: number): number => {
        if (f[i][j][k] !== -1) {
            return f[i][j][k];
        }
        if (k === 0) {
            // 剩余 0 刀时判断最后一块披萨是否含有苹果
            return s[m][n] - s[i][n] - s[m][j] + s[i][j] > 0 ? 1 : 0;
        }
        let ans = 0;
        for (let x = i + 1; x < m; ++x) {
            // 枚举水平切线 x，上方切块含苹果则累加方案数
            if (s[x][n] - s[i][n] - s[x][j] + s[i][j] > 0) {
                ans = (ans + dfs(x, j, k - 1)) % mod;
            }
        }
        for (let y = j + 1; y < n; ++y) {
            // 枚举垂直切线 y，左方切块含苹果则累加方案数
            if (s[m][y] - s[i][y] - s[m][j] + s[i][j] > 0) {
                ans = (ans + dfs(i, y, k - 1)) % mod;
            }
        }
        return (f[i][j][k] = ans);
    };
    return dfs(0, 0, k - 1);
}
