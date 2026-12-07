// clang-format off
// ============================================================================
// 19. 删除链表的倒数第 N 个结点 - 方法一：快慢指针
//
// 【题目描述】
// 给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], n = 2
// 输出：[1,2,3,5]
//
// 示例 2：
//
// 输入：head = [1], n = 1
// 输出：[]
//
// 示例 3：
//
// 输入：head = [1,2], n = 1
// 输出：[1]
//
// 提示：
//
// - 链表中结点的数目为 sz
//
// - 1 <= sz <= 30
//
// - 0 <= Node.val <= 100
//
// - 1 <= n <= sz
//
// 进阶：你能尝试使用一趟扫描实现吗？
//
// 【算法思路】
// 为了统一处理「删除头结点」与「删除中间结点」两种情形，先在原链表头结点前设置一个虚拟头结点 dummy。
// 令快慢指针 fast、slow 均从 dummy 出发，先让 fast 单独向前走 n 步，使两指针之间保持 n 个结点的间距。
// 随后让 fast 与 slow 同步前移，直到 fast 抵达链表最后一个结点（fast->next 为空）。此时 slow 恰好停在待删倒数第 n 个结点的前驱位置，直接令 slow->next = slow->next->next 即可一趟扫描完成删除。
//
// 【图示推演】
// 示例：head = [1, 2, 3, 4, 5], n = 2
// 初始: dummy -> 1 -> 2 -> 3 -> 4 -> 5, fast=slow=dummy
// fast 先走 2 步: slow=dummy, fast=2 (间距为 2)
// 同步走到 fast.next == null: slow=3, fast=5 -> 删除 slow.next(4) -> [1, 2, 3, 5]
//
// 【复杂度分析】
// - 时间复杂度：O(L)，L 为链表总长度，仅需一次遍历。
// - 空间复杂度：O(1)，只使用了常数个指针变量。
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
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        // 创建虚拟头结点 dummy，统一删除头结点与普通结点的逻辑
        ListNode* dummy = new ListNode(0, head);
        ListNode* fast = dummy;
        ListNode* slow = dummy;
        // 快指针先领先 n 步，拉开固定间距
        while (n--) {
            fast = fast->next;
        }
        // 快慢指针同步前进直到 fast 抵达尾结点，此时 slow 为待删结点前驱
        while (fast->next) {
            slow = slow->next;
            fast = fast->next;
        }
        // 跳过倒数第 n 个结点完成删除
        slow->next = slow->next->next;
        return dummy->next;
    }
};