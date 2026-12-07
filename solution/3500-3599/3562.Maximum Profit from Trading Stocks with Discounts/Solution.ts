// ============================================================================
// 3562. 折扣价交易股票的最大利润 - 方法一：树形动态规划
// 【算法思路】
// 公司层级构成以 1 为根的有向树，折扣仅取决于直属上司是否购买股票，且总预算不超过 budget，适合树形背包 DP。
// 定义 dfs(u) 返回二维数组 f[j][pre]，表示在以 u 为根的子树中、总预算不超过 j、且 u 的直属上司购买状态为 pre (0 未买，1 已买) 时的最大利润。
// 先用背包数组 nxt[j][pre] 依次合并所有子节点 v 的 DP 结果 fv（按预算 j 倒序枚举分配给子树 v 的预算 jv）；再决策节点 u 自身：不买时利润为 nxt[j][0]，购买时花费 cost = floor(present[u-1] / (pre + 1))、利润为 nxt[j - cost][1] + (future[u-1] - cost)，取两者较大值。最终答案为 dfs(1)[budget][0]。
// 【图示推演】
// 以 n = 2, present = [1, 2], future = [4, 3], hierarchy = [[1, 2]], budget = 3 为例：
// 1. 叶子节点 2：pre=0 时买需费 2 赚 1；pre=1 时半价买需费 1 赚 2 -> f2[1][1] = 2
// 2. 根节点 1 合并子树 2 得 nxt = f2；对于 pre=0, j=3：
//    不买 1：nxt[3][0] = 1；买 1 (cost=1, 赚 3)：nxt[3-1][1] + 3 = 2 + 3 = 5
// 3. 取较大值 dfs(1)[3][0] = 5
// 【复杂度分析】
// 时间复杂度：O(n * budget^2)，树上每个节点合并子节点背包耗时 O(budget^2)。
// 空间复杂度：O(n * budget)，递归栈及每层 DP 数组占用空间。
// ============================================================================

function maxProfit(
    n: number,
    present: number[],
    future: number[],
    hierarchy: number[][],
    budget: number,
): number {
    const g: number[][] = Array.from({ length: n + 1 }, () => []);

    for (const [u, v] of hierarchy) {
        g[u].push(v);
    }

    const dfs = (u: number): number[][] => {
        const nxt: number[][] = Array.from({ length: budget + 1 }, () => [0, 0]);

        for (const v of g[u]) {
            const fv = dfs(v);
            // 树上背包合并：倒序枚举预算 j 并分配 jv 给子树 v
            for (let j = budget; j >= 0; j--) {
                for (let jv = 0; jv <= j; jv++) {
                    for (let pre = 0; pre < 2; pre++) {
                        nxt[j][pre] = Math.max(nxt[j][pre], nxt[j - jv][pre] + fv[jv][pre]);
                    }
                }
            }
        }

        const f: number[][] = Array.from({ length: budget + 1 }, () => [0, 0]);
        const price = future[u - 1];

        for (let j = 0; j <= budget; j++) {
            for (let pre = 0; pre < 2; pre++) {
                // 计算当前员工在 pre 状态下的购股成本
                const cost = Math.floor(present[u - 1] / (pre + 1));
                if (j >= cost) {
                    const profitIfBuy = nxt[j - cost][1] + (price - cost);
                    // 比较不买 u 与买 u 时的最大利润
                    f[j][pre] = Math.max(nxt[j][0], profitIfBuy);
                } else {
                    f[j][pre] = nxt[j][0];
                }
            }
        }

        return f;
    };

    return dfs(1)[budget][0];
}
