// clang-format off
// ============================================================================
// 3873. 添加一个点后可激活的最大点数 - 方法一：并查集
//
// 【算法思路】
// 激活沿相同 x 坐标或相同 y 坐标传播，因此所有能互相激活的点构成一个连通分量。我们可以把每个点的 x 坐标和 y 坐标看作图中的节点，点 (x, y) 相当于在节点 x 与节点 y 之间连一条边。
// 为防止 x 坐标与 y 坐标的数值冲突，将所有 y 坐标统一加上偏移量 m = 3e9 后再放入哈希并查集（支持动态开点、路径压缩与按秩合并）。
// 合并完所有点后，统计每个连通分量包含的原始点数。新添加的一个点 (x0, y0) 最多能同时连接两个不同的连通分量，因此最大激活点数等于最大的两个连通分量点数之和再加 1（新点本身）。
//
// 【图示推演】
// 示例: points = [[2,2], [1,1], [3,3]]
//   并查集合并 (x, y + 3e9):
//     分量 A: {x=1, y=1+m} -> 点数 = 1
//     分量 B: {x=2, y=2+m} -> 点数 = 1
//     分量 C: {x=3, y=3+m} -> 点数 = 1
//   最大的两个分量大小 mx1 = 1, mx2 = 1
//   添加点 (1, 2) 可桥接分量 A 与分量 B -> 总激活点数 = 1 + 1 + 1 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n * alpha(n))，其中 n 为点的数量，alpha 为反阿克曼函数。
// 空间复杂度：O(n)，并查集与连通分量计数表最多存储 O(n) 个坐标节点。
// ============================================================================
// clang-format on

class UnionFind {
    Map<Long, Long> p = new HashMap<>();
    Map<Long, Integer> size = new HashMap<>();

    long find(long x) {
        if (!p.containsKey(x)) {
            p.put(x, x);
            size.put(x, 1);
        }
        if (p.get(x) != x) {
            p.put(x, find(p.get(x)));
        }
        return p.get(x);
    }

    boolean union(long a, long b) {
        long pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }

        int sa = size.get(pa), sb = size.get(pb);
        if (sa > sb) {
            p.put(pb, pa);
            size.put(pa, sa + sb);
        } else {
            p.put(pa, pb);
            size.put(pb, sa + sb);
        }
        return true;
    }
}

class Solution {
    public int maxActivated(int[][] points) {
        UnionFind uf = new UnionFind();
        long m = (long) 3e9;

        for (int[] p : points) {
            // 将 y 坐标平移 3e9 防冲突，合并点对应的 x 与 y 节点
            uf.union(p[0], p[1] + m);
        }

        Map<Long, Integer> cnt = new HashMap<>();
        for (int[] p : points) {
            // 按根节点统计各连通分量包含的点数
            cnt.merge(uf.find(p[0]), 1, Integer::sum);
        }

        int mx1 = 0, mx2 = 0;
        for (int x : cnt.values()) {
            // 维护最大的两个连通分量大小 mx1 和 mx2
            if (mx1 < x) {
                mx2 = mx1;
                mx1 = x;
            } else if (mx2 < x) {
                mx2 = x;
            }
        }

        // 新点最多连接两个分量，返回 mx1 + mx2 + 1
        return mx1 + mx2 + 1;
    }
}
