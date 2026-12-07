// ============================================================================
// 24. 两两交换链表中的节点 - 方法一：递归
//
// 【题目描述】
// 给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4]
// 输出：[2,1,4,3]
//
// 示例 2：
//
// 输入：head = []
// 输出：[]
//
// 示例 3：
//
// 输入：head = [1]
// 输出：[1]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 100] 内
//
// - 0 <= Node.val <= 100
//
// 【算法思路】
// 链表两两交换具有天然的递归子结构：交换前两个节点后，从第三个节点开始的子链表与原问题完全同构。
// 若当前不足两个节点（head 为空或 head->next 为空），则无法成对交换，直接返回 head 作为递归出口。
// 否则先递归交换 head->next->next 得到新子链表头 t，再令第二个节点 p 指向 head、head 指向 t，返回新头 p。
//
// 【图示推演】
// head: 1 -> 2 -> 3 -> 4 -> null
//   1) 递归处理 3->4: 返回 t = 4 -> 3 -> null
//   2) 记录 p = head.next (节点 2)
//   3) 重接指针: p(2) -> head(1) -> t(4 -> 3 -> null)
//   4) 返回 p: 2 -> 1 -> 4 -> 3 -> null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被处理一次。
// 空间复杂度：O(n)，递归调用栈深度为 n ╱ 2。
// ============================================================================

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     public int val;
 *     public ListNode next;
 *     public ListNode(int val=0, ListNode next=null) {
 *         this.val = val;
 *         this.next = next;
 *     }
 * }
 */
public class Solution {
    public ListNode SwapPairs(ListNode head) {
        // 递归终止条件：空表或单节点无法成对交换
        if (head is null || head.next is null) {
            return head;
        }
        // 递归交换后续子链表，t 为后续交换完成后的新头节点
        ListNode t = SwapPairs(head.next.next);
        ListNode p = head.next;
        // 反转当前一对节点的指向：p 指向 head
        p.next = head;
        // 将翻转后的尾部 head 连接到后续结果 t
        head.next = t;
        return p;
    }
}