// ============================================================================
// 956. 最高的广告牌 - 方法一：记忆化搜索
// 【算法思路】
// 每根钢筋有 3 种选择：丢弃、焊到较高支架、焊到较低支架。定义 dfs(i, j) 表示从第 i 根钢筋开始考虑、当前左右支架高度差为 j 时，后续能额外获得的最大公共高度。
// 边界条件：当 i == n 时，若 j == 0 返回 0，否则返回负无穷表示无效。转移时对第 i 根钢筋取三种决策的最大值：不选 dfs(i+1, j)、加到高边 dfs(i+1, j + rods[i])、加到低边 dfs(i+1, |j - rods[i]|) + min(j, rods[i])（公共高度增加 min(j, rods[i])）。
// 【图示推演】
// 例：rods = [1, 2, 3, 6]
// 0(1) 加高边 -> j=1；1(2) 加高边 -> j=3；2(3) 加高边 -> j=6
// 3(6) 加低边 -> 新差值 |6-6|=0，公共高度 +min(6,6)=6
// 最终 dfs(0, 0) 返回最大公共高度 6。
// 【复杂度分析】
// 时间复杂度：O(n * S)，n 为钢筋数、S 为钢筋总长度。空间复杂度：O(n * S)。
// ============================================================================

function tallestBillboard(rods: number[]): number {
    const s = rods.reduce((a, b) => a + b, 0);
    const n = rods.length;
    const f = new Array(n).fill(0).map(() => new Array(s + 1).fill(-1));
    const dfs = (i: number, j: number): number => {
        if (i >= n) {
            // 边界条件：仅差值为 0 时合法
            return j === 0 ? 0 : -(1 << 30);
        }
        if (f[i][j] !== -1) {
            return f[i][j];
        }
        // 不选当前钢筋或加到较高一侧
        let ans = Math.max(dfs(i + 1, j), dfs(i + 1, j + rods[i]));
        // 加到较低一侧，公共高度增加 min(j, rods[i])
        ans = Math.max(ans, dfs(i + 1, Math.abs(j - rods[i])) + Math.min(j, rods[i]));
        return (f[i][j] = ans);
    };
    return dfs(0, 0);
}
