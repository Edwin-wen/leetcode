// clang-format off
// ============================================================================
// 2816. 翻倍以链表形式表示的数字 - 方法一：翻转链表 + 模拟
//
// 【题目描述】
// 给你一个 非空 链表的头节点 head ，表示一个不含前导零的非负数整数。
//
// 将链表 翻倍 后，返回头节点 head 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,8,9]
// 输出：[3,7,8]
// 解释：上图中给出的链表，表示数字 189 。返回的链表表示数字 189 * 2 = 378 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [9,9,9]
// 输出：[1,9,9,8]
// 解释：上图中给出的链表，表示数字 999 。返回的链表表示数字 999 * 2 = 1998 。
//
// 提示：
//
// - 链表中节点的数目在范围 [1, 10^4] 内
//
// - 0 <= Node.val <= 9
//
// - 生成的输入满足：链表表示一个不含前导零的数字，除了数字 0 本身。
//
// 【算法思路】
// 链表高位在前、低位在后，不便于从低位向高位处理进位。先调用 reverse 将原链表翻转，使个位位于表头。
// 顺序遍历翻转后的链表，按位计算 x = head.val * 2 + carry，当前位结果为 x % 10，新进位 carry = x / 10。
// 遍历结束后若仍有进位则追加新节点，最后将结果链表再次翻转恢复高位在前。
//
// 【图示推演】
// head = 1 -> 8 -> 9 (表示 189)
// 翻转后: 9 -> 8 -> 1
// 逐位乘 2: 9*2=18(写8进1) -> 8*2+1=17(写7进1) -> 1*2+1=3(写3进0)
// 得到 8 -> 7 -> 3，再次翻转得 3 -> 7 -> 8 (表示 378)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计新建结果链表节点），其中 n 为链表长度。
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
    ListNode* doubleIt(ListNode* head) {
        // 先翻转链表，使低位在前便于处理进位
        head = reverse(head);
        ListNode* dummy = new ListNode();
        ListNode* cur = dummy;
        int mul = 2, carry = 0;
        while (head) {
            // 当前位乘以 2 并加上低位进位
            int x = head->val * mul + carry;
            carry = x / 10;
            cur->next = new ListNode(x % 10);
            cur = cur->next;
            head = head->next;
        }
        if (carry) {
            cur->next = new ListNode(carry);
        }
        // 将计算结果链表再次翻转恢复高位在前
        return reverse(dummy->next);
    }

    ListNode* reverse(ListNode* head) {
        ListNode* dummy = new ListNode();
        ListNode* cur = head;
        while (cur) {
            ListNode* next = cur->next;
            cur->next = dummy->next;
            dummy->next = cur;
            cur = next;
        }
        return dummy->next;
    }
};