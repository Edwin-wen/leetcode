// clang-format off
// ============================================================================
// 237. 删除链表中的节点 - 方法一：节点赋值
//
// 【算法思路】
// 常规删除单链表节点需要知道其前驱节点以修改前驱的 next 指针，但本题只给出待删节点 node 且无法访问头节点 head，同时保证 node 不是尾节点。
// 由于无法修改前驱指针，只能采用「替身覆盖」策略：将后继节点 node.next 的值复制到当前 node 中，然后修改 node.next 指向 node.next.next 从而跳过（摘除）原本的后继节点，等效地从值与结构上删除了原 node。
//
// 【图示推演】
// 以链表 [4 -> 5 -> 1 -> 9]，待删 node = 5 为例：
//   1. 拷贝后继值 node.val = node.next.val(1):  [4 -> (1) -> 1 -> 9]
//   2. 跳过后继 node.next = node.next.next:    [4 -> 1 --------> 9]
//   最终链表变为 [4 -> 1 -> 9]。
//
// 【复杂度分析】
// 时间复杂度：O(1)，仅修改一次值与一次指针。
// 空间复杂度：O(1)，原地操作未使用额外空间。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode(int x) : val(x), next(NULL) {}
 * };
 */
class Solution {
public:
    void deleteNode(ListNode* node) {
        // 用后继节点的值覆盖当前节点值（题目保证 node 非尾节点）
        node->val = node->next->val;
        // 将当前节点的 next 跨过原后继，直接连向再下一个节点
        node->next = node->next->next;
    }
};