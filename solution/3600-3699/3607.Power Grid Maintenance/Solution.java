// clang-format off
// ============================================================================
// 3607. 电网维护 - 方法一：并查集 + 有序集合
//
// 【题目描述】
// 给你一个整数 c，表示 c 个电站，每个电站有一个唯一标识符 id，从 1 到 c 编号。
//
// 这些电站通过 n 条 双向 电缆互相连接，表示为一个二维数组 connections，其中每个元素 connections[i] = [u_i, v_i] 表示电站 u_i 和电站 v_i 之间的连接。直接或间接连接的电站组成了一个 电网 。
//
// 最初，所有 电站均处于在线（正常运行）状态。
//
// 另给你一个二维数组 queries，其中每个查询属于以下 两种类型之一 ：
//
// -
//
// [1, x]：请求对电站 x 进行维护检查。如果电站 x 在线，则它自行解决检查。如果电站 x 已离线，则检查由与 x 同一 电网 中 编号最小 的在线电站解决。如果该电网中 不存在 任何 在线 电站，则返回 -1。
//
// -
//
// [2, x]：电站 x 离线（即变为非运行状态）。
//
// 返回一个整数数组，表示按照查询中出现的顺序，所有类型为 [1, x] 的查询结果。
//
// 注意：电网的结构是固定的；离线（非运行）的节点仍然属于其所在的电网，且离线操作不会改变电网的连接性。
//
// 示例 1：
//
// 输入： c = 5, connections = [[1,2],[2,3],[3,4],[4,5]], queries = [[1,3],[2,1],[1,1],[2,2],[1,2]]
//
// 输出： [3,2,3]
//
// 解释：
//
// [图示见题面]
//
// - 最初，所有电站 {1, 2, 3, 4, 5} 都在线，并组成一个电网。
//
// - 查询 [1,3]：电站 3 在线，因此维护检查由电站 3 自行解决。
//
// - 查询 [2,1]：电站 1 离线。剩余在线电站为 {2, 3, 4, 5}。
//
// - 查询 [1,1]：电站 1 离线，因此检查由电网中编号最小的在线电站解决，即电站 2。
//
// - 查询 [2,2]：电站 2 离线。剩余在线电站为 {3, 4, 5}。
//
// - 查询 [1,2]：电站 2 离线，因此检查由电网中编号最小的在线电站解决，即电站 3。
//
// 示例 2：
//
// 输入： c = 3, connections = [], queries = [[1,1],[2,1],[1,1]]
//
// 输出： [1,-1]
//
// 解释：
//
// - 没有连接，因此每个电站是一个独立的电网。
//
// - 查询 [1,1]：电站 1 在线，且属于其独立电网，因此维护检查由电站 1 自行解决。
//
// - 查询 [2,1]：电站 1 离线。
//
// - 查询 [1,1]：电站 1 离线，且其电网中没有其他电站，因此结果为 -1。
//
// 提示：
//
// - 1 <= c <= 10^5
//
// - 0 <= n == connections.length <= min(10^5, c * (c - 1) / 2)
//
// - connections[i].length == 2
//
// - 1 <= u_i, v_i <= c
//
// - u_i != v_i
//
// - 1 <= queries.length <= 2 * 10^5
//
// - queries[i].length == 2
//
// - queries[i][0] 为 1 或 2。
//
// - 1 <= queries[i][1] <= c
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
