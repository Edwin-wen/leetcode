// ============================================================================
// 851. 喧闹和富有 - 方法一：记忆化 DFS
// 【算法思路】
// richer[i] = [a, b] 表示 a 比 b 更有钱，且关系逻辑自洽构成有向无环图（DAG）。构建从穷人 b 指向富人 a 的有向边。
// 对每个人 i 进行记忆化 DFS：先初始化 ans[i] = i，再递归求解所有更富有邻居 j 的答案 ans[j]，取其中 quiet 值最小者更新 ans[i]。
// 记忆化保证每个节点仅被深入计算一次，避免重复遍历共用子图。
//
// 【图示推演】
// richer: 5─>3, 4─>3, 6─>3, 3─>1─>0 (边按「更富─>较穷」表示，建图为反向边 0─>1─>3─>{4,5,6})
// quiet = [3,2,5,4,6,1,7,0]
// dfs(3): 遍历 4(q=6), 5(q=1), 6(q=7), 加上自身 3(q=4) ─> ans[3] = 5
// dfs(1): 复用 ans[3]=5(q=1) < quiet[1]=2 ─> ans[1] = 5
// dfs(0): 复用 ans[1]=5(q=1) < quiet[0]=3 ─> ans[0] = 5
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为人数，m 为 richer 边数，每个点与每条边仅访问一次。
// 空间复杂度：O(n + m)，用于存储邻接表、答案数组及递归栈。
// ============================================================================

function loudAndRich(richer: number[][], quiet: number[]): number[] {
    const n = quiet.length;
    const g: number[][] = new Array(n).fill(0).map(() => []);
    for (const [a, b] of richer) {
        // 建立从 b 指向更有钱的 a 的邻接表
        g[b].push(a);
    }
    const ans: number[] = new Array(n).fill(-1);
    const dfs = (i: number) => {
        // 若已完成计算则直接返回，避免重复 DFS
        if (ans[i] != -1) {
            return ans;
        }
        ans[i] = i;
        for (const j of g[i]) {
            dfs(j);
            // 对比更富邻居的最安静候选人，维护最小 quiet 值下标
            if (quiet[ans[j]] < quiet[ans[i]]) {
                ans[i] = ans[j];
            }
        }
    };
    for (let i = 0; i < n; ++i) {
        dfs(i);
    }
    return ans;
}
