// ============================================================================
// 3004. 相同颜色的最大子树 - 方法二：显式栈迭代后序遍历
// 【算法思路】
// 当树退化为长度为 50000 的链时，递归 DFS 可能触发栈溢出，因此使用显式栈模拟后序遍历。
// 栈中元素为 (节点 a, 父节点 fa, 状态 state)：state = 0 表示首次访问，先压入离开标记 (a, fa, 1) 再压入所有子节点；state = 1 表示子节点均已处理完毕，汇总子树大小与同色标记 ok[a] 并更新答案。
// 【图示推演】
// 显式栈后序模拟过程：
//   弹出 (a, fa, 0) -> 压入 (a, fa, 1)，再依次压入各子节点 (b, a, 0)
//   子节点全部弹出并计算完 size[b] 与 ok[b] 后，弹出 (a, fa, 1)
//   汇总 size[a] += size[b]，检验 colors[a] == colors[b] && ok[b]，若全同色则更新 ans。
// 【复杂度分析】
// 时间复杂度 O(n)，每个节点入栈出栈两次；空间复杂度 O(n)，避免系统递归栈溢出。
// ============================================================================

function maximumSubtreeSize(edges: number[][], colors: number[]): number {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const size: number[] = Array(n).fill(1);
    const ok: boolean[] = Array(n).fill(false);
    let ans = 0;
    const stk: number[][] = [[0, -1, 0]];
    while (stk.length) {
        const [a, fa, state] = stk.pop()!;
        // 首次进入节点：先压入离开标记，再压入所有子节点
        if (state === 0) {
            stk.push([a, fa, 1]);
            for (const b of g[a]) {
                if (b !== fa) {
                    stk.push([b, a, 0]);
                }
            }
        } else {
            // 离开节点时汇总各子节点规模并判断整棵子树是否同色
            let good = true;
            for (const b of g[a]) {
                if (b !== fa) {
                    good = good && colors[a] === colors[b] && ok[b];
                    size[a] += size[b];
                }
            }
            // 仅当整棵子树同色时更新答案
            if (good) {
                ans = Math.max(ans, size[a]);
            }
            ok[a] = good;
        }
    }
    return ans;
}
