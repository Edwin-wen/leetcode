// clang-format off
// ============================================================================
// 3367. 移除边之后的权重最大和 - 方法二：树形 DP + 显式栈
// 【算法思路】
// 当树退化为长度为 n <= 10^5 的链时，递归 DFS 可能导致调用栈溢出。改用显式栈模拟后序遍历，栈帧记录 (节点 u, 父节点 fa, 状态 state)。
// state=0 表示首次进入节点，先压回 (u, fa, 1) 再压入所有子节点；state=1 表示子树已结算完毕，收集孩子边正增量 w + reserve[v] - keep[v] 并降序贪心选取前 k-1 或 k 条，更新 reserve[u] 与 keep[u]。
// 【图示推演】
// 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
// 1. 压入 (0,-1,0) -> 弹出后压入 (0,-1,1), (1,0,0), (2,0,0)
// 2. 展开节点 2 -> 结算叶子 3, 4 后回到 (2,0,1): 增量 [12, 6] -> reserve[2]=12, keep[2]=18
// 3. 结算节点 1 -> reserve[1]=0, keep[1]=0
// 4. 回到 (0,-1,1): s=18, 增量 [4] (边(0,2)增量为 -4 忽略) -> keep[0]=22, reserve[0]=22
// 【复杂度分析】
// 时间复杂度：O(n log n)，所有节点排序增量列表的总开销为 O(n log n)。空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public long maximizeSumOfWeights(int[][] edges, int k) {
        int n = edges.length + 1;
        List<int[]>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int u = e[0], v = e[1], w = e[2];
            g[u].add(new int[] {v, w});
            g[v].add(new int[] {u, w});
        }
        // keep/reserve 分别存不连父边与预留父边时的最大权和
        long[] keep = new long[n];
        long[] reserve = new long[n];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int u = cur[0], fa = cur[1], state = cur[2];
            // 首次入栈压入结算标记 1，再依次压入所有子节点
            if (state == 0) {
                stk.push(new int[] {u, fa, 1});
                for (var e : g[u]) {
                    if (e[0] != fa) {
                        stk.push(new int[] {e[0], u, 0});
                    }
                }
            } else {
                long s = 0;
                List<Long> t = new ArrayList<>();
                for (var e : g[u]) {
                    int v = e[0], w = e[1];
                    if (v == fa) {
                        continue;
                    }
                    s += keep[v];
                    // 计算保留边 (u, v) 的净增量并收集正增量
                    long d = w + reserve[v] - keep[v];
                    if (d > 0) {
                        t.add(d);
                    }
                }
                t.sort(Comparator.reverseOrder());
                for (int i = 0; i < Math.min(t.size(), k - 1); ++i) {
                    s += t.get(i);
                }
                // 贪心取前 k-1 条更新 reserve[u]，可选第 k 条更新 keep[u]
                reserve[u] = s;
                keep[u] = s + (t.size() >= k ? t.get(k - 1) : 0);
            }
        }
        return Math.max(keep[0], reserve[0]);
    }
}
