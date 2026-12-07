// clang-format off
// ============================================================================
// 427. 建立四叉树 - 方法一：DFS 分治构建
//
// 【题目描述】
// 给你一个 n * n 矩阵 grid ，矩阵由若干 0 和 1 组成。请你用四叉树表示该矩阵 grid 。
//
// 你需要返回能表示矩阵 grid 的 四叉树 的根结点。
//
// 四叉树数据结构中，每个内部节点只有四个子节点。此外，每个节点都有两个属性：
//
// - val：储存叶子结点所代表的区域的值。1 对应 True，0 对应 False。注意，当 isLeaf 为 False 时，你可以把 True 或者 False 赋值给节点，两种值都会被判题机制 接受 。
//
// - isLeaf: 当这个节点是一个叶子结点时为 True，如果它有 4 个子节点则为 False 。
//
// class Node {
// public boolean val;
// public boolean isLeaf;
// public Node topLeft;
// public Node topRight;
// public Node bottomLeft;
// public Node bottomRight;
// }
//
// 我们可以按以下步骤为二维区域构建四叉树：
//
// - 如果当前网格的值相同（即，全为 0 或者全为 1），将 isLeaf 设为 True ，将 val 设为网格相应的值，并将四个子节点都设为 Null 然后停止。
//
// - 如果当前网格的值不同，将 isLeaf 设为 False， 将 val 设为任意值，然后如下图所示，将当前网格划分为四个子网格。
//
// - 使用适当的子网格递归每个子节点。
//
// [图示见题面]
//
// 如果你想了解更多关于四叉树的内容，可以参考 百科 。
//
// 四叉树格式：
//
// 你不需要阅读本节来解决这个问题。只有当你想了解输出格式时才会这样做。输出为使用层序遍历后四叉树的序列化形式，其中 null 表示路径终止符，其下面不存在节点。
//
// 它与二叉树的序列化非常相似。唯一的区别是节点以列表形式表示 [isLeaf, val] 。
//
// 如果 isLeaf 或者 val 的值为 True ，则表示它在列表 [isLeaf, val] 中的值为 1 ；如果 isLeaf 或者 val 的值为 False ，则表示值为 0 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[0,1],[1,0]]
// 输出：[[0,1],[1,0],[1,1],[1,1],[1,0]]
// 解释：此示例的解释如下：
// 请注意，在下面四叉树的图示中，0 表示 false，1 表示 True 。
// [图示见题面]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,1,1,1,1],[1,1,1,1,1,1,1,1],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0]]
// 输出：[[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
// 解释：网格中的所有值都不相同。我们将网格划分为四个子网格。
// topLeft，bottomLeft 和 bottomRight 均具有相同的值。
// topRight 具有不同的值，因此我们将其再分为 4 个子网格，这样每个子网格都具有相同的值。
// 解释如下图所示：
// [图示见题面]
//
// 提示：
//
// - n == grid.length == grid[i].length
//
// - n == 2^x 其中 0 <= x <= 6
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
public:
    bool val;
    bool isLeaf;
    Node* topLeft;
    Node* topRight;
    Node* bottomLeft;
    Node* bottomRight;

    Node() {
        val = false;
        isLeaf = false;
        topLeft = NULL;
        topRight = NULL;
        bottomLeft = NULL;
        bottomRight = NULL;
    }

    Node(bool _val, bool _isLeaf) {
        val = _val;
        isLeaf = _isLeaf;
        topLeft = NULL;
        topRight = NULL;
        bottomLeft = NULL;
        bottomRight = NULL;
    }

    Node(bool _val, bool _isLeaf, Node* _topLeft, Node* _topRight, Node* _bottomLeft, Node* _bottomRight) {
        val = _val;
        isLeaf = _isLeaf;
        topLeft = _topLeft;
        topRight = _topRight;
        bottomLeft = _bottomLeft;
        bottomRight = _bottomRight;
    }
};
*/

class Solution {
public:
    Node* construct(vector<vector<int>>& grid) {
        return dfs(0, 0, grid.size() - 1, grid[0].size() - 1, grid);
    }

    Node* dfs(int a, int b, int c, int d, vector<vector<int>>& grid) {
        // 检查当前子矩形 [a..c, b..d] 内是否同时出现 0 和 1
        int zero = 0, one = 0;
        for (int i = a; i <= c; ++i) {
            for (int j = b; j <= d; ++j) {
                if (grid[i][j])
                    one = 1;
                else
                    zero = 1;
            }
        }
        // 仅存在单一值时 zero + one == 1，直接返回叶子节点
        bool isLeaf = zero + one == 1;
        bool val = isLeaf && one;
        Node* node = new Node(val, isLeaf);
        if (isLeaf) return node;
        // 四等分当前矩形区域并递归构建四个象限的子节点
        node->topLeft = dfs(a, b, (a + c) / 2, (b + d) / 2, grid);
        node->topRight = dfs(a, (b + d) / 2 + 1, (a + c) / 2, d, grid);
        node->bottomLeft = dfs((a + c) / 2 + 1, b, c, (b + d) / 2, grid);
        node->bottomRight = dfs((a + c) / 2 + 1, (b + d) / 2 + 1, c, d, grid);
        return node;
    }
};