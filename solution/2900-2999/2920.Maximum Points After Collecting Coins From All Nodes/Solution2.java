// clang-format off
// ============================================================================
// 2920. 收集所有金币可获得的最大积分 - 方法二：树形 DP + 显式栈
//
// 【算法思路】
// 为避免链状树导致递归深度达到 n 引发栈溢出，使用显式栈模拟后序遍历：栈中保存三元组 (节点 i, 父节点 fa, 状态 state)。
// 首次弹出 state == 0 时重新压入 (i, fa, 1) 再压入所有子节点；再次弹出 state == 1 时所有子节点的 f[c][0..14] 均已计算完毕，直接自底向上填表 f[i][0..14]，最终返回 f[0][0]。
//
// 【图示推演】
// 以链 0-1-2-3, coins = [10, 10, 3, 3], k = 5 为例，后序出栈顺序 3 -> 2 -> 1 -> 0：
//   节点 3 填表：f[3][0] = max(3-5, 1) = 1, f[3][1] = max(1-5, 0) = 0
//   节点 2 填表：f[2][0] = max(-2 + f[3][0], 1 + f[3][1]) = 1
//   节点 1 填表：f[1][0] = max(5 + f[2][0], 5 + f[2][1]) = 6
//   节点 0 填表：f[0][0] = max(5 + f[1][0], 5 + f[1][1]) = 11
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为节点数，M <= 10^4 为最大金币数。
// 空间复杂度：O(n log M)，用于存储 DP 表 f、邻接表及显式栈。
// ============================================================================
// clang-format on

class Solution {
    public int maximumPoints(int[][] edges, int[] coins, int k) {
        int n = coins.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        int[][] f = new int[n][15];
        Deque<int[]> stk = new ArrayDeque<>();
        stk.push(new int[] {0, -1, 0});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            int i = cur[0], fa = cur[1], state = cur[2];
            if (state == 0) {
                // 首次访问：先压入回溯标记 state=1，再压入子节点实现后序遍历
                stk.push(new int[] {i, fa, 1});
                for (int c : g[i]) {
                    if (c != fa) {
                        stk.push(new int[] {c, i, 0});
                    }
                }
            } else {
                for (int j = 0; j < 15; ++j) {
                    // 方案一与方案二分别累加子节点在位移 j 和 j+1 下的最优值
                    int a = (coins[i] >> j) - k;
                    int b = coins[i] >> (j + 1);
                    for (int c : g[i]) {
                        if (c != fa) {
                            a += f[c][j];
                            if (j < 14) {
                                b += f[c][j + 1];
                            }
                        }
                    }
                    // 取两种收集方案的较大值填入 f[i][j]
                    f[i][j] = Math.max(a, b);
                }
            }
        }
        return f[0][0];
    }
}
