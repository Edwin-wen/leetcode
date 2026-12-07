// ============================================================================
// 3004. 相同颜色的最大子树 - 方法一：后序 DFS
// 【算法思路】
// 一棵以节点 a 为根的子树所有节点同色，当且仅当 a 的每个子节点 b 的子树本身同色，且 colors[a] == colors[b]。
// 建图后从根节点 0 做后序 DFS：递归汇总每个子树的节点数 size[a] 并判断子树是否同色 ok，若 ok 为真则用 size[a] 更新最大同色子树大小 ans。
// 【图示推演】
// 以 edges = [[0,1],[0,2],[2,3],[2,4]], colors = [1,2,3,3,3] 为例：
//   叶节点 1(色2), 3(色3), 4(色3)：各自同色，size=1 -> ans=1
//   节点 2(色3)：子 3,4 同色且颜色均为 3 -> ok=true, size[2]=3 -> ans=3
//   节点 0(色1)：子 1(色2), 2(色3) 与根不同色 -> ok=false, size[0]=5
// 最终返回 ans = 3。
// 【复杂度分析】
// 时间复杂度 O(n)，每个节点与每条边访问常数次；空间复杂度 O(n)。
// ============================================================================

function maximumSubtreeSize(edges: number[][], colors: number[]): number {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    const size: number[] = Array(n).fill(1);
    let ans = 0;
    const dfs = (a: number, fa: number): boolean => {
        let ok = true;
        for (const b of g[a]) {
            if (b !== fa) {
                // 递归检查子节点子树是否同色，并验证与当前节点颜色一致
                const t = dfs(b, a);
                ok = ok && t && colors[a] === colors[b];
                // 累加子节点子树规模到当前节点
                size[a] += size[b];
            }
        }
        // 仅当整棵子树同色时更新最大子树大小
        if (ok) {
            ans = Math.max(ans, size[a]);
        }
        return ok;
    };
    dfs(0, -1);
    return ans;
}
