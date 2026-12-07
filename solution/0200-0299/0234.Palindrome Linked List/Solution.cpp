// clang-format off
// ============================================================================
// 234. 回文链表 - 方法一：快慢指针
//
// 【题目描述】
// 给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,2,1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2]
// 输出：false
//
// 提示：
//
// - 链表中节点数目在范围[1, 10^5] 内
//
// - 0 <= Node.val <= 9
//
// 进阶：你能否用 O(n) 时间复杂度和 O(1) 空间复杂度解决此题？
//
// 【算法思路】
// 为在 O(1) 额外空间内判断单链表是否为回文，不能将节点值拷贝到数组中，而是直接在链表上比较前半段与反转后的后半段。
// 使用快慢指针定位中点：初始化 slow = head、fast = head.next，循环令 slow 走一步、fast 走两步，结束时 slow 停在前半段的最后一个节点（奇数长度时为正中节点，偶数长度时为左中点）。随后原地反转 slow.next 开始的后半段链表，最后双指针从 head 与反转后的尾节点 pre 出发同步对比即可。
//
// 【图示推演】
// 以 [1 -> 2 -> 3 -> 2 -> 1] 为例：
//   找中点: 初始 slow=1, fast=2 -> 一步后 slow=2, fast=2 -> 再一步 slow=3, fast=null
//   后半段起点 cur = slow.next = [2 -> 1]，原地反转为 pre = [1 -> 2 -> null]
//   双指针对比: pre=1 == head=1 -> pre=2 == head=2 -> pre 为空停止 => true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，找中点、反转后半段以及逐节点比较均为线性扫描。
// 空间复杂度：O(1)，仅使用常数个链表指针。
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
    bool isPalindrome(ListNode* head) {
        ListNode* slow = head;
        // fast 从 head->next 出发，确保奇数长停在正中、偶数长停在上半段尾节点
        ListNode* fast = head->next;
        while (fast && fast->next) {
            slow = slow->next;
            fast = fast->next->next;
        }
        ListNode* pre = nullptr;
        // 以 slow->next 作为后半段起点，原地三指针翻转后半部分链表
        ListNode* cur = slow->next;
        while (cur) {
            ListNode* t = cur->next;
            cur->next = pre;
            pre = cur;
            cur = t;
        }
        // 只需以后半段头 pre 非空为条件同步比对（偶数前半多一节点或奇数中点自然对齐）
        while (pre) {
            if (pre->val != head->val) return false;
            pre = pre->next;
            head = head->next;
        }
        return true;
    }
};