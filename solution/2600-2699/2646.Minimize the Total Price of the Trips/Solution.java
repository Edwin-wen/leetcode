// clang-format off
// ============================================================================
// 2646. 最小化旅行的价格总和 - 方法一：树形 DP
// 【算法思路】
// 树上任意两点间路径唯一。先对每次旅行 [start, end] 做一次 DFS，记录所有旅行累计经过每个节点 i 的次数 cnt[i]（不在目标路径上的分支回溯时减回）。
// 随后问题转化为树上打家劫舍：每个节点 i 原价总贡献为 a = cnt[i] * price[i]，减半后为 b = a / 2，且相邻节点不能同时减半。
// 以 0 为根执行树形 DP dfs2(i, fa) 返回 (不减半最小总价, 减半最小总价)：不减半时子节点可任选较优值，减半时子节点只能选不减半，最终取根的 min(a, b)。
// 【图示推演】
// 树 0-1-2, 1-3，price=[2,2,10,6]，trips=[[0,3],[2,1],[2,3]]：
//   统计路径经过次数: cnt = [1, 3, 2, 2]
//   各点 (原价, 半价): 0:(2,1), 1:(6,3), 2:(20,10), 3:(12,6)
//   树形 DP (以 0 为根): 节点 1 选原价(6)，其邻居 0,2,3 全选半价(1+10+6) -> 总价 23
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m 为旅行次数，n 为树节点数。
// 空间复杂度：O(n)，用于邻接表、频次数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private List<Integer>[] g;
    private int[] price;
    private int[] cnt;

    public int minimumTotalPrice(int n, int[][] edges, int[] price, int[][] trips) {
        this.price = price;
        cnt = new int[n];
        g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (var e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        for (var t : trips) {
            int start = t[0], end = t[1];
            dfs(start, -1, end);
        }
        int[] ans = dfs2(0, -1);
        return Math.min(ans[0], ans[1]);
    }

    // DFS 搜索 start 到 end 的路径并累加节点访问次数
    private boolean dfs(int i, int fa, int k) {
        ++cnt[i];
        if (i == k) {
            return true;
        }
        boolean ok = false;
        for (int j : g[i]) {
            if (j != fa) {
                ok = dfs(j, i, k);
                if (ok) {
                    break;
                }
            }
        }
        if (!ok) {
            // 非目标路径分支回溯撤销计数
            --cnt[i];
        }
        return ok;
    }

    private int[] dfs2(int i, int fa) {
        int a = cnt[i] * price[i];
        int b = a >> 1;
        for (int j : g[i]) {
            if (j != fa) {
                var t = dfs2(j, i);
                // 树形 DP 合并子树：当前不减半取 min，当前减半只能取子节点不减半
                a += Math.min(t[0], t[1]);
                b += t[0];
            }
        }
        return new int[] {a, b};
    }
}