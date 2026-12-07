// clang-format off
// ============================================================================
// 2508. 添加边使所有节点度数都为偶数 - 方法一：分类讨论
// 【题目描述】
// 给你一个有 n 个节点的 无向 图，节点编号为 1 到 n 。再给你整数 n 和一个二维整数数组 edges ，其中 edges[i] = [a_i, b_i] 表示节点 a_i 和 b_i 之间有一条边。图不一定连通。
//
// 你可以给图中添加 至多 两条额外的边（也可以一条边都不添加），使得图中没有重边也没有自环。
//
// 如果添加额外的边后，可以使得图中所有点的度数都是偶数，返回 true ，否则返回 false 。
//
// 点的度数是连接一个点的边的数目。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[1,2],[2,3],[3,4],[4,2],[1,4],[2,5]]
// 输出：true
// 解释：上图展示了添加一条边的合法方案。
// 最终图中每个节点都连接偶数条边。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[1,2],[3,4]]
// 输出：true
// 解释：上图展示了添加两条边的合法方案。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[1,2],[1,3],[1,4]]
// 输出：false
// 解释：无法添加至多 2 条边得到一个符合要求的图。
//
// 提示：
//
// - 3 <= n <= 10^5
//
// - 2 <= edges.length <= 10^5
//
// - edges[i].length == 2
//
// - 1 <= a_i, b_i <= n
//
// - a_i != b_i
//
// - 图中不会有重边
//
// 【算法思路】
// 根据握手引理，无向图中奇数度节点的数量必为偶数。每添加一条边至多改变两个节点的度数奇偶性，因此至多添加两条边时，奇数度节点列表 vs 的长度只能为 0、2 或 4。
// 先用邻接集合建图并收集所有奇数度节点 vs：
// 1. |vs| == 0：无需加边，直接返回 true。
// 2. |vs| == 2（记为 a, b）：若 a 与 b 未直接相连，直接连边 (a, b)；否则枚举第三个节点 c，若 c 与 a、b 均未相连，则连两条边 (a, c) 和 (b, c)（c 的度数加 2 仍为偶数）。
// 3. |vs| == 4（记为 a, b, c, d）：枚举三种两两配对方式 (a,b)+(c,d)、(a,c)+(b,d)、(a,d)+(b,c)，只要存在一种配对的两条边均不在原图中即可。
// 【图示推演】
// 以 n = 4, edges = [[1,2],[3,4]] 为例：
//   各点度数：deg[1]=1, deg[2]=1, deg[3]=1, deg[4]=1 -> vs = [1, 2, 3, 4]
//   |vs| == 4，检查三种配对：
//   ├─ (1,2) 与 (3,4)：均已存在，不可行
//   └─ (1,3) 与 (2,4)：均不存在，加这两条边后所有点度数变为 2 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(n + m)，建图与遍历均为线性；空间复杂度：O(n + m)，存储邻接集合。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPossible(int n, List<List<Integer>> edges) {
        // 用邻接哈希集合存储无向图，便于 O(1) 判断两点是否相连
        Set<Integer>[] g = new Set[n + 1];
        Arrays.setAll(g, k -> new HashSet<>());
        for (var e : edges) {
            int a = e.get(0), b = e.get(1);
            g[a].add(b);
            g[b].add(a);
        }
        List<Integer> vs = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            // 收集所有度数为奇数的节点
            if (g[i].size() % 2 == 1) {
                vs.add(i);
            }
        }
        if (vs.size() == 0) {
            return true;
        }
        if (vs.size() == 2) {
            int a = vs.get(0), b = vs.get(1);
            // 2 个奇数度节点若未相连，直接连一条边即可
            if (!g[a].contains(b)) {
                return true;
            }
            for (int c = 1; c <= n; ++c) {
                // 否则寻找与 a、b 均无连边的第三点 c 作为中转
                if (a != c && b != c && !g[a].contains(c) && !g[c].contains(b)) {
                    return true;
                }
            }
            return false;
        }
        if (vs.size() == 4) {
            int a = vs.get(0), b = vs.get(1), c = vs.get(2), d = vs.get(3);
            // 4 个奇数度节点时，枚举三种两两配对方案
            if (!g[a].contains(b) && !g[c].contains(d)) {
                return true;
            }
            if (!g[a].contains(c) && !g[b].contains(d)) {
                return true;
            }
            if (!g[a].contains(d) && !g[b].contains(c)) {
                return true;
            }
            return false;
        }
        return false;
    }
}