// clang-format off
// ============================================================================
// 2858. 可以到达每一个节点的最少边反转次数 - 方法一：换根 DP（树形 DP）
//
// 【算法思路】
// 将有向边 x -> y 建为双向带权边：(x -> y, 权 +1) 表示正向边，(y -> x, 权 -1) 表示反向边。
// 第一次 DFS 以 0 为根，统计所有从父向子方向权为 -1 的边数，即得根 0 的答案 ans[0]。
// 第二次 DFS 进行换根：当根从 i 移动到相邻节点 j（边权为 k）时，仅边 (i, j) 的方向需求反转：
// 若原为正向边 (k = +1) 则换根后需多反转 1 次；若原为反向边 (k = -1) 则少反转 1 次，统一为 ans[j] = ans[i] + k。
//
// 【图示推演】
// 以 n = 4, edges = [[2,0], [2,1], [1,3]] 为例：
//   第一次 DFS (根 0): 0<-2(-1), 2->1(+1), 1->3(+1) -> 仅 1 条逆边，ans[0] = 1
//   第二次换根 DFS：
//     0 -> 2 (k=-1): ans[2] = 1 + (-1) = 0
//     2 -> 1 (k=+1): ans[1] = 0 + 1 = 1
//     1 -> 3 (k=+1): ans[3] = 1 + 1 = 2 => 返回 [1, 1, 0, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 各遍历所有节点与边一次。
// 空间复杂度：O(n)，用于存储邻接表与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<int[]>[] g;
    private int[] ans;

    public int[] minEdgeReversals(int n, int[][] edges) {
        ans = new int[n];
        g = new List[n];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (var e : edges) {
            int x = e[0], y = e[1];
            // 建双向带权边：正向 +1，反向 -1
            g[x].add(new int[] {y, 1});
            g[y].add(new int[] {x, -1});
        }
        dfs(0, -1);
        dfs2(0, -1);
        return ans;
    }

    private void dfs(int i, int fa) {
        for (var ne : g[i]) {
            int j = ne[0], k = ne[1];
            if (j != fa) {
                // 第一次 DFS 统计以 0 为根所需的逆边数量 ans[0]
                ans[0] += k < 0 ? 1 : 0;
                dfs(j, i);
            }
        }
    }

    private void dfs2(int i, int fa) {
        for (var ne : g[i]) {
            int j = ne[0], k = ne[1];
            if (j != fa) {
                // 第二次换根 DFS：按公式 ans[j] = ans[i] + k 递推
                ans[j] = ans[i] + k;
                dfs2(j, i);
            }
        }
    }
}
