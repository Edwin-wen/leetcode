// clang-format off
// ============================================================================
// 430. 扁平化多级双向链表 - 方法一：先序递归扁平化
//
// 【算法思路】
// 多级链表的展开顺序要求遇到含 child 的节点时先插入其整条子链、再继续原来的 next 节点，这等价于将 child 视作左子树、next 视作右子树的二叉树先序遍历。
// 通过递归函数返回展开后链表的尾节点（preorder(pre, cur) 或 flattenGetTail(head)）：先保存原 next 指针避免递归覆盖，再递归展开 child 子链并接在当前节点与原 next 之间，同时务必将 cur.child 置空。
// 使用哑节点时，展开结束后需将真正头节点的 prev 指针重设为 null。
//
// 【图示推演】
// 局部拼接示意（cur 有 child 子链 childHead..childTail，原后继为 next）：
//   扁平化前:  ... <-> cur <-> next <-> ...
//                       |
//                     childHead <-> ... <-> childTail
//   扁平化后:  ... <-> cur <-> childHead <-> ... <-> childTail <-> next <-> ...
//                     (cur.child = null)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问和调整指针常数次。
// 空间复杂度：O(n)，递归栈深度最坏可达链表节点数 n（或嵌套层数）。
//
// 【语言实现说明】
// C++ 版本采用「外层沿 next 迭代、仅对 child 递归调用 flattenGetTail(cur->child)」的写法，拿到子链尾节点 childTail 后将其直接拼接到 cur 与 next 之间。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* prev;
    Node* next;
    Node* child;
};
*/

class Solution {
public:
    Node* flatten(Node* head) {
        flattenGetTail(head);
        return head;
    }

    Node* flattenGetTail(Node* head) {
        Node* cur = head;
        Node* tail = nullptr;

        while (cur) {
            // 先暂存原后继 next，防止后续重连指针丢失
            Node* next = cur->next;
            if (cur->child) {
                Node* child = cur->child;
                // 递归扁平化子链表并获取其尾节点 childTail
                Node* childTail = flattenGetTail(cur->child);

                // 断开 child 指针，将子链首尾无缝嵌入 cur 与 next 之间
                cur->child = nullptr;
                cur->next = child;
                child->prev = cur;
                childTail->next = next;

                if (next)
                    next->prev = childTail;

                tail = childTail;
            } else {
                tail = cur;
            }

            cur = next;
        }

        return tail;
    }
};