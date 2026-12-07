// clang-format off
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
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] present;
    private int[] future;
    private int budget;

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        this.present = present;
        this.future = future;
        this.budget = budget;

        g = new ArrayList[n + 1];
        Arrays.setAll(g, k -> new ArrayList<>());

        for (int[] e : hierarchy) {
            g[e[0]].add(e[1]);
        }

        return dfs(1)[budget][0];
    }

    private int[][] dfs(int u) {
        int[][] nxt = new int[budget + 1][2];

        for (int v : g[u]) {
            int[][] fv = dfs(v);
            // 树形背包合并各子节点 v 的利润表 fv 到 nxt
            for (int j = budget; j >= 0; j--) {
                for (int jv = 0; jv <= j; jv++) {
                    for (int pre = 0; pre < 2; pre++) {
                        int val = nxt[j - jv][pre] + fv[jv][pre];
                        if (val > nxt[j][pre]) {
                            nxt[j][pre] = val;
                        }
                    }
                }
            }
        }

        int[][] f = new int[budget + 1][2];
        int price = future[u - 1];

        for (int j = 0; j <= budget; j++) {
            for (int pre = 0; pre < 2; pre++) {
                // 根据上司是否购买计算当前员工 u 的购股费用
                int cost = present[u - 1] / (pre + 1);
                if (j >= cost) {
                    // 综合不买 u 与买 u 两种决策更新 f[j][pre]
                    f[j][pre] = Math.max(nxt[j][0], nxt[j - cost][1] + (price - cost));
                } else {
                    f[j][pre] = nxt[j][0];
                }
            }
        }

        return f;
    }
}
