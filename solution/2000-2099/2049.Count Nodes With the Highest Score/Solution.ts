// ============================================================================
// 2049. 统计最高分的节点数目 - 方法一：DFS
// 【算法思路】
// 根据 parents 构建有根树的邻接表。删除节点 i 后，整棵树会被分成若干棵以 i 的子节点为根的子树，以及（若 i 非根节点）节点 i 上方的剩余部分，其大小为 n - sz[i]。
// 通过一次自底向上的 DFS 计算每棵子树大小 cnt：递归累乘各孩子子树大小到 score，若 n - cnt > 0 再乘上 n - cnt，并同步维护全局最高分 mx 及其出现次数 ans。
// 【图示推演】
// 示例：parents = [-1, 2, 0, 2, 0]（n = 5），树结构：0 -> {2, 4}，2 -> {1, 3}
//   节点 1, 3, 4（叶）：上方块大小 5-1 = 4 -> score = 4
//   节点 2（子树大小 3）：孩子 1, 3 各为 1，上方块 5-3 = 2 -> score = 1*1*2 = 2
//   节点 0（子树大小 5）：孩子 2(大小3)、4(大小1) -> score = 3*1 = 3
// 最高分为 4，共有 3 个节点（1、3、4）。
// 【复杂度分析】
// 时间复杂度：O(n)，建图与 DFS 遍历每个节点各一次。
// 空间复杂度：O(n)，用于存储邻接表及递归栈。
// ============================================================================

function countHighestScoreNodes(parents: number[]): number {
    const n = parents.length;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (let i = 1; i < n; i++) {
        // 根据 parents 构建邻接表
        g[parents[i]].push(i);
    }
    let [ans, mx] = [0, 0];
    const dfs = (i: number, fa: number): number => {
        let [cnt, score] = [1, 1];
        for (const j of g[i]) {
            if (j !== fa) {
                // 递归统计各孩子子树大小并累乘到分数
                const t = dfs(j, i);
                cnt += t;
                score *= t;
            }
        }
        // 乘上节点上方剩余连通块大小 n - cnt
        if (n - cnt) {
            score *= n - cnt;
        }
        // 更新最高分 mx 及对应节点数 ans
        if (mx < score) {
            mx = score;
            ans = 1;
        } else if (mx === score) {
            ans++;
        }
        return cnt;
    };
    dfs(0, -1);
    return ans;
}
