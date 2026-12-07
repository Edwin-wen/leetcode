// clang-format off
// ============================================================================
// 83. 删除排序链表中的重复元素：一次遍历
//
// 【题目描述】
// 给定一个已排序的链表的头 head ， 删除所有重复的元素，使每个元素只出现一次 。返回 已排序的链表 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,1,2]
// 输出：[1,2]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,1,2,3,3]
// 输出：[1,2,3]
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
// 由于链表已按升序排列，重复元素必然相邻出现，且本题每个数值需保留第一次出现的节点，因此头节点必定保留，无需虚拟头节点。
// 维护游标 cur 从 head 出发遍历链表：若 cur 与 cur.next 的值相等，说明 cur.next 是重复节点，令 cur.next 指向 cur.next.next 将其摘除；否则说明 cur 之后进入新的数值，将 cur 前移一位。
//
// 【图示推演】
// 示例：head = [1, 1, 2, 3, 3]
// 1) cur=1: cur.val(1) == cur.next.val(1) -> 删除第二个1 -> 1 -> 2 -> 3 -> 3
// 2) cur=1: cur.val(1) != cur.next.val(2) -> cur 前移至 2
// 3) cur=2: cur.val(2) != cur.next.val(3) -> cur 前移至 3
// 4) cur=3: cur.val(3) == cur.next.val(3) -> 删除第二个3 -> 1 -> 2 -> 3
// 5) cur.next 为空，遍历结束，返回 [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被检查一次；空间复杂度：O(1)。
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
        ListNode* cur = head;
        // 只要 cur 与后继节点均非空，即可比较相邻两节点的值
        while (cur != nullptr && cur->next != nullptr) {
            if (cur->val == cur->next->val) {
                // 值相等时删除 cur->next，cur 原地不动以便继续比对新的后继
                cur->next = cur->next->next;
            } else {
                // 值不等时确认进入下一个不同数字，安全推进 cur
                cur = cur->next;
            }
        }
        return head;
    }
};