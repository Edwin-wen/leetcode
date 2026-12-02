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

public class Solution {
    private List<int>[] g;
    private int ans;
    private long mx;
    private int n;

    public int CountHighestScoreNodes(int[] parents) {
        n = parents.Length;
        g = new List<int>[n];
        for (int i = 0; i < n; ++i) {
            g[i] = new List<int>();
        }
        for (int i = 1; i < n; ++i) {
            // 构建父节点指向子节点的邻接表
            g[parents[i]].Add(i);
        }

        Dfs(0, -1);
        return ans;
    }

    private int Dfs(int i, int fa) {
        int cnt = 1;
        long score = 1;

        foreach (int j in g[i]) {
            if (j != fa) {
                // 递归获取子树大小并累乘至 score
                int t = Dfs(j, i);
                cnt += t;
                score *= t;
            }
        }

        // 非根节点还需乘上删除后上方剩余连通块大小 n - cnt
        if (n - cnt > 0) {
            score *= n - cnt;
        }

        // 更新全局最高分 mx 及对应节点计数 ans
        if (mx < score) {
            mx = score;
            ans = 1;
        } else if (mx == score) {
            ++ans;
        }

        return cnt;
    }
}
