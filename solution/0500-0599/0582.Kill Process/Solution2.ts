// ============================================================================
// 582. 杀掉进程 - 方法二：显式栈（迭代先序遍历）
//
// 【算法思路】
// 先由 pid 与 ppid 构建父到子的邻接表 g[p]。当进程链很长时深搜可能触发递归栈溢出，故改用显式栈迭代遍历。
// 每次从栈顶弹出进程 i 记入答案，并将其子进程列表按逆序压入栈中，以模拟先序遍历收集全部后代。
//
// 【图示推演】
//   g = {0:[3], 3:[1,5], 5:[10]}, kill = 3:
//   stk=[3] -> 弹出 3, 逆序压 5,1 -> stk=[5,1]
//   弹出 1 -> stk=[5] -> 弹出 5, 压 10 -> stk=[10] -> 弹出 10 -> [3,1,5,10]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为进程总数。
// ============================================================================

function killProcess(pid: number[], ppid: number[], kill: number): number[] {
    const g: Map<number, number[]> = new Map();
    // 统计每个父进程的所有直接子进程
    for (let i = 0; i < pid.length; ++i) {
        if (!g.has(ppid[i])) {
            g.set(ppid[i], []);
        }
        g.get(ppid[i])!.push(pid[i]);
    }
    const ans: number[] = [];
    const stk: number[] = [kill];
    // 显式栈循环弹出当前进程并记入结果
    while (stk.length) {
        const i = stk.pop()!;
        ans.push(i);
        const children = g.get(i) ?? [];
        // 逆序把子节点压入栈中等待处理
        for (let k = children.length - 1; k >= 0; --k) {
            stk.push(children[k]);
        }
    }
    return ans;
}
