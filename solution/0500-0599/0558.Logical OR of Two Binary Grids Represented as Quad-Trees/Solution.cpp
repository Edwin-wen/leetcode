// clang-format off
// ============================================================================
// 558. 四叉树交集 - 方法一：分治递归 + 叶子短路与合并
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