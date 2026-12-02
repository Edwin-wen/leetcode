// ============================================================================
// 990. 等式方程的可满足性 - 方法一：并查集
// 【算法思路】
// 等式关系具有自反性、对称性与传递性，构成等价类，适合使用大小为 26 的并查集维护所有小写字母的连通关系。
// 先遍历所有 「==」 方程，将两端字母所在的集合合并；再遍历所有 「!=」 方程，若两端字母已在同一集合中，则存在逻辑矛盾，返回 false，否则返回 true。
// 【图示推演】
// 示例：equations = [「a==b」, 「b!=c」, 「c==a」]
//   第一轮处理 「==」：合并 (a, b) -> {a, b}；合并 (c, a) -> {a, b, c}
//   第二轮处理 「!=」：检查 b!=c -> find(b) == find(c)，发生矛盾
//   返回 false
// 【复杂度分析】
// 时间复杂度：O(n + C * alpha(C))，其中 n 为方程数，C = 26。空间复杂度：O(C)。
// ============================================================================

class UnionFind {
    private parent: number[];

    constructor() {
        this.parent = Array.from({ length: 26 }).map((_, i) => i);
    }

    find(index: number) {
        if (this.parent[index] === index) {
            return index;
        }
        // 路径压缩查找根节点
        this.parent[index] = this.find(this.parent[index]);
        return this.parent[index];
    }

    union(index1: number, index2: number) {
        this.parent[this.find(index1)] = this.find(index2);
    }
}

function equationsPossible(equations: string[]): boolean {
    const uf = new UnionFind();
    for (const [a, s, _, b] of equations) {
        if (s === '=') {
            const index1 = a.charCodeAt(0) - 'a'.charCodeAt(0);
            const index2 = b.charCodeAt(0) - 'a'.charCodeAt(0);
            // 第一轮遍历：合并所有等式两端的变量
            uf.union(index1, index2);
        }
    }
    for (const [a, s, _, b] of equations) {
        if (s === '!') {
            const index1 = a.charCodeAt(0) - 'a'.charCodeAt(0);
            const index2 = b.charCodeAt(0) - 'a'.charCodeAt(0);
            // 第二轮遍历：若不等式两端同根则发生矛盾
            if (uf.find(index1) === uf.find(index2)) {
                return false;
            }
        }
    }
    return true;
}
