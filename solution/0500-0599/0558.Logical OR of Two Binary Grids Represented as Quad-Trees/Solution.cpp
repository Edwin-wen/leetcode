// clang-format off
// ============================================================================
// 558. 四叉树交集 - 方法一：分治递归 + 叶子短路与合并
//
// 【题目描述】
// 二进制矩阵中的所有元素不是 0 就是 1 。
//
// 给你两个四叉树，quadTree1 和 quadTree2。其中 quadTree1 表示一个 n * n 二进制矩阵，而 quadTree2 表示另一个 n * n 二进制矩阵。
//
// 请你返回一个表示 n * n 二进制矩阵的四叉树，它是 quadTree1 和 quadTree2 所表示的两个二进制矩阵进行 按位逻辑或运算 的结果。
//
// 注意，当 isLeaf 为 False 时，你可以把 True 或者 False 赋值给节点，两种值都会被判题机制 接受 。
//
// 四叉树数据结构中，每个内部节点只有四个子节点。此外，每个节点都有两个属性：
//
// - val：储存叶子结点所代表的区域的值。1 对应 True，0 对应 False；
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
// 如果你想了解更多关于四叉树的内容，可以参考 百科。
//
// 四叉树格式：
//
// 输出为使用层序遍历后四叉树的序列化形式，其中 null 表示路径终止符，其下面不存在节点。
//
// 它与二叉树的序列化非常相似。唯一的区别是节点以列表形式表示 [isLeaf, val] 。
//
// 如果 isLeaf 或者 val 的值为 True ，则表示它在列表 [isLeaf, val] 中的值为 1 ；如果 isLeaf 或者 val 的值为 False ，则表示值为 0 。
//
// 示例 1：
//
// [图示见题面] [图示见题面]
//
// 输入：quadTree1 = [[0,1],[1,1],[1,1],[1,0],[1,0]]
// , quadTree2 = [[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
// 输出：[[0,0],[1,1],[1,1],[1,1],[1,0]]
// 解释：quadTree1 和 quadTree2 如上所示。由四叉树所表示的二进制矩阵也已经给出。
// 如果我们对这两个矩阵进行按位逻辑或运算，则可以得到下面的二进制矩阵，由一个作为结果的四叉树表示。
// 注意，我们展示的二进制矩阵仅仅是为了更好地说明题意，你无需构造二进制矩阵来获得结果四叉树。
// [图示见题面]
//
// 示例 2：
//
// 输入：quadTree1 = [[1,0]]
// , quadTree2 = [[1,0]]
// 输出：[[1,0]]
// 解释：两个数所表示的矩阵大小都为 1*1，值全为 0
// 结果矩阵大小为 1*1，值全为 0 。
//
// 提示：
//
// - quadTree1 和 quadTree2 都是符合题目要求的四叉树，每个都代表一个 n * n 的矩阵。
//
// - n == 2^x ，其中 0 <= x <= 9.
//
// 【算法思路】
// 两棵表示相同尺寸网格的四叉树做按位逻辑或（OR）时，可直接基于四叉树结构分治合并而无需展开成网格：
// 1) 若两节点均为叶子，直接返回值为 t1.val || t2.val 的叶子节点；2) 若仅一方为叶子（如 t1），当 t1.val 为 true 时该区域全 1（OR 短路），直接返回 t1，否则全 0 与 t2 相或等于 t2，直接返回 t2；
// 3) 若均为内部节点，递归合并四个象限；若合并后的四个子节点全部为叶子且值完全相同，说明该区域已变为纯色，必须合并回单个叶子节点（复用 topLeft 即可）以符合四叉树规范。
//
// 【图示推演】
// 示例：t1 为内部节点 [0,1 / 1,1]，t2 为内部节点 [1,0 / 1,1]
// 四个象限各自递归 OR：
//   topLeft: 0||1=1 (叶), topRight: 1||0=1 (叶), bottomLeft: 1||1=1 (叶), bottomRight: 1||1=1 (叶)
// 四个子节点均为 val=true 的叶子 -> 触发合并，整棵树收拢为单个叶子 Node(val=true, isLeaf=true)
//
// 【复杂度分析】
// - 时间复杂度：O(N1 + N2)，其中 N1、N2 分别为两棵四叉树的节点数，遇到叶子即可短路返回。
// - 空间复杂度：O(max(H1, H2))，递归调用栈深度不超过较高四叉树的高度（网格边长为 n 时高度不超过 log n）。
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
    Node* intersect(Node* quadTree1, Node* quadTree2) {
        return dfs(quadTree1, quadTree2);
    }

    Node* dfs(Node* t1, Node* t2) {
        // 双方都是叶子节点时，直接按逻辑或生成新叶子
        if (t1->isLeaf && t2->isLeaf) return new Node(t1->val || t2->val, true);
        // 若一方为叶子节点，值为 true 时短路返回自身，值为 false 时返回另一方
        if (t1->isLeaf) return t1->val ? t1 : t2;
        if (t2->isLeaf) return t2->val ? t2 : t1;
        Node* res = new Node();
        res->topLeft = dfs(t1->topLeft, t2->topLeft);
        res->topRight = dfs(t1->topRight, t2->topRight);
        res->bottomLeft = dfs(t1->bottomLeft, t2->bottomLeft);
        res->bottomRight = dfs(t1->bottomRight, t2->bottomRight);
        // 若四个子象限合并后全为同值叶子，收拢为单一叶子节点以保持四叉树规范
        bool isLeaf = res->topLeft->isLeaf && res->topRight->isLeaf && res->bottomLeft->isLeaf && res->bottomRight->isLeaf;
        bool sameVal = res->topLeft->val == res->topRight->val && res->topRight->val == res->bottomLeft->val && res->bottomLeft->val == res->bottomRight->val;
        if (isLeaf && sameVal) res = res->topLeft;
        return res;
    }
};