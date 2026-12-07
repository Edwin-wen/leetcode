// clang-format off
// ============================================================================
// 3313. 查找树中最后标记的节点 - 方法二：求树的直径 + 显式栈
// 【算法思路】
// 树上任意节点的最远点必为树直径的两个端点 a、b 之一。当树退化为链且 n = 10^5 时，递归 DFS 可能触发栈溢出，因此将三次遍历全部改为显式栈迭代实现。
// 三次显式栈遍历依次求出直径端点 a、各点到 a 的距离 dist2 及另一端点 b、各点到 b 的距离 dist3，最后对每个点 i 比较 dist2[i] 与 dist3[i] 取更远端点。
// 【图示推演】
// 显式栈保存 (当前节点 i, 父节点 fa)，避免重复回走
// 遍历 1 (起点 0) -> 最远点 a; 遍历 2 (起点 a) -> dist2 与最远点 b
// 遍历 3 (起点 b) -> dist3; 对每个 i 取 dist2[i] > dist3[i] ? a : b
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历。
// 空间复杂度：O(n)，用于邻接表、距离数组和显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int[] lastMarkedNodes(int[][] edges) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int[] dist1 = new int[n];
        // 三次显式栈遍历依次求得直径端点 a、b 及 dist2、dist3
        dfs(g, 0, dist1);
        int a = maxNode(dist1);

        int[] dist2 = new int[n];
        dfs(g, a, dist2);
        int b = maxNode(dist2);

        int[] dist3 = new int[n];
        dfs(g, b, dist3);

        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 对每个节点 i 取距离更远的直径端点
            ans[i] = dist2[i] > dist3[i] ? a : b;
        }
        return ans;
    }

    private void dfs(List<Integer>[] g, int start, int[] dist) {
        // 使用 ArrayDeque 显式栈迭代遍历树，防止长链栈溢出
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {start, -1});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1];
            for (int j : g[i]) {
                if (j != fa) {
                    dist[j] = dist[i] + 1;
                    stk.push(new int[] {j, i});
                }
            }
        }
    }

    private int maxNode(int[] dist) {
        int mx = 0;
        for (int i = 0; i < dist.length; ++i) {
            if (dist[mx] < dist[i]) {
                mx = i;
            }
        }
        return mx;
    }
}
