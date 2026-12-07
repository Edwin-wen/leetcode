// ============================================================================
// 2925. 在树上执行操作以后得到的最大分数 - 方法一：树形 DP
//
// 【算法思路】
// 树保持健康等价于每条从根到叶的路径上至少保留一个未选节点，其余节点的值均可计入得分。
// 设计 dfs(i, fa) 返回二元组 (子树总和, 子树健康时的最大得分)：叶子节点只能保留自身，返回 (values[i], 0)；非叶节点若保留自身则可取走所有子树全部和 a，若取走自身则每个子树须各自健康得 values[i] + b，取 max(values[i] + b, a) 即可。
//
// 【图示推演】
// 以 edges = [[0,1],[0,2],[0,3],[2,4],[4,5]], values = [5,2,5,2,1,1] 为例：
//   叶节点：dfs(1)=(2,0), dfs(3)=(2,0), dfs(5)=(1,0)
//   节点 4：a=1, b=0 -> (1+1, max(1+0, 1)) = (2, 1)
//   节点 2：a=2, b=1 -> (5+2, max(5+1, 2)) = (7, 6)
//   根节点 0：a=2+7+2=11, b=0+6+0=6 -> max(5+6, 11) = 11
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为树中节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，用于存储邻接表及递归调用栈。
// ============================================================================

function maximumScoreAfterOperations(edges: number[][], values: number[]): number {
    const g: number[][] = Array.from({ length: values.length }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const dfs = (i: number, fa: number): [number, number] => {
        let [a, b] = [0, 0];
        let leaf = true;
        for (const j of g[i]) {
            if (j !== fa) {
                const [aa, bb] = dfs(j, i);
                a += aa;
                b += bb;
                leaf = false;
            }
        }
        if (leaf) {
            // 叶子节点必须保留自身以保证路径和不为 0，最大得分为 0
            return [values[i], 0];
        }
        // 非叶节点比较「选自身+子树各自健康」与「不选自身+全选子树」
        return [values[i] + a, Math.max(values[i] + b, a)];
    };
    // 返回根节点健康时的最大得分
    return dfs(0, -1)[1];
}
