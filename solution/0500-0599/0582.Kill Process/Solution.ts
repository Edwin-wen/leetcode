// ============================================================================
// 582. 杀掉进程 - 方法一：DFS（邻接表递归遍历）
//
// 【算法思路】
// 根据平行数组 pid 和 ppid 建立有向邻接表 g，其中 g[p] 存放父进程 p 的所有直接子进程。
// 从待杀进程 kill 出发进行深度优先搜索，将访问到的每个节点及其子树全部加入结果列表。
//
// 【图示推演】
//   pid = [1, 3, 10, 5], ppid = [3, 0, 5, 3], kill = 5
//   建图: 0 -> [3],  3 -> [1, 5],  5 -> [10]
//   DFS(5): 收集 5 -> 遍历子进程 10 -> 收集 10 -> 返回 [5, 10]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
// ============================================================================

function killProcess(pid: number[], ppid: number[], kill: number): number[] {
    const g: Map<number, number[]> = new Map();
    // 建立父进程 ID 到子进程数组的有向邻接表
    for (let i = 0; i < pid.length; ++i) {
        if (!g.has(ppid[i])) {
            g.set(ppid[i], []);
        }
        g.get(ppid[i])?.push(pid[i]);
    }
    const ans: number[] = [];
    const dfs = (i: number) => {
        // 记录当前待杀进程编号
        ans.push(i);
        // 递归遍历该进程下的所有子进程
        for (const j of g.get(i) ?? []) {
            dfs(j);
        }
    };
    dfs(kill);
    return ans;
}
