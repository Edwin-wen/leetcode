// clang-format off
// ============================================================================
// 2477. 到达首都的最少油耗 - 方法二：贪心 + 显式栈后序遍历
// 【算法思路】
// 与方法一贪心思想相同：子树 b 的 t 名代表沿边 (b, a) 向上汇合所需最少油耗为 ceil(t / seats)。
// 为防止链状树导致 O(n) 递归深度栈溢出，使用显式栈模拟后序遍历：状态 0 表示首次进入节点，先压入状态 1 的离开标记再压入所有子节点；状态 1 表示子节点已全部处理完毕，此时汇总各子节点人数 t 并累加边油耗。
// 【图示推演】
// 显式栈状态转移 (节点 a, 父节点 fa, 状态 state):
//   state=0 (进入): 压入 (a, fa, 1)，再将所有子节点 b 压入 (b, a, 0)
//   state=1 (离开): 子节点 sz[b] 均已计算完毕
//                   ans += ceil(sz[b] / seats), sz[a] += sz[b]
// 遍历结束后 ans 即为到达首都 0 的最少总油耗。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为城市数，每个节点恰好入栈、出栈两次。
// 空间复杂度：O(n)，邻接表、子树人数数组与显式栈共占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public long minimumFuelCost(int[][] roads, int seats) {
        int n = roads.length + 1;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : roads) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        long ans = 0;
        int[] sz = new int[n];
        Arrays.fill(sz, 1);
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int a = cur[0], fa = cur[1], state = cur[2];
            // 进入节点时压入离开标记并压入未访问子节点
            if (state == 0) {
                stk.push(new int[] {a, fa, 1});
                for (int b : g[a]) {
                    if (b != fa) {
                        stk.push(new int[] {b, a, 0});
                    }
                }
            } else {
                for (int b : g[a]) {
                    if (b != fa) {
                        int t = sz[b];
                        // 离开节点时累加各子节点向上移动的最少油耗
                        ans += (t + seats - 1) / seats;
                        // 汇总各子节点子树人数
                        sz[a] += t;
                    }
                }
            }
        }
        return ans;
    }
}
