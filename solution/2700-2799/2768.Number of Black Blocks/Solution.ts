// ============================================================================
// 2768. 黑格子的数目 - 方法一：哈希表计数
// 【算法思路】
// 1. 每个 2x2 块可由其左上角坐标 (i, j)（0 <= i < m-1, 0 <= j < n-1）唯一标识。
// 2. 每个黑格子 (x, y) 至多影响 4 个 2x2 块，其左上角分别为 (x, y), (x, y-1), (x-1, y-1), (x-1, y)。
// 3. 遍历所有黑格子，用哈希表 cnt 统计每个受影响块的黑格数，再汇总得到 ans[1..4]，而 ans[0] = (m-1)*(n-1) - |cnt|。
// 【图示推演】
// 例: m=3, n=3, coordinates=[[0,0]]
// 总 2x2 块数 = (3-1)*(3-1) = 4
// 黑格 (0,0) 仅落在合法块 (0,0) 内 -> cnt[(0,0)] = 1
// ans[1]=1, ans[0]=4-1=3 -> 返回 [3, 1, 0, 0, 0]
// 【复杂度分析】
// 时间复杂度：O(l)；空间复杂度：O(l)，其中 l 为黑格子数量。
// ============================================================================

function countBlackBlocks(m: number, n: number, coordinates: number[][]): number[] {
    const cnt: Map<number, number> = new Map();
    const dirs: number[] = [0, 0, -1, -1, 0];
    for (const [x, y] of coordinates) {
        // 枚举包含黑格 (x, y) 的至多 4 个 2x2 块的左上角坐标
        for (let k = 0; k < 4; ++k) {
            const [i, j] = [x + dirs[k], y + dirs[k + 1]];
            // 仅统计在网格合法范围内的 2x2 块，并用一维键 i*n+j 计数
            if (i >= 0 && i < m - 1 && j >= 0 && j < n - 1) {
                const key = i * n + j;
                cnt.set(key, (cnt.get(key) || 0) + 1);
            }
        }
    }
    const ans: number[] = Array(5).fill(0);
    // 先将 ans[0] 初始化为总块数，遍历非空块时同步扣减
    ans[0] = (m - 1) * (n - 1);
    for (const [_, x] of cnt) {
        ++ans[x];
        --ans[0];
    }
    return ans;
}
