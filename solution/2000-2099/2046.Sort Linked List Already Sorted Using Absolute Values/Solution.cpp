// clang-format off
// ============================================================================
// 2046. 给按照绝对值排序的链表排序 - 方法一：头插法
// 【算法思路】
// 原链表已按节点绝对值升序排列，这意味着非负数节点本身已经有序，而负数节点的绝对值越大其真实值越小，因此越靠后的负数应排在越前面。
// 维护已排序部分的头节点 head 以及当前遍历节点 curr 及其前驱 prev：遇到负数节点时将其从原位置摘除并头插到 head 之前；遇到非负数节点则直接后移指针。
// 【图示推演】
// 示例：head = [0, 2, -5, 5, 10, -10]
//   curr=2 (>=0)：保持原位 -> [0, 2, -5, 5, 10, -10]
//   curr=-5 (<0)：头插至最前 -> [-5, 0, 2, 5, 10, -10]
//   curr=5, 10 (>=0)：保持原位
//   curr=-10 (<0)：头插至最前 -> [-10, -5, 0, 2, 5, 10]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅访问一次。
// 空间复杂度：O(1)，原地修改链表指针。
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
    ListNode* sortLinkedList(ListNode* head) {
        ListNode* prev = head;
        ListNode* curr = head->next;
        while (curr) {
            // 遇到负数节点，将其摘除并头插到链表最前端
            if (curr->val < 0) {
                auto t = curr->next;
                // 前驱节点跳过当前负数节点，保持原链表不断裂
                prev->next = t;
                curr->next = head;
                head = curr;
                curr = t;
            } else {
                // 非负数节点顺序已正确，直接推进 prev 和 curr
                prev = curr;
                curr = curr->next;
            }
        }
        return head;
    }
};