// ============================================================================
// 2312. 卖木头块 - 方法一：记忆化搜索
// 【算法思路】
// 先将 prices 中的 (h, w, p) 存入二维表 d[h][w] = p，表示整块高 h 宽 w 的直接售价。
// 设计记忆化函数 dfs(h, w) 返回高 h 宽 w 木块可获得的最大收益，初始值为整块出售价格 d[h][w]。
// 枚举水平切割位置 i ∈ [1, h/2] 与垂直切割位置 i ∈ [1, w/2]（利用对称性减半枚举），取两块子木块收益之和的最大值并缓存。
// 【图示推演】
// m = 3, n = 5, prices = [[1,4,2], [2,2,7], [2,1,3]]
// dfs(3, 5): 尝试横切为 (1,5) + (2,5)
//   dfs(1, 5) -> 竖切为 (1,4)+(1,1) = 2 + 0 = 2
//   dfs(2, 5) -> 竖切为 (2,2)+(2,3) -> (2,2)+(2,2)+(2,1) = 7 + 7 + 3 = 17
// 总收益 = 2 + 17 = 19
// 【复杂度分析】
// 时间复杂度：O(m * n * (m + n) + p)，共 O(mn) 个状态，每个状态枚举 O(m+n) 次切割。
// 空间复杂度：O(m * n)，记忆化数组与价格表均占 O(mn) 空间。
// ============================================================================

function sellingWood(m: number, n: number, prices: number[][]): number {
    const f: number[][] = Array.from({ length: m + 1 }, () => Array(n + 1).fill(-1));
    const d: number[][] = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));
    for (const [h, w, p] of prices) {
        // 记录给定尺寸木块的直接售价
        d[h][w] = p;
    }

    const dfs = (h: number, w: number): number => {
        if (f[h][w] !== -1) {
            return f[h][w];
        }

        let ans = d[h][w];
        for (let i = 1; i <= Math.floor(h / 2); i++) {
            // 枚举水平切分位置并递归计算两块最大收益
            ans = Math.max(ans, dfs(i, w) + dfs(h - i, w));
        }
        for (let i = 1; i <= Math.floor(w / 2); i++) {
            // 枚举垂直切分位置并递归计算两块最大收益
            ans = Math.max(ans, dfs(h, i) + dfs(h, w - i));
        }
        return (f[h][w] = ans);
    };

    return dfs(m, n);
}
