// ============================================================================
// 1483. 树节点的第 K 个祖先 - 方法一：动态规划 + 倍增
//
// 【题目描述】
// 给你一棵树，树上有 n 个节点，按从 0 到 n-1 编号。树以父节点数组的形式给出，其中 parent[i] 是节点 i 的父节点。树的根节点是编号为 0 的节点。
//
// 树节点的第 k 个祖先节点是从该节点到根节点路径上的第 k 个节点。
//
// 实现 TreeAncestor 类：
//
// - TreeAncestor（int n， int[] parent） 对树和父数组中的节点数初始化对象。
//
// - getKthAncestor(int node, int k) 返回节点 node 的第 k 个祖先节点。如果不存在这样的祖先节点，返回 -1 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：
// ["TreeAncestor","getKthAncestor","getKthAncestor","getKthAncestor"]
// [[7,[-1,0,0,1,1,2,2]],[3,1],[5,2],[6,3]]
//
// 输出：
// [null,1,0,-1]
//
// 解释：
// TreeAncestor treeAncestor = new TreeAncestor(7, [-1, 0, 0, 1, 1, 2, 2]);
//
// treeAncestor.getKthAncestor(3, 1); // 返回 1 ，它是 3 的父节点
// treeAncestor.getKthAncestor(5, 2); // 返回 0 ，它是 5 的祖父节点
// treeAncestor.getKthAncestor(6, 3); // 返回 -1 因为不存在满足要求的祖先节点
//
// 提示：
//
// - 1 <= k <= n <= 5 * 10^4
//
// - parent[0] == -1 表示编号为 0 的节点是根节点。
//
// - 对于所有的 0 < i < n ，0 <= parent[i] < n 总成立
//
// - 0 <= node < n
//
// - 至多查询 5 * 10^4 次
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

public class TreeAncestor {
    private int[][] p;

    public TreeAncestor(int n, int[] parent) {
        p = new int[n][];
        for (int i = 0; i < n; i++) {
            p[i] = new int[18];
            for (int j = 0; j < 18; j++) {
                p[i][j] = -1;
            }
        }

        for (int i = 0; i < n; ++i) {
            // 初始化第 2^0 个祖先为直接父节点
            p[i][0] = parent[i];
        }

        for (int j = 1; j < 18; ++j) {
            for (int i = 0; i < n; ++i) {
                if (p[i][j - 1] == -1) {
                    continue;
                }
                // 倍增递推计算第 2^j 个祖先
                p[i][j] = p[p[i][j - 1]][j - 1];
            }
        }
    }

    public int GetKthAncestor(int node, int k) {
        for (int i = 17; i >= 0; --i) {
            // 根据 k 的二进制位逐次向上跳跃
            if (((k >> i) & 1) == 1) {
                node = p[node][i];
                if (node == -1) {
                    break;
                }
            }
        }
        return node;
    }
}

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * TreeAncestor obj = new TreeAncestor(n, parent);
 * int param_1 = obj.GetKthAncestor(node,k);
 */
