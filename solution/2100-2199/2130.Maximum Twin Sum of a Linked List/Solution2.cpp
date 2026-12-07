// clang-format off
// ============================================================================
// 2130. 链表最大孪生和 - 方法二：快慢指针 + 反转链表 + 双指针
// 【题目描述】
// 在一个大小为 n 且 n 为 偶数 的链表中，对于 0 <= i <= (n / 2) - 1 的 i ，第 i 个节点（下标从 0 开始）的孪生节点为第 (n-1-i) 个节点 。
//
// - 比方说，n = 4 那么节点 0 是节点 3 的孪生节点，节点 1 是节点 2 的孪生节点。这是长度为 n = 4 的链表中所有的孪生节点。
//
// 孪生和 定义为一个节点和它孪生节点两者值之和。
//
// 给你一个长度为偶数的链表的头节点 head ，请你返回链表的 最大孪生和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [5,4,2,1]
// 输出：6
// 解释：
// 节点 0 和节点 1 分别是节点 3 和 2 的孪生节点。孪生和都为 6 。
// 链表中没有其他孪生节点。
// 所以，链表的最大孪生和是 6 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [4,2,2,3]
// 输出：7
// 解释：
// 链表中的孪生节点为：
// - 节点 0 是节点 3 的孪生节点，孪生和为 4 + 3 = 7 。
// - 节点 1 是节点 2 的孪生节点，孪生和为 2 + 2 = 4 。
// 所以，最大孪生和为 max(7, 4) = 7 。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [1,100000]
// 输出：100001
// 解释：
// 链表中只有一对孪生节点，孪生和为 1 + 100000 = 100001 。
//
// 提示：
//
// - 链表的节点数目是 [2, 10^5] 中的 偶数 。
//
// - 1 <= Node.val <= 10^5
//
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