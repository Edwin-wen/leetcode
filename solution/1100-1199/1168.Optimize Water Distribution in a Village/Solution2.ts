// ============================================================================
// 1168. 水资源分配优化 - 方法二：Kruskal 算法（按秩合并并查集）
// 【算法思路】
// 与方法一相同，引入虚拟水源节点 0 并将其到各房子的建井边加入边集，按边权升序排序后执行 Kruskal 最小生成树算法。
// 本方法将并查集封装为支持路径压缩与按大小合并的 UnionFind 类，由 union 返回是否发生有效合并，使主循环逻辑更清晰。
// 【图示推演】
// 以 n = 3, wells = [1, 2, 2], pipes = [[1,2,1],[2,3,1]] 为例：
//   边集排序后依次尝试 uf.union(a, b)：
//   (0,1,1) -> true, ans=1; (1,2,1) -> true, ans=2; (2,3,1) -> true, ans=3
//   成功合并 n=3 条边后全部连通，返回 3。
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n))；空间复杂度：O(m + n)。
// ============================================================================

class UnionFind {
    private p: number[];
    private size: number[];

    constructor(n: number) {
        this.p = Array(n)
            .fill(0)
            .map((_, i) => i);
        this.size = Array(n).fill(1);
    }

    find(x: number): number {
        if (this.p[x] !== x) {
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    union(a: number, b: number): boolean {
        const pa = this.find(a);
        const pb = this.find(b);
        if (pa === pb) {
            return false;
        }
        // 按大小合并连通分量
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
        return true;
    }
}

function minCostToSupplyWater(n: number, wells: number[], pipes: number[][]): number {
    for (let i = 0; i < n; ++i) {
        // 添加虚拟节点 0 到各房子的建井边
        pipes.push([0, i + 1, wells[i]]);
    }
    pipes.sort((a, b) => a[2] - b[2]);
    const uf = new UnionFind(n + 1);
    let ans = 0;
    for (const [a, b, c] of pipes) {
        // 合并成功时累加费用，累计 n 条边后结束
        if (uf.union(a, b)) {
            ans += c;
            if (--n === 0) {
                break;
            }
        }
    }
    return ans;
}
