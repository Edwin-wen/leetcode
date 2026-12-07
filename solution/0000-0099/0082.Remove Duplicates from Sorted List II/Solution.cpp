// clang-format off
// ============================================================================
// 82. 删除排序链表中的重复元素 II：一次遍历
//
// 【题目描述】
// 给定一个 已排序 的链表的头节点 head。
//
// 删除原始链表中所有 重复 数字的节点，只留下 不同 的数字。
//
// 返回 已排序 的链表。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,3,4,4,5]
// 输出：[1,2,5]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,1,1,2,3]
// 输出：[2,3]
//
// 提示：
//
// - 链表中节点数目在范围 [0, 300] 内
//
// - -100 <= Node.val <= 100
//
// - 题目数据保证链表已经按升序 排列
//
// 【算法思路】
// 已排序链表中相同值的节点必然连续成段。由于头节点本身也可能因重复而被整体删除，引入虚拟头节点 dummy 指向 head，令 pre 始终指向「已确认保留链表的最后一个节点」。
// 使用指针 cur 从 head 出发，每次将 cur 滑动到当前值段的最后一个节点：若 pre.next == cur，说明该值段仅有 1 个节点，将 pre 前移到 cur；否则该值段至少有 2 个节点，直接令 pre.next = cur.next 整段跳过。
//
// 【图示推演】
// 示例：head = [1, 2, 3, 3, 4, 4, 5]
// dummy -> 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
// pre=dummy, cur=1: cur 无后续同值, pre.next==cur -> pre=1, cur=2
// pre=1, cur=2:     cur 无后续同值, pre.next==cur -> pre=2, cur=3
// pre=2, cur=3:     滑至第2个3, pre.next!=cur -> pre.next 指向4, cur=4
// pre=2, cur=4:     滑至第2个4, pre.next!=cur -> pre.next 指向5, cur=5
// pre=2, cur=5:     cur 无后续同值, pre.next==cur -> pre=5, cur=null
// 结果：dummy.next = [1, 2, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多被 cur 访问一次；空间复杂度：O(1)。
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
    ListNode* deleteDuplicates(ListNode* head) {
        // 引入哨兵节点 dummy，统一处理头节点被删除的边界情况
        ListNode* dummy = new ListNode(0, head);
        ListNode* pre = dummy;
        ListNode* cur = head;
        while (cur) {
            // 将 cur 推进到当前连续相等值段的最后一个节点
            while (cur->next && cur->next->val == cur->val) {
                cur = cur->next;
            }
            // pre->next == cur 说明当前值段长度为 1，无重复，安全推进 pre
            if (pre->next == cur) {
                pre = cur;
            } else {
                // 存在重复节点，令 pre->next 跨过整个重复值段
                pre->next = cur->next;
            }
            cur = cur->next;
        }
        return dummy->next;
    }
};