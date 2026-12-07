// clang-format off
// ============================================================================
// 3607. 电网维护 - 方法一：并查集 + 有序集合
//
// 【算法思路】
// 电网拓扑结构固定且只存在电站离线操作，先用并查集将所有直接或间接相连的电站合并到同一连通块。
// 为每个连通块根节点维护一个有序集合 st[root]，初始将 1..c 全部插入各自根节点的有序集合中，表示当前在线的电站编号。
// 处理查询时：若为 [1, x]，x 在集合中则返回 x，否则若集合非空返回最小元素，空则返回 -1；若为 [2, x]，则将 x 从 st[root] 中删除。
//
// 【图示推演】
// 以 c = 5, 全部连通, queries = [[1,3],[2,1],[1,1],[2,2],[1,2]] 为例：
// 初始 st[root] = {1, 2, 3, 4, 5}
// [1,3]: 3 在线 -> 输出 3
// [2,1]: 删除 1 -> st[root] = {2, 3, 4, 5}
// [1,1]: 1 已离线，取最小在线电站 -> 输出 2
// [2,2]: 删除 2 -> st[root] = {3, 4, 5}；[1,2] -> 输出 3
//
// 【复杂度分析】
// 时间复杂度 O((c + n + q) log c)，空间复杂度 O(c)，其中 c 为电站数，n 为电缆数，q 为查询数。
// ============================================================================
// clang-format on

class UnionFind {
    private final int[] p;
    private final int[] size;

    public UnionFind(int n) {
        p = new int[n];
        size = new int[n];
        for (int i = 0; i < n; ++i) {
            p[i] = i;
            size[i] = 1;
        }
    }

    public int find(int x) {
        if (p[x] != x) {
            p[x] = find(p[x]);
        }
        return p[x];
    }

    public boolean union(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }
}

class Solution {
    public int[] processQueries(int c, int[][] connections, int[][] queries) {
        UnionFind uf = new UnionFind(c + 1);
        for (int[] e : connections) {
            // 利用并查集合并所有相连电站，划分独立电网
            uf.union(e[0], e[1]);
        }

        TreeSet<Integer>[] st = new TreeSet[c + 1];
        Arrays.setAll(st, k -> new TreeSet<>());
        for (int i = 1; i <= c; i++) {
            int root = uf.find(i);
            // 将每个初始在线的电站加入其所属电网根节点的 TreeSet
            st[root].add(i);
        }

        List<Integer> ans = new ArrayList<>();
        for (int[] q : queries) {
            int a = q[0], x = q[1];
            int root = uf.find(x);

            if (a == 1) {
                // 电站 x 在线则自行处理，否则取同电网最小在线编号（空则返回 -1）
                if (st[root].contains(x)) {
                    ans.add(x);
                } else if (!st[root].isEmpty()) {
                    ans.add(st[root].first());
                } else {
                    ans.add(-1);
                }
            } else {
                // 离线操作：将电站 x 从对应电网的有序集合中移除
                st[root].remove(x);
            }
        }

        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
