// clang-format off
// ============================================================================
// 2095. 删除链表的中间节点 - 方法一：快慢指针
//
// 【算法思路】
// 1. 要删除下标为 floor(n / 2) 的中间节点，需要定位到它的前驱节点。引入虚拟头节点 dummy 指向 head，可统一处理链表长度为 1（删除头节点）的边界情况。
// 2. 令 slow 从 dummy 出发，fast 从 head 出发，每次 slow 走 1 步、fast 走 2 步；当 fast 为空或 fast.next 为空时循环终止，此时 slow 恰好停在中间节点的前驱，执行 slow.next = slow.next.next 即可删除中间节点。
//
// 【图示推演】
// 链表: dummy -> 1 -> 3 -> 4 -> 7 -> 1 -> 2 -> 6
//   初始: slow=dummy, fast=1
//   步1:  slow=1,     fast=4
//   步2:  slow=3,     fast=1(索引4)
//   步3:  slow=4,     fast=6 (fast.next==null 停止)
//   删除 slow.next (节点 7): 4 -> 1 -> 2 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，快慢指针一次遍历定位中间节点。
// 空间复杂度：O(1)，仅使用常数指针变量。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* deleteMiddle(ListNode* head) {
        // 虚拟头节点 dummy 统一处理删除原头节点（n=1）的情况
        ListNode* dummy = new ListNode(0, head);
        ListNode* slow = dummy;
        ListNode* fast = head;
        // 快指针每次走两步、慢指针走一步，定位中间节点前驱
        while (fast && fast->next) {
            slow = slow->next;
            fast = fast->next->next;
        }
        // 跳过并删除中间节点
        slow->next = slow->next->next;
        return dummy->next;
    }
};