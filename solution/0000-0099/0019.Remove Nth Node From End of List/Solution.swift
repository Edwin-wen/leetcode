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

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     public var val: Int
 *     public var next: ListNode?
 *     public init() { self.val = 0; self.next = nil; }
 *     public init(_ val: Int) { self.val = val; self.next = nil; }
 *     public init(_ val: Int, _ next: ListNode?) { self.val = val; self.next = next; }
 * }
 */
class Solution {
    func removeNthFromEnd(_ head: ListNode?, _ n: Int) -> ListNode? {
        // 创建哑结点 dummy 指向 head
        let dummy = ListNode(0)
        dummy.next = head
        var fast: ListNode? = dummy
        var slow: ListNode? = dummy
        // fast 先推进 n 步拉开间距
        for _ in 0..<n {
            fast = fast?.next
        }
        // 同步移动两指针直到 fast 到达尾结点
        while fast?.next != nil {
            fast = fast?.next
            slow = slow?.next
        }
        // 跳过 slow 的下一结点完成删除
        slow?.next = slow?.next?.next
        return dummy.next
    }
}
