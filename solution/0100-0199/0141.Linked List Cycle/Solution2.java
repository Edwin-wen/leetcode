// clang-format off
// ============================================================================
// 141. 环形链表 - 方法二：快慢指针（Floyd 判圈算法）
//
// 【题目描述】
// 给你一个链表的头节点 head ，判断链表中是否有环。
//
// 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。 为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。注意：pos 不作为参数进行传递 。仅仅是为了标识链表的实际情况。
//
// 如果链表中存在环 ，则返回 true 。 否则，返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [3,2,0,-4], pos = 1
// 输出：true
// 解释：链表中有一个环，其尾部连接到第二个节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2], pos = 0
// 输出：true
// 解释：链表中有一个环，其尾部连接到第一个节点。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [1], pos = -1
// 输出：false
// 解释：链表中没有环。
//
// 提示：
//
// - 链表中节点的数目范围是 [0, 10^4]
//
// - -10^5 <= Node.val <= 10^5
//
// - pos 为 -1 或者链表中的一个 有效索引 。
//
// 进阶：你能用 O(1)（即，常量）内存解决此问题吗？
//
// 【算法思路】
// 初始化慢指针 slow 和快指针 fast 均指向头节点 head。
// 每次迭代 slow 前进 1 步、fast 前进 2 步。若链表无环，fast 会率先到达链表末尾；
// 若链表有环，两者进入环后 fast 相对 slow 每次净追近 1 步，因此必然在环内某处相遇。
//
// 【图示推演】
// 以 head = [3, 2, 0, -4], pos = 1 (即 -4 -> 2) 为例：
// 初始:  slow=3, fast=3
// 第1步: slow=2, fast=0
// 第2步: slow=0, fast=2   (fast 从 -4 跳回环入口 2)
// 第3步: slow=-4, fast=-4 (slow == fast，两指针相遇，返回 true)
//
// 【复杂度分析】
// 时间复杂度：O(n)，无环时最多走 n/2 步；有环时进入环后至多再走环长步必相遇。
// 空间复杂度：O(1)，仅使用两个指针变量。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        // 快慢指针同一起点出发，快指针步长为慢指针的两倍
        ListNode slow = head;
        ListNode fast = head;
        // 若无环，fast 或 fast.next 会率先变为 null
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // 两指针指向同一节点即判定有环
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}