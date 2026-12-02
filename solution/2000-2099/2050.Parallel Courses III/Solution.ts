// ============================================================================
// 2050. 并行课程 III - 方法一：拓扑排序 + 动态规划
// 【算法思路】
// 课程先修关系构成有向无环图（DAG），由于任意无依赖课程可并行学习，完成所有课程的最少月份数等于 DAG 上的最长带权路径（关键路径）。
// 设 f[i] 表示完成课程 i 的最早时间：入度为 0 的课程初始化 f[i] = time[i] 并入队；拓扑排序弹出 i 时，对每条有向边 i -> j 转移 f[j] = max(f[j], f[i] + time[j])，入度减为 0 时将 j 入队，最终所有 f[i] 的最大值即为答案。
// 【图示推演】
// 示例：n = 3, relations = [[1,3],[2,3]], time = [3,2,5]
//   初始入度：[0, 0, 2]，队列 [0, 1]，f = [3, 2, 0]
//   弹出 0：更新 f[2] = max(0, 3+5) = 8，indeg[2] -> 1
//   弹出 1：更新 f[2] = max(8, 2+5) = 8，indeg[2] -> 0 入队
//   弹出 2：无后继。最终答案 ans = max(f) = 8。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数。
// 空间复杂度：O(n + m)，用于存储邻接表、入度数组、DP 数组与队列。
// ============================================================================

function minimumTime(n: number, relations: number[][], time: number[]): number {
    const g: number[][] = Array(n)
        .fill(0)
        .map(() => []);
    const indeg: number[] = Array(n).fill(0);
    for (const [a, b] of relations) {
        // 构建有向图并统计各节点入度
        g[a - 1].push(b - 1);
        ++indeg[b - 1];
    }
    const q: number[] = [];
    const f: number[] = Array(n).fill(0);
    let ans: number = 0;
    for (let i = 0; i < n; ++i) {
        if (indeg[i] === 0) {
            // 入度为 0 的课程可同时在 0 时刻开始
            q.push(i);
            f[i] = time[i];
            ans = Math.max(ans, f[i]);
        }
    }
    while (q.length > 0) {
        const i = q.shift()!;
        for (const j of g[i]) {
            // 松弛后继课程的最早完成时间并维护全局最大值
            f[j] = Math.max(f[j], f[i] + time[j]);
            ans = Math.max(ans, f[j]);
            if (--indeg[j] === 0) {
                q.push(j);
            }
        }
    }
    return ans;
}
