// clang-format off
// ============================================================================
// 1489. 找到最小生成树里的关键边和伪关键边 - 方法一：Kruskal 算法
//
// 【题目描述】
// 给你一个 n 个点的带权无向连通图，节点编号为 0 到 n-1 ，同时还有一个数组 edges ，其中 edges[i] = [from_i, to_i, weight_i] 表示在 from_i 和 to_i 节点之间有一条带权无向边。最小生成树 (MST) 是给定图中边的一个子集，它连接了所有节点且没有环，而且这些边的权值和最小。
//
// 请你找到给定图中最小生成树的所有关键边和伪关键边。如果从图中删去某条边，会导致最小生成树的权值和增加，那么我们就说它是一条关键边。伪关键边则是可能会出现在某些最小生成树中但不会出现在所有最小生成树中的边。
//
// 请注意，你可以分别以任意顺序返回关键边的下标和伪关键边的下标。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[0,1,1],[1,2,1],[2,3,2],[0,3,2],[0,4,3],[3,4,3],[1,4,6]]
// 输出：[[0,1],[2,3,4,5]]
// 解释：上图描述了给定图。
// 下图是所有的最小生成树。
// [图示见题面]
// 注意到第 0 条边和第 1 条边出现在了所有最小生成树中，所以它们是关键边，我们将这两个下标作为输出的第一个列表。
// 边 2，3，4 和 5 是所有 MST 的剩余边，所以它们是伪关键边。我们将它们作为输出的第二个列表。
//
// 示例 2 ：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[0,1,1],[1,2,1],[2,3,1],[0,3,1]]
// 输出：[[],[0,1,2,3]]
// 解释：可以观察到 4 条边都有相同的权值，任选它们中的 3 条可以形成一棵 MST 。所以 4 条边都是伪关键边。
//
// 提示：
//
// - 2 <= n <= 100
//
// - 1 <= edges.length <= min(200, n * (n - 1) / 2)
//
// - edges[i].length == 3
//
// - 0 <= from_i < to_i < n
//
// - 1 <= weight_i <= 1000
//
// - 所有 (from_i, to_i) 数对都是互不相同的。
//
// 【算法思路】
// 1. 给每条边附带原始下标后按边权升序排序，先用 Kruskal 算法配合并查集求出原图的最小生成树（MST）总权值 v。
// 2. 依次枚举每条边 e = (f, t, w, i) 进行两次 Kruskal 判定：
//    - 判定关键边：跳过边 i 求 MST。若最终连通分量数 > 1（图不连通）或最小生成树权值 k > v，说明缺少边 i 无法得到权值为 v 的 MST，边 i 为关键边。
//    - 判定伪关键边：若边 i 不是关键边，强制先将边 i 加入并查集（初始权值 k = w），再对其余边执行 Kruskal。若最终总权值 k == v，说明边 i 可以出现在某棵 MST 中，为伪关键边。
//
// 【图示推演】
// 原图 MST 权值 v，枚举每条边 i：
//   1) 删边 i 跑 Kruskal -> 不连通 或 权值 > v ?  是 -> 加入关键边 ans[0]
//   2) 否则强选边 i 跑 Kruskal -> 权值 == v ?    是 -> 加入伪关键边 ans[1]
//   3) 否则（强选后权值 > v）                     -> 非 MST 边，忽略
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * alpha(n))，m 为边数，n 为顶点数，每条边至多做两次 Kruskal。
// - 空间复杂度：O(n + m)，用于并查集及边数组。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        for (int i = 0; i < edges.length; ++i) {
            int[] e = edges[i];
            int[] t = new int[4];
            System.arraycopy(e, 0, t, 0, 3);
            t[3] = i;
            edges[i] = t;
        }
        // 保存原始下标并按边权升序排序
        Arrays.sort(edges, Comparator.comparingInt(a -> a[2]));
        int v = 0;
        UnionFind uf = new UnionFind(n);
        for (int[] e : edges) {
            int f = e[0], t = e[1], w = e[2];
            // 求原图最小生成树权值 v
            if (uf.union(f, t)) {
                v += w;
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < 2; ++i) {
            ans.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int f = e[0], t = e[1], w = e[2], i = e[3];
            uf = new UnionFind(n);
            int k = 0;
            for (int[] ne : edges) {
                int x = ne[0], y = ne[1], z = ne[2], j = ne[3];
                if (j != i && uf.union(x, y)) {
                    k += z;
                }
            }
            // 删除边 i 后图不连通或 MST 权值增大，判定为关键边
            if (uf.getN() > 1 || (uf.getN() == 1 && k > v)) {
                ans.get(0).add(i);
                continue;
            }
            uf = new UnionFind(n);
            uf.union(f, t);
            k = w;
            for (int[] ne : edges) {
                int x = ne[0], y = ne[1], z = ne[2], j = ne[3];
                if (j != i && uf.union(x, y)) {
                    k += z;
                }
            }
            // 强制加入边 i 后仍可得到权值 v，判定为伪关键边
            if (k == v) {
                ans.get(1).add(i);
            }
        }
        return ans;
    }
}

class UnionFind {
    private int[] p;
    private int n;

    public UnionFind(int n) {
        p = new int[n];
        this.n = n;
        for (int i = 0; i < n; ++i) {
            p[i] = i;
        }
    }

    public int getN() {
        return n;
    }

    public boolean union(int a, int b) {
        if (find(a) == find(b)) {
            return false;
        }
        p[find(a)] = find(b);
        --n;
        return true;
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }
}