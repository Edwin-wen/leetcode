// clang-format off
// ============================================================================
// 2467. 树上最大得分和路径 - 方法二：两次显式栈迭代遍历
// 【算法思路】
// 为避免链状树导致递归深度达到 O(n) 引发栈溢出，改用显式栈进行两次迭代遍历。
// 第一次用显式栈从根节点 0 遍历整棵树，记录每个节点的父节点 parent[j] = i；随后从 bob 沿 parent 一路回溯到 0，直接写入 Bob 的到达时间 ts[x] = t。
// 第二次用显式栈模拟 Alice 从 0 出发的前序遍历，按 t 与 ts[i] 的大小关系累加得分，遇到叶子节点（仅与父节点相连）时更新答案。
// 【图示推演】
// 阶段一: 显式栈从 0 出发构建 parent 数组
// 阶段二: 从 bob 沿 parent 链回溯至 0，写入 ts[x] = 0, 1, 2, ...
// 阶段三: 显式栈 walk 存放状态 (节点 i, 父节点 fa, 时刻 t, 得分 v)
//   弹出 (i, fa, t, v) -> 比较 t 与 ts[i] 更新 v
//   若 i 为叶子 -> ans = max(ans, v); 否则将子节点入栈
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为节点数，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n)，邻接表、父节点数组、时间数组及显式栈空间均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = edges.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[n];
        seen[0] = true;
        Deque<Integer> stk = new ArrayDeque<>();
        stk.push(0);
        while (!stk.isEmpty()) {
            int i = stk.pop();
            for (int j : g[i]) {
                if (!seen[j]) {
                    seen[j] = true;
                    // 显式栈遍历建树，记录各节点的父节点
                    parent[j] = i;
                    stk.push(j);
                }
            }
        }
        int[] ts = new int[n];
        Arrays.fill(ts, n);
        // 从 bob 沿父节点走到 0，依次写入 Bob 到达时间
        for (int x = bob, t = 0; x != -1; x = parent[x], ++t) {
            ts[x] = t;
        }
        int ans = Integer.MIN_VALUE;
        Deque<int[]> walk = new ArrayDeque<>();
        walk.push(new int[] {0, -1, 0, 0});
        while (!walk.isEmpty()) {
            int[] f = walk.pop();
            int i = f[0], fa = f[1], t = f[2], v = f[3];
            // 根据到达时间先后计算 Alice 在当前节点的得分
            if (t == ts[i]) {
                v += amount[i] >> 1;
            } else if (t < ts[i]) {
                v += amount[i];
            }
            // 遇到叶子节点时更新全局最大得分
            if (g[i].size() == 1 && g[i].get(0) == fa) {
                ans = Math.max(ans, v);
                continue;
            }
            for (int j : g[i]) {
                if (j != fa) {
                    walk.push(new int[] {j, i, t + 1, v});
                }
            }
        }
        return ans;
    }
}
