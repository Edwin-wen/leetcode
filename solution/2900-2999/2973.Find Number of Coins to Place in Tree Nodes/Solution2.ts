// ============================================================================
// 2973. 树中每个节点放置的金币数目 - 方法二：显式栈 + 排序
//
// 【算法思路】
// 核心思想与方法一相同：每个子树只需向上传递最小的 2 个和最大的 3 个开销（最多 5 个），即可算出最大三数乘积。
// 为避免树退化为长链时递归深度达到 2*10^4 导致栈溢出，改用显式栈模拟后序遍历，栈帧记录 (节点 a, 父节点 fa, 状态 state)。
// state == 0 时先压入退出标记 (a, fa, 1) 再压入各子节点 (b, a, 0)；state == 1 时子节点结果 sub[b] 均已就绪，合并排序、更新 ans[a] 并截断为最多 5 个元素存入 sub[a]。
//
// 【图示推演】
// 以链 0-1-2 为例，栈操作流程：
//   弹出 (0,-1,0) -> 压入 (0,-1,1), (1,0,0)
//   弹出 (1,0,0)  -> 压入 (1,0,1),  (2,1,0)
//   弹出 (2,1,0)  -> 压入 (2,1,1) -> 弹出 (2,1,1) 计算 sub[2]
//   依次弹出 (1,0,1) 合并 sub[2] -> 弹出 (0,-1,1) 合并 sub[1] 并计算 ans[0]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点入栈出栈常数次，合并截断总开销 O(n log n)。
// 空间复杂度：O(n)，存储邻接表、显式栈与各节点截断后的开销列表 sub。
// ============================================================================

function placedCoins(edges: number[][], cost: number[]): number[] {
    const n = cost.length;
    const ans: number[] = Array(n).fill(1);
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const sub: number[][] = Array(n);
    const stk: number[][] = [[0, -1, 0]];
    while (stk.length) {
        const [a, fa, state] = stk.pop()!;
        // 首次访问压入后序处理帧 state=1，再压入各子节点
        if (state === 0) {
            stk.push([a, fa, 1]);
            for (const b of g[a]) {
                if (b !== fa) {
                    stk.push([b, a, 0]);
                }
            }
        } else {
            const res: number[] = [cost[a]];
            for (const b of g[a]) {
                if (b !== fa) {
                    res.push(...sub[b]);
                }
            }
            res.sort((x, y) => x - y);
            const m = res.length;
            if (m >= 3) {
                // 合并子节点结果并排序，计算最大三数乘积更新 ans[a]
                const x = res[m - 1] * res[m - 2] * res[m - 3];
                const y = res[0] * res[1] * res[m - 1];
                ans[a] = Math.max(0, x, y);
            }
            if (m > 5) {
                // 截断仅保留最小 2 个与最大 3 个开销存入 sub[a]
                sub[a] = [res[0], res[1], res[m - 3], res[m - 2], res[m - 1]];
            } else {
                sub[a] = res;
            }
        }
    }
    return ans;
}
