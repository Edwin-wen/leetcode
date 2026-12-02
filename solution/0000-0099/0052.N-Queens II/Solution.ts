// ============================================================================
// 52. N 皇后 II - 方法一：回溯
//
// 【算法思路】
// 本题仅要求统计不同方案的总数，无需构建和保存具体棋盘字符串。
// 沿用按行回溯策略：第 i 行枚举列 j，分别通过 cols[j]、dg[i + j]、udg[i - j + n] 在 O(1) 时间内检查同列与两条对角线是否冲突（+n 偏移保证下标非负）。
// 当搜索深度达到 i == n 时方案计数加一即可。
//
// 【图示推演】
// 以 n = 4 为例的回溯剪枝计数：
// i=0 尝试 j=0: i=1 无合法列 -> 剪枝回溯
// i=0 尝试 j=1: i=1 选 j=3 -> i=2 选 j=0 -> i=3 选 j=2 -> 到达 i=4, ans++ (1)
// i=0 尝试 j=2: 对称得到另一合法解 -> 到达 i=4, ans++ (2)
// i=0 尝试 j=3: i=1 无合法继续路径 -> 剪枝回溯 -> 最终返回 ans = 2
//
// 【复杂度分析】
// 时间复杂度 O(n!)：每行可选列数随深度递减且受对角线剪枝，最坏节点数不超过 n!。
// 空间复杂度 O(n)：递归深度与三个标记数组大小均为 O(n) 级别。
// ============================================================================

function totalNQueens(n: number): number {
    const cols: boolean[] = Array(10).fill(false);
    const dg: boolean[] = Array(20).fill(false);
    const udg: boolean[] = Array(20).fill(false);
    let ans = 0;
    const dfs = (i: number) => {
        // 全部 n 行放置完成，方案计数器递增
        if (i === n) {
            ++ans;
            return;
        }
        for (let j = 0; j < n; ++j) {
            // 映射正反对角线下标（+n 防止 i - j 为负）
            let [a, b] = [i + j, i - j + n];
            if (cols[j] || dg[a] || udg[b]) {
                continue;
            }
            cols[j] = dg[a] = udg[b] = true;
            dfs(i + 1);
            // 回溯阶段恢复列与斜线空闲标记
            cols[j] = dg[a] = udg[b] = false;
        }
    };
    dfs(0);
    return ans;
}
