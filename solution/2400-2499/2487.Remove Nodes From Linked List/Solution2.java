// clang-format off
// ============================================================================
// 2487. 从链表中移除节点 - 方法二：单调栈（链表原地修改）
// 【题目描述】
// 给你一个链表的头节点 head 。
//
// 移除每个右侧有一个更大数值的节点。
//
// 返回修改后链表的头节点 head 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [5,2,13,3,8]
// 输出：[13,8]
// 解释：需要移除的节点是 5 ，2 和 3 。
// - 节点 13 在节点 5 右侧。
// - 节点 13 在节点 2 右侧。
// - 节点 8 在节点 3 右侧。
//
// 示例 2：
//
// 输入：head = [1,1,1,1]
// 输出：[1,1,1,1]
// 解释：每个节点的值都是 1 ，所以没有需要移除的节点。
//
// 提示：
//
// - 给定列表中的节点数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 无需提取数值数组或新建节点，直接在原链表上维护一个从栈底到栈顶单调递减的节点指针栈。
// 先将值为无穷大的虚拟头节点 dummy 压入栈底作为哨兵，避免弹空判断。
// 遍历原链表节点 cur：若栈顶节点值小于 cur.val 则弹栈；随后将新栈顶的 next 直接指向 cur 并将 cur 入栈，最终返回 dummy.next。
// 【图示推演】
// 示例: head = [5, 2, 13, 3, 8], 初始 stk = [dummy(inf)]
// cur=5:  dummy->5, stk=[dummy, 5]
// cur=2:  5->2,     stk=[dummy, 5, 2]
// cur=13: 弹 2,5 -> dummy->13, stk=[dummy, 13]
// cur=3:  13->3,    stk=[dummy, 13, 3]
// cur=8:  弹 3   -> 13->8,     stk=[dummy, 13, 8] -> 返回 13->8。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点最多入栈、出栈一次。
// 空间复杂度：O(n)，节点栈最坏情况下存储全部 n 个节点。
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
    public ListNode removeNodes(ListNode head) {
        // 构造极大值虚拟头节点压入栈底作哨兵
        ListNode dummy = new ListNode(1 << 30, head);
        Deque<ListNode> stk = new ArrayDeque<>();
        stk.offerLast(dummy);
        for (ListNode cur = head; cur != null; cur = cur.next) {
            // 弹出所有值小于当前节点的栈顶节点
            while (stk.peekLast().val < cur.val) {
                stk.pollLast();
            }
            // 原地将栈顶节点的 next 连接到 cur
            stk.peekLast().next = cur;
            stk.offerLast(cur);
        }
        return dummy.next;
    }
}