// ============================================================================
// 1483. 树节点的第 K 个祖先 - 方法一：动态规划 + 倍增
//
// 【算法思路】
// 1. 预处理倍增表 p[i][j] 表示节点 i 向上跳 2^j 步到达的祖先（不存在则为 -1）。由于 n <= 5 * 10^4 < 2^16，取 18 层足够覆盖整棵树。
// 2. 初始化 p[i][0] = parent[i]，随后按层递推：若 p[i][j-1] != -1，则 p[i][j] = p[p[i][j-1]][j-1]（先跳 2^(j-1) 步，再跳 2^(j-1) 步）。
// 3. 查询 getKthAncestor(node, k) 时，将 k 按二进制拆分：若第 i 位为 1，则令 node = p[node][i]；若中途跳到 -1 则提前终止并返回 -1。
//
// 【图示推演】
// 示例：链 0 <- 1 <- 2 <- 3 <- 4 <- 5，查询 getKthAncestor(5, 3)
//   倍增表：p[5][0]=4, p[5][1]=3, p[3][0]=2
//   k = 3 = (11)_2 = 2^1 + 2^0：
//     i=1 (bit=1): node = p[5][1] = 3
//     i=0 (bit=1): node = p[3][0] = 2
//   返回 2
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n log n)，单次查询 O(log n)。
// - 空间复杂度：O(n log n)，用于存储倍增表 p。
// ============================================================================

class TreeAncestor {
    private p: number[][];

    constructor(n: number, parent: number[]) {
        const p = new Array(n).fill(0).map(() => new Array(18).fill(-1));
        for (let i = 0; i < n; ++i) {
            // 初始化向上 2^0 步的直接父节点
            p[i][0] = parent[i];
        }
        for (let j = 1; j < 18; ++j) {
            for (let i = 0; i < n; ++i) {
                if (p[i][j - 1] === -1) {
                    continue;
                }
                // 倍增转移计算向上 2^j 步的祖先
                p[i][j] = p[p[i][j - 1]][j - 1];
            }
        }
        this.p = p;
    }

    getKthAncestor(node: number, k: number): number {
        for (let i = 17; i >= 0; --i) {
            // 按 k 的二进制表示逐位向上跳跃
            if (((k >> i) & 1) === 1) {
                node = this.p[node][i];
                if (node === -1) {
                    break;
                }
            }
        }
        return node;
    }
}

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * var obj = new TreeAncestor(n, parent)
 * var param_1 = obj.getKthAncestor(node,k)
 */
