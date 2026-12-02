// ============================================================================
// 403. 青蛙过河 - 方法一：哈希表 + 记忆化搜索
//
// 【算法思路】
// 使用哈希表 pos 将每块石子的坐标映射到其下标，以便 O(1) 判断落点是否存在石子。
// 定义 dfs(i, k) 表示青蛙当前位于第 i 块石子、上一步跳跃距离为 k 时能否跳到终点 stones[n-1]。
// 转移时枚举下一步步长 j ∈ {k - 1, k, k + 1}（要求 j > 0），若 stones[i] + j 存在对应石子则递归探路，并用数组 f[i][k] 记忆化避免重复计算。
//
// 【图示推演】
// 以 stones = [0, 1, 3, 5, 6, 8, 12, 17] 为例：
//   dfs(0, 0) --j=1--> dfs(1, 1) --j=2--> dfs(2, 2)
//     |-- j=1 -> pos[4] 无石子
//     |-- j=2 -> dfs(3, 2) --j=3--> dfs(5, 3) --j=4--> dfs(6, 4) --j=5--> dfs(7, 5) == 终点 (true)
//   若某状态 (i, k) 全部失败，记录 f[i][k] = false 剪枝。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态 (i, k) 至多有 n^2 个，每个状态最多枚举 3 种步长。
// 空间复杂度：O(n^2)，记忆化表 f 占用 O(n^2) 空间，哈希表与递归栈占用 O(n)。
// ============================================================================

function canCross(stones: number[]): boolean {
    const n = stones.length;
    // 用 Map 记录各石子坐标对应的索引
    const pos: Map<number, number> = new Map();
    for (let i = 0; i < n; ++i) {
        pos.set(stones[i], i);
    }
    const f: number[][] = new Array(n).fill(0).map(() => new Array(n).fill(-1));
    const dfs = (i: number, k: number): boolean => {
        if (i === n - 1) {
            return true;
        }
        // 若 f[i][k] 已计算则直接复用缓存结果
        if (f[i][k] !== -1) {
            return f[i][k] === 1;
        }
        // 枚举正向步长 j ∈ [k-1, k+1] 向后继石子跳跃
        for (let j = k - 1; j <= k + 1; ++j) {
            if (j > 0 && pos.has(stones[i] + j)) {
                if (dfs(pos.get(stones[i] + j)!, j)) {
                    f[i][k] = 1;
                    return true;
                }
            }
        }
        f[i][k] = 0;
        return false;
    };
    return dfs(0, 0);
}
