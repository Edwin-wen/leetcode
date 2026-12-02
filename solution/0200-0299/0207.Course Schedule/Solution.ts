// ============================================================================
// 207. 课程表 - 方法一：拓扑排序（Kahn 算法 / BFS）
//
// 【算法思路】
// 将每门课程视作有向图顶点，先修关系 [a, b] 表示有向边 b -> a（学完 b 才能学 a），并统计每个顶点的入度 indeg[a]。
// 能否修完所有课程等价于有向图是否为有向无环图（DAG）：初始将所有入度为 0 的课程（无先修要求）加入队列。
// 不断出队课程 i，将其后继课程 j 的入度减 1，若某课程入度降为 0 则入队；最终若所有 numCourses 门课都曾出队（即图无环），返回 true。
//
// 【图示推演】
// 例：numCourses = 3, prerequisites = [[1,0], [2,1]]
//   有向图：0 -> 1 -> 2，入度：indeg = [0, 1, 1]
//   初始入队：q = [0]
//   弹出 0 (剩余 2)：1 入度减为 0 -> q = [1]
//   弹出 1 (剩余 1)：2 入度减为 0 -> q = [2]
//   弹出 2 (剩余 0)：队列空，剩余未学课程数为 0，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为课程数，m 为先修关系数，每个点与每条边各访问一次。
// 空间复杂度：O(n + m)，邻接表与入度数组及队列占用空间。
// ============================================================================

function canFinish(numCourses: number, prerequisites: number[][]): boolean {
    const g: number[][] = Array.from({ length: numCourses }, () => []);
    const indeg: number[] = Array(numCourses).fill(0);
    for (const [a, b] of prerequisites) {
        // 建立有向边 b -> a 并累加目标课程入度
        g[b].push(a);
        indeg[a]++;
    }
    const q: number[] = [];
    for (let i = 0; i < numCourses; ++i) {
        // 入度为 0 的课程先加入拓扑队列
        if (indeg[i] === 0) {
            q.push(i);
        }
    }
    for (const i of q) {
        // 按拓扑序依次完成课程并减少后续课程的先修依赖
        --numCourses;
        for (const j of g[i]) {
            if (--indeg[j] === 0) {
                q.push(j);
            }
        }
    }
    return numCourses === 0;
}
