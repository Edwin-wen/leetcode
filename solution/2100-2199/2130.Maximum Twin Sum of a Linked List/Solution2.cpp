// clang-format off
// ============================================================================
// 2130. 链表最大孪生和 - 方法二：快慢指针 + 反转链表 + 双指针
// 【算法思路】
// 为了将空间复杂度优化至 O(1)，使用快慢指针定位链表中点，将链表分为前后两半。
// 原地反转后半段链表，再用双指针同步遍历前半段与反转后的后半段，每步计算对应节点值之和并维护最大值。
// 【图示推演】
// 以 head = [5, 4, 2, 1] 为例：
//   快慢指针分半: 前半段 5 -> 4，后半段 2 -> 1
//   反转后半段: 1 -> 2
//   同步遍历相加: (5 + 1 = 6), (4 + 2 = 6) -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为链表的节点数。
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
    int pairSum(ListNode* head) {
        ListNode* slow = head;
        ListNode* fast = head->next;
        // 快慢指针定位前半段尾节点 slow
        while (fast && fast->next) {
            slow = slow->next;
            fast = fast->next->next;
        }
        ListNode* pa = head;
        ListNode* q = slow->next;
        slow->next = nullptr;
        // 断开前后两半并原地反转后半段链表
        ListNode* pb = reverse(q);
        int ans = 0;
        while (pa) {
            // 双指针同步遍历前半段与反转后的后半段，更新最大孪生和
            ans = max(ans, pa->val + pb->val);
            pa = pa->next;
            pb = pb->next;
        }
        return ans;
    }

    ListNode* reverse(ListNode* head) {
        ListNode* dummy = new ListNode();
        ListNode* curr = head;
        while (curr) {
            ListNode* next = curr->next;
            curr->next = dummy->next;
            dummy->next = curr;
            curr = next;
        }
        return dummy->next;
    }
};