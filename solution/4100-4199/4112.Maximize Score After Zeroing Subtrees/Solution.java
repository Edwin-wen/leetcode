// clang-format off
// ============================================================================
// 4112. 将子树置零后的最大得分 - 方法一：深度优先搜索
//
// 【算法思路】
// 树形 DP（自底向上 DFS）：若某子树被祖先整棵置零，其内部操作结果均变为 0；若未被置零，其最大得分只由内部决策决定。定义 dfs(i) 为以 i 为根的子树在不被祖先置零时能保留的最大总分。
// 对于叶节点直接返回 score[i]；对于非叶节点，先累加 score[i] 与所有子树的 dfs(j) 得到 tot，并记录所有子树得分的最小值 mn。
// 若 op[i] == 1，必须清零恰好一棵子树，贪心清掉得分最小的，返回 tot - mn；若 op[i] == 0，至多清零一棵，仅当 mn < 0 时清零才更优，返回 tot - min(0, mn)。
//
// 【图示推演】
// 以节点 3 (op=0, score=2) 及其两个叶子节点 6 (score=3) 与 7 (score=-3) 为例：
//         3 (op=0, score=2)
//        ╱ ╲
//     6(3)  7(-3)
//   子树和 tot = 2 + 3 + (-3) = 2，最小子树 mn = -3
//   因 op[3] == 0 且 mn < 0，清零节点 7，dfs(3) = 2 - (-3) = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图与 DFS 遍历每个节点各一次。
// 空间复杂度：O(n)，用于存储邻接表及递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] op;
    private int[] score;

    public int maxScore(int[] parent, int[] op, int[] score) {
        this.op = op;
        this.score = score;
        int n = parent.length;
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        // 根据 parent 数组构建有根树的子节点邻接表
        for (int i = 1; i < n; i++) {
            g[parent[i]].add(i);
        }
        return dfs(0);
    }

    private int dfs(int i) {
        if (g[i].isEmpty()) {
            return score[i];
        }
        int tot = score[i];
        int mn = Integer.MAX_VALUE;
        for (int j : g[i]) {
            // 递归计算各子树最大得分，累加总和并追踪最小值 mn
            int t = dfs(j);
            mn = Math.min(mn, t);
            tot += t;
        }
        // op[i] == 0 时仅当最小子树为负才置零，否则全部保留
        if (op[i] == 0) {
            return tot - Math.min(0, mn);
        }
        // op[i] == 1 时必须置零恰好一棵子树，贪心舍弃最小者
        return tot - mn;
    }
}