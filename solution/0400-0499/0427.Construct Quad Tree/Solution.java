// clang-format off
// ============================================================================
// 427. 建立四叉树 - 方法一：DFS 分治构建
//
// 【算法思路】
// 定义递归函数 dfs(a, b, c, d) 为左上角 (a, b)、右下角 (c, d) 所围成的正方形子矩阵构造四叉树。
// 扫描该子矩阵是否仅包含同一种值（全 0 或全 1）：若是，则构造叶子节点（isLeaf = true，val 为该颜色）直接返回。
// 否则说明区域内同时存在 0 和 1，创建非叶节点并将子矩阵沿行中点 (a+c)/2 与列中点 (b+d)/2 均分为四块，递归构造 topLeft、topRight、bottomLeft 和 bottomRight 四个子节点。
//
// 【图示推演】
// 对区域 [a..c, b..d] 令 mr = (a+c)/2, mc = (b+d)/2：
//   +---------------+---------------+
//   | topLeft       | topRight      |
//   | (a,b)..(mr,mc)| (a,mc+1)..(mr,d)|
//   +---------------+---------------+
//   | bottomLeft    | bottomRight   |
//   | (mr+1,b)..(c,mc)| (mr+1,mc+1)..(c,d)|
//   +---------------+---------------+
//
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)，四叉树最多有 log n 层，每层所有子块总面积之和为 n^2。
// 空间复杂度：O(log n)，递归栈最大深度为 log n（不计返回四叉树本身占用的 O(n^2) 节点空间）。
// ============================================================================
// clang-format on

/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;


    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node
bottomRight) { this.val = val; this.isLeaf = isLeaf; this.topLeft = topLeft; this.topRight =
topRight; this.bottomLeft = bottomLeft; this.bottomRight = bottomRight;
    }
};
*/

class Solution {
    public Node construct(int[][] grid) {
        return dfs(0, 0, grid.length - 1, grid[0].length - 1, grid);
    }

    private Node dfs(int a, int b, int c, int d, int[][] grid) {
        // 遍历当前子矩阵统计是否存在 0 和 1
        int zero = 0, one = 0;
        for (int i = a; i <= c; ++i) {
            for (int j = b; j <= d; ++j) {
                if (grid[i][j] == 0) {
                    zero = 1;
                } else {
                    one = 1;
                }
            }
        }
        // zero + one == 1 表示块内数值全同，构成叶子节点
        boolean isLeaf = zero + one == 1;
        boolean val = isLeaf && one == 1;
        Node node = new Node(val, isLeaf);
        if (isLeaf) {
            return node;
        }
        // 数值混合时将矩阵划分为四个等大子块并递归构造子节点
        node.topLeft = dfs(a, b, (a + c) / 2, (b + d) / 2, grid);
        node.topRight = dfs(a, (b + d) / 2 + 1, (a + c) / 2, d, grid);
        node.bottomLeft = dfs((a + c) / 2 + 1, b, c, (b + d) / 2, grid);
        node.bottomRight = dfs((a + c) / 2 + 1, (b + d) / 2 + 1, c, d, grid);
        return node;
    }
}