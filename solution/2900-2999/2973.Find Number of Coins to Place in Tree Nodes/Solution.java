// clang-format off
// ============================================================================
// 2973. 树中每个节点放置的金币数目 - 方法一：DFS + 排序
//
// 【算法思路】
// 子树节点数 < 3 时放 1 枚金币；否则需在子树中选 3 个不同节点使开销乘积最大（若为负则放 0）。
// 三个数的最大乘积只可能来自「最大的 3 个数」或「最小的 2 个数（可能为负）与最大的 1 个数」。
// 因此 DFS 后序合并当前节点与各子节点返回的列表，排序后若长度 >= 3 则计算最大乘积更新 ans[a]，随后仅保留前 2 个最小值和后 3 个最大值（最多 5 个）向上返回。
//
// 【图示推演】
// 以 edges = [[0,1],[0,2],[0,3]], cost = [1, -5, -4, 6] 为例：
//   叶节点 1([-5]), 2([-4]), 3([6]) 子树大小均 < 3 -> ans[1]=ans[2]=ans[3]=1
//   根节点 0 合并得 [-5, -4, 1, 6] (m=4 >= 3)：
//     最大三数积：6 * 1 * (-4) = -24
//     两小一大积：(-5) * (-4) * 6 = 120 -> ans[0] = max(0, -24, 120) = 120
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点最多向父节点上传 5 个值，所有节点合并与排序总开销 O(n log n)。
// 空间复杂度：O(n)，存储邻接表与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] cost;
    private List<Integer>[] g;
    private long[] ans;

    public long[] placedCoins(int[][] edges, int[] cost) {
        int n = cost.length;
        this.cost = cost;
        ans = new long[n];
        g = new List[n];
        Arrays.fill(ans, 1);
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            g[a].add(b);
            g[b].add(a);
        }
        dfs(0, -1);
        return ans;
    }

    private List<Integer> dfs(int a, int fa) {
        List<Integer> res = new ArrayList<>();
        res.add(cost[a]);
        for (int b : g[a]) {
            if (b != fa) {
                // 后序递归合并各子树返回的开销极值
                res.addAll(dfs(b, a));
            }
        }
        Collections.sort(res);
        int m = res.size();
        if (m >= 3) {
            // 分别计算最大三数积与最小两数乘最大数之积，负数取 0
            long x = (long) res.get(m - 1) * res.get(m - 2) * res.get(m - 3);
            long y = (long) res.get(0) * res.get(1) * res.get(m - 1);
            ans[a] = Math.max(0, Math.max(x, y));
        }
        if (m >= 5) {
            // 截断仅保留最小 2 个与最大 3 个开销向上传递
            res = List.of(res.get(0), res.get(1), res.get(m - 3), res.get(m - 2), res.get(m - 1));
        }
        return res;
    }
}
