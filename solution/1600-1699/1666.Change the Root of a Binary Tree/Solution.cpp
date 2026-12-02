// clang-format off
// ============================================================================
// 1666. 改变二叉树的根节点 - 方法一：自底向上模拟
//
// 【算法思路】
// 从叶节点 leaf 沿 parent 指针一路向上翻转到原根节点 root。
// 对路径上每个节点 cur（cur != root）：先保存祖父节点 gp = p.parent；
// 若 cur 原本有左孩子则将其改挂到 cur.right；将原父节点 p 设为 cur.left 且 p.parent = cur；
// 同时断开 p 原来指向 cur 的子节点指针，然后向上推进 cur = p, p = gp；最后将新根 leaf.parent 置空。
//
// 【图示推演】
// 示例：路径 7 -> 2 -> 5 -> 3（leaf=7, root=3）
//   cur=7, p=2: 7.left=2, 2.parent=7, 断开 2.left
//   cur=2, p=5: 2 原无左子，2.left=5, 5.parent=2, 断开 5.right
//   cur=5, p=3: 5 原左子 6 移至 5.right，5.left=3, 3.parent=5, 断开 3.left
//   最终置 7.parent = null，返回新根 7
//
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为叶节点到根的路径长度，最坏情况 O(n)。
// 空间复杂度：O(1)，仅原地修改指针。
// ============================================================================
// clang-format on

/*
// Definition for a Node->
class Node {
public:
    int val;
    Node* left;
    Node* right;
    Node* parent;
};
*/

class Solution {
public:
    Node* flipBinaryTree(Node* root, Node* leaf) {
        Node* cur = leaf;
        Node* p = cur->parent;
        while (cur != root) {
            // 提前保存原祖父节点，防止翻转父子关系后丢失上行路径
            Node* gp = p->parent;
            if (cur->left) {
                // 若 cur 存在原左孩子，按题意将其转移为右孩子
                cur->right = cur->left;
            }
            // 将原父节点 p 变为 cur 的左孩子并更新双向指针
            cur->left = p;
            p->parent = cur;
            if (p->left == cur) {
                // 断开原父节点 p 指向 cur 的旧边
                p->left = nullptr;
            } else if (p->right == cur) {
                p->right = nullptr;
            }
            cur = p;
            p = gp;
        }
        leaf->parent = nullptr;
        return leaf;
    }
};