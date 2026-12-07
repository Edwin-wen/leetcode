// clang-format off
// ============================================================================
// 4085. 找到颜色树的根 - 方法一：按颜色定向
// 【算法思路】
// 将颜色 W、R、B 映射为 0、1、2，则三种合法循环序列统一等价于深度每加 1 颜色编号加 1 (mod 3)。每条边的父子方向由此唯一确定。
// 遍历每个节点 u 统计其邻居颜色分布：若度数 > 3、存在同色邻居、或前驱颜色 (c + 2) % 3（即父节点）多于 1 个则无解；若度数 < 3 且没有父节点颜色的邻居，则 u 即为合法根节点。
// 【图示推演】
// 颜色映射：W=0, R=1, B=2 (循环 0 -> 1 -> 2 -> 0)
// 节点 3(W=0) 连 1(R=1) 和 2(R=1)：度数 2 < 3，无前驱色 B(2) -> 根为 3
// 节点 1(R=1) 连 3(W=0) 和 4(B=2)：前驱色 W(0) 有 1 个，后继色 B(2) 有 1 个 -> 合法
// 节点 2(R=1) 连 3(W=0) 和 0(B=2)：前驱色 W(0) 有 1 个，后继色 B(2) 有 1 个 -> 合法
// 【复杂度分析】
// 时间复杂度：O(n)，建图和遍历所有节点与邻接边均为线性时间。
// 空间复杂度：O(n)，用于存储树的无向邻接表。
// ============================================================================
// clang-format on

class Solution {
    public int findColoredRoot(int[][] edges, String colors) {
        int n = colors.length();
        int[] d = new int[128];
        d['W'] = 0;
        d['R'] = 1;
        d['B'] = 2;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            g[u].add(v);
            g[v].add(u);
        }
        int ans = -1;
        for (int u = 0; u < n; ++u) {
            List<Integer> vs = g[u];
            // 度数大于 3 无法满足二叉树性质，直接返回 -1
            if (vs.size() > 3) {
                return -1;
            }
            int[] cnt = new int[3];
            for (int v : vs) {
                ++cnt[d[colors.charAt(v)]];
            }
            int c = d[colors.charAt(u)];
            // 不能存在同色邻居，且前驱颜色（父节点）数量不能超过 1
            if (cnt[c] > 0 || cnt[(c + 2) % 3] > 1) {
                return -1;
            }
            // 无前驱颜色邻居且度数小于 3 的节点即为合法根节点
            if (vs.size() < 3 && cnt[(c + 2) % 3] == 0) {
                ans = u;
            }
        }
        return ans;
    }
}
