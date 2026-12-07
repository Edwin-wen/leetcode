// clang-format off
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
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] values;

    public long maximumScoreAfterOperations(int[][] edges, int[] values) {
        int n = values.length;
        g = new List[n];
        this.values = values;
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        // 返回根节点健康时的最大得分
        return dfs(0, -1)[1];
    }

    private long[] dfs(int i, int fa) {
        long a = 0, b = 0;
        boolean leaf = true;
        for (int j : g[i]) {
            if (j != fa) {
                leaf = false;
                var t = dfs(j, i);
                a += t[0];
                // 叶子节点必须保留自身以保证路径和不为 0，最大得分为 0
                b += t[1];
            }
        // 非叶节点比较「选自身+子树各自健康」与「不选自身+全选子树」
        }
        if (leaf) {
            return new long[] {values[i], 0};
        }
        return new long[] {values[i] + a, Math.max(values[i] + b, a)};
    }
}
