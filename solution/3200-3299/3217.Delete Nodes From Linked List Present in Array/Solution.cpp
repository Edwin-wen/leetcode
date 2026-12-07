// clang-format off
// ============================================================================
// 3217. 从链表中移除在数组中存在的节点 - 方法一：哈希表
// 【算法思路】
// 先将数组 nums 中的所有值存入哈希集合 s，实现 O(1) 成员查询。
// 创建虚拟头节点 dummy 指向 head 以统一处理头节点被删除的情况；用指针 pre 从 dummy 出发遍历链表，若 pre.next.val 在集合 s 中则跳过该节点，否则 pre 前进一步。
// 【图示推演】
// 以 nums = [1, 2], head = 1 -> 2 -> 3 -> 4 为例：
// dummy -> 1 -> 2 -> 3 -> 4, pre = dummy
// pre.next=1 在 s 中 -> 跳过 1: dummy -> 2 -> 3 -> 4
// pre.next=2 在 s 中 -> 跳过 2: dummy -> 3 -> 4
// pre.next=3 不在 s 中 -> pre 移至 3；4 不在 s 中 -> 返回 3 -> 4。
// 【复杂度分析】
// 时间复杂度 O(n + m)，空间复杂度 O(n)，其中 n 为 nums 长度，m 为链表长度。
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
    ListNode* modifiedList(vector<int>& nums, ListNode* head) {
        // 将待删除数值存入哈希集合便于 O(1) 查询
        unordered_set<int> s(nums.begin(), nums.end());
        // 引入虚拟头节点统一处理原头节点被删除的边界
        ListNode* dummy = new ListNode(0, head);
        for (ListNode* pre = dummy; pre->next;) {
            if (s.count(pre->next->val)) {
                // 后继节点值在集合中，直接断链跳过
                pre->next = pre->next->next;
            } else {
                pre = pre->next;
            }
        }
        return dummy->next;
    }
};