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

class UnionFind {
    p: Map<number, number> = new Map();
    size: Map<number, number> = new Map();

    find(x: number): number {
        if (!this.p.has(x)) {
            this.p.set(x, x);
            this.size.set(x, 1);
        }
        if (this.p.get(x)! !== x) {
            this.p.set(x, this.find(this.p.get(x)!));
        }
        return this.p.get(x)!;
    }

    union(a: number, b: number): boolean {
        const pa = this.find(a);
        const pb = this.find(b);
        if (pa === pb) return false;

        const sa = this.size.get(pa)!;
        const sb = this.size.get(pb)!;

        if (sa > sb) {
            this.p.set(pb, pa);
            this.size.set(pa, sa + sb);
        } else {
            this.p.set(pa, pb);
            this.size.set(pb, sa + sb);
        }
        return true;
    }
}

function maxActivated(points: number[][]): number {
    const uf = new UnionFind();
    const m = 3e9;

    for (const [x, y] of points) {
        // 将 y 平移 3e9 避免与 x 冲突，合并 x 与 y+m
        uf.union(x, y + m);
    }

    const cnt = new Map<number, number>();
    for (const [x] of points) {
        // 统计每个连通分量包含的原始点数
        const root = uf.find(x);
        cnt.set(root, (cnt.get(root) ?? 0) + 1);
    }

    let mx1 = 0,
        mx2 = 0;
    for (const x of cnt.values()) {
        // 维护点数最大的两个连通分量 mx1 与 mx2
        if (mx1 < x) {
            mx2 = mx1;
            mx1 = x;
        } else if (mx2 < x) {
            mx2 = x;
        }
    }

    // 新点最多桥接两个最大分量，加上新点本身
    return mx1 + mx2 + 1;
}
