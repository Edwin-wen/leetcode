// ============================================================================
// 2925. 在树上执行操作以后得到的最大分数 - 方法二：树形 DP + 显式栈
//
// 【算法思路】
// 为避免链状树导致递归栈溢出，使用显式栈存储 (节点 i, 父节点 fa, 状态 state) 模拟后序遍历。
// state == 0 时先压入回溯标记 (i, fa, 1) 再压入所有子节点；state == 1 时子节点结果均已就绪，按与方法一相同的树形 DP 规则写入当前节点的子树总和与健康最大得分，最终返回根节点的健康最大得分。
//
// 【图示推演】
// 以 edges = [[0,1],[0,2],[0,3],[2,4],[4,5]], values = [5,2,5,2,1,1] 为例：
//   显式栈后序结算顺序：叶 1, 3, 5 -> 节点 4 -> 节点 2 -> 根 0
//   结算节点 4：sum=2, best=max(1+0, 1)=1
//   结算节点 2：sum=7, best=max(5+1, 2)=6
//   结算根 0：  sum=16, best=max(5+6, 11)=11 -> 返回 11
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树中节点数，每个节点入栈出栈常数次。
// 空间复杂度：O(n)，用于存储邻接表、DP 数组及显式栈。
// ============================================================================

function maximumScoreAfterOperations(edges: number[][], values: number[]): number {
    const n = values.length;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const sum = Array(n).fill(0);
    const best = Array(n).fill(0);
    const stk: number[][] = [[0, -1, 0]];
    while (stk.length) {
        const [i, fa, state] = stk.pop()!;
        if (state === 0) {
            // 首次访问：先压入回溯标记 state=1，再压入子节点实现后序遍历
            stk.push([i, fa, 1]);
            for (const j of g[i]) {
                if (j !== fa) {
                    stk.push([j, i, 0]);
                }
            }
        } else {
            let a = 0;
            let b = 0;
            let leaf = true;
            for (const j of g[i]) {
                if (j !== fa) {
                    leaf = false;
                    a += sum[j];
                    b += best[j];
                }
            }
            if (leaf) {
                sum[i] = values[i];
                // 叶子节点必须保留自身，健康最大得分为 0
                best[i] = 0;
            } else {
                sum[i] = values[i] + a;
                // 非叶节点比较「选自身+子树各自健康」与「不选自身+全选子树」
                best[i] = Math.max(values[i] + b, a);
            }
        }
    }
    return best[0];
}
