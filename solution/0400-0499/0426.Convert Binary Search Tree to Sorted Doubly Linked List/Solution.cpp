// clang-format off
// ============================================================================
// 426. 将二叉搜索树转化为排序的双向链表 - 方法一：中序遍历原地转换
//
// 【算法思路】
// 二叉搜索树的中序遍历结果严格按节点值升序排列，因此按「左子树 -> 当前节点 -> 右子树」的顺序访问即可得到排序序列。
// 遍历过程中维护链表头指针 head 和上一个访问的节点 prev：当 prev 非空时将 prev->right 与 root->left 双向互指；若 prev 为空说明当前是最小值节点，将其记为 head，随后更新 prev = root。
// 整棵树遍历完成后，prev 指向最大值节点，将 prev->right 指向 head、head->left 指向 prev 即完成双向循环链表闭合。
//
// 【图示推演】
// 以 BST root = [4, 2, 5, 1, 3] 为例，中序访问顺序 1 -> 2 -> 3 -> 4 -> 5：
//   访问 1: prev=null -> head = 1, prev = 1
//   访问 2: 1 <-> 2, prev = 2
//   访问 3: 1 <-> 2 <-> 3, prev = 3
//   ... 结束时 prev = 5 -> 连成环: 5.right = 1, 1.left = 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在中序遍历中恰好访问一次。
// 空间复杂度：O(n)，最坏情况树退化为链，递归调用栈深度为 O(n)。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* left;
    Node* right;

    Node() {}

    Node(int _val) {
        val = _val;
        left = NULL;
        right = NULL;
    }

    Node(int _val, Node* _left, Node* _right) {
        val = _val;
        left = _left;
        right = _right;
    }
};
*/

class Solution {
public:
    Node* prev;
    Node* head;

    Node* treeToDoublyList(Node* root) {
        if (!root) return nullptr;
        prev = nullptr;
        head = nullptr;
        dfs(root);
        // 中序遍历结束后将尾节点 prev 与头节点 head 首尾相连成循环链表
        prev->right = head;
        head->left = prev;
        return head;
    }

    void dfs(Node* root) {
        if (!root) return;
        dfs(root->left);
        // 将前驱节点 prev 与当前节点双向绑定；首个节点记为链表头 head
        if (prev) {
            prev->right = root;
            root->left = prev;
        } else
            head = root;
        // 更新 prev 为当前节点，继续遍历右子树
        prev = root;
        dfs(root->right);
    }
};