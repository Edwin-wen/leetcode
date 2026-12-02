// clang-format off
// ============================================================================
// 1466. 重新规划路线 - 方法三：显式栈
// 【算法思路】
// 当树退化为长度为 50000 的链时，递归 DFS 可能导致调用栈溢出；而每条边的翻转代价在离开父节点时即可直接累加。
// 使用显式栈保存 (当前节点, 父节点) 二元组，从 (0, -1) 出发迭代遍历整棵树，对非父节点的邻点累加边权并压栈。
// 【图示推演】
// 初始栈 stk = [(0, -1)], ans = 0
// 弹出 (0, -1): 邻点 1(权1) 和 4(权0) 入栈, ans = 1
// 弹出 (4, 0): 邻点 5(权1) 入栈, ans = 2; 弹出 (5, 4): 无新邻点
// 弹出 (1, 0) -> 3(权1, ans=3) -> 2(权0, ans=3), 栈空返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
    public int minReorder(int n, int[][] connections) {
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : connections) {
            int a = e[0], b = e[1];
            // 建图：原边权 1，反向边权 0
            g[a].add(new int[] {b, 1});
            g[b].add(new int[] {a, 0});
        }
        int ans = 0;
        Deque<int[]> stk = new ArrayDeque<>();
        // 显式栈从节点 0 出发，父节点记为 -1
        stk.push(new int[] {0, -1});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1];
            for (var e : g[a]) {
                int b = e[0], c = e[1];
                if (b != fa) {
                    // 累加翻转代价并将子节点压栈
                    ans += c;
                    stk.push(new int[] {b, a});
                }
            }
        }
        return ans;
    }
}
