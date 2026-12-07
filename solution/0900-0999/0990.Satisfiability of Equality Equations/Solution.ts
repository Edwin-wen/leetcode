// ============================================================================
// 990. 等式方程的可满足性 - 方法一：并查集
// 【题目描述】
// 给定一个由表示变量之间关系的字符串方程组成的数组，每个字符串方程 equations[i] 的长度为 4，并采用两种不同的形式之一："a==b" 或 "a!=b"。在这里，a 和 b 是小写字母（不一定不同），表示单字母变量名。
//
// 只有当可以将整数分配给变量名，以便满足所有给定的方程时才返回 true，否则返回 false。
//
// 示例 1：
//
// 输入：["a==b","b!=a"]
// 输出：false
// 解释：如果我们指定，a = 1 且 b = 1，那么可以满足第一个方程，但无法满足第二个方程。没有办法分配变量同时满足这两个方程。
//
// 示例 2：
//
// 输入：["b==a","a==b"]
// 输出：true
// 解释：我们可以指定 a = 1 且 b = 1 以满足满足这两个方程。
//
// 示例 3：
//
// 输入：["a==b","b==c","a==c"]
// 输出：true
//
// 示例 4：
//
// 输入：["a==b","b!=c","c==a"]
// 输出：false
//
// 示例 5：
//
// 输入：["c==c","b==d","x!=z"]
// 输出：true
//
// 提示：
//
// - 1 <= equations.length <= 500
//
// - equations[i].length == 4
//
// - equations[i][0] 和 equations[i][3] 是小写字母
//
// - equations[i][1] 要么是 '='，要么是 '!'
//
// - equations[i][2] 是 '='
//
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
