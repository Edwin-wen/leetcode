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