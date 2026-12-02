// clang-format off
// ============================================================================
// 1489. 找到最小生成树里的关键边和伪关键边 - 方法一：Kruskal 算法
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