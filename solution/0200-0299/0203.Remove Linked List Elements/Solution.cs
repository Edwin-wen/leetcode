// ============================================================================
// 203. 移除链表元素 - 方法一：虚拟头节点（哑结点）迭代
//
// 【题目描述】
// 给你一个链表的头节点 head 和一个整数 val ，请你删除链表中所有满足 Node.val == val 的节点，并返回 新的头节点 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,6,3,4,5,6], val = 6
// 输出：[1,2,3,4,5]
//
// 示例 2：
//
// 输入：head = [], val = 1
// 输出：[]
//
// 示例 3：
//
// 输入：head = [7,7,7,7], val = 7
// 输出：[]
//
// 提示：
//
// - 列表中的节点数目在范围 [0, 10^4] 内
//
// - 1
//
// - 0
//
// 【算法思路】
// 链表头节点本身的值也可能等于 val，如果直接删除头节点需要单独处理头指针变更。
// 在原链表 head 前添加一个虚拟头节点 dummy（令 dummy.next = head），使所有原链表节点都有统一的前驱节点。
// 用指针 pre 从 dummy 出发向后探测：若 pre.next.val == val 则执行 pre.next = pre.next.next 跳过该节点；否则 pre 前进一步。
//
// 【图示推演】
// 例：head = [1, 2, 6, 3], val = 6
//   dummy -> 1 -> 2 -> 6 -> 3 -> null
//   pre=dummy: next=1 != 6 -> pre 前移到 1
//   pre=1:     next=2 != 6 -> pre 前移到 2
//   pre=2:     next=6 == 6 -> 跳过 6 (2.next 指向 3)，pre 保持在 2
//   pre=2:     next=3 != 6 -> pre 前移到 3 -> 结束，返回 dummy.next = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历链表所有节点。
// 空间复杂度：O(1)，仅使用哑结点和常数个游标指针。
//
// 【语言实现说明】
// C# 实现未使用虚拟头节点，而是维护 newHead 与 newTail 指针依次串联满足 val != target 的节点，并在末尾断开 newTail.next。
// ============================================================================

public class Solution {
    public ListNode RemoveElements(ListNode head, int val) {
        // 维护新链表的头尾指针，筛选并串联保留节点
        ListNode newHead = null;
        ListNode newTail = null;
        var current = head;
        while (current != null) {
            // 仅保留值不等于 val 的节点，将其接到新链表尾部
            if (current.val != val) {
                if (newHead == null) {
                    newHead = newTail = current;
                }
                else {
                    newTail.next = current;
                    newTail = current;
                }
            }
            current = current.next;
        }
        // 防止原尾部之后残留被删除的旧节点，需显式将 newTail.next 置空
        if (newTail != null) newTail.next = null;
        return newHead;
    }
}
