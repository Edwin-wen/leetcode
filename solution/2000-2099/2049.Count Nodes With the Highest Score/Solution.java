// clang-format off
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
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int ans;
    private long mx;
    private int n;

    public int countHighestScoreNodes(int[] parents) {
        n = parents.length;
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int i = 1; i < n; ++i) {
            // 构建有向树邻接表 g
            g[parents[i]].add(i);
        }
        dfs(0, -1);
        return ans;
    }

    private int dfs(int i, int fa) {
        int cnt = 1;
        long score = 1;
        for (int j : g[i]) {
            if (j != fa) {
                // 递归计算各子树大小并累乘到 score
                int t = dfs(j, i);
                cnt += t;
                score *= t;
            }
        }
        // 若存在父节点方向的剩余连通块，累乘 n - cnt
        if (n - cnt > 0) {
            score *= n - cnt;
        }
        // 更新最高分 mx 及其节点计数 ans
        if (mx < score) {
            mx = score;
            ans = 1;
        } else if (mx == score) {
            ++ans;
        }
        return cnt;
    }
}
