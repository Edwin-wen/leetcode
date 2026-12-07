// clang-format off
// ============================================================================
// 24. 两两交换链表中的节点 - 方法二：迭代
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
// 引入虚拟头节点 dummy 指向 head，维护前驱指针 pre 与当前节点 cur（或直接从 pre 出发），每次交换紧邻的两个节点。
// 当待交换的两个节点均存在时，调整三处指针连接使第二个节点提到第一位、原首节点移到第二位并接回后续链表。
// 随后将 pre 推进到刚交换完这一对的末尾（即原来的第一个节点），继续处理下一对，直到剩余不足两个节点。
//
// 【图示推演】
// dummy -> 1 -> 2 -> 3 -> 4   (pre=dummy, cur=1, t=2)
//   1) cur.next = t.next (1 -> 3)
//   2) t.next   = cur    (2 -> 1)
//   3) pre.next = t      (dummy -> 2 -> 1 -> 3 -> 4)
//   4) 前进一轮: pre = 1, cur = 3，继续交换 (3, 4)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问与重接常数次。
// 空间复杂度：O(1)，仅使用固定数量的辅助指针。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode swapPairs(ListNode head) {
        // 建立虚拟头节点 dummy，pre 指向每一对的前驱
        ListNode dummy = new ListNode(0, head);
        ListNode pre = dummy;
        ListNode cur = head;
        // 仅当后方至少还有两个节点时才执行交换
        while (cur != null && cur.next != null) {
            ListNode t = cur.next;
            // 依次断开并重连三条边，实现 cur 与 t 的互换
            cur.next = t.next;
            t.next = cur;
            pre.next = t;
            // 交换后 cur 成为本对尾节点，将其作为下一轮的 pre
            pre = cur;
            cur = cur.next;
        }
        return dummy.next;
    }
}