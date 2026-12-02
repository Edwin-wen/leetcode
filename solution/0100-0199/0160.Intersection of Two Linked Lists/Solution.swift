// ============================================================================
// 160. 相交链表 - 方法一：双指针（交叉换链对齐长度）
//
// 【算法思路】
// 设链表 A 在交点前长 a、链表 B 在交点前长 b、公共尾段长 c（不相交时可视为 c = 0）。
// 令指针 a 从 headA 出发，走完 A 后再从 headB 继续走；指针 b 从 headB 出发，走完 B 后再从 headA 继续走。
// 1. 若两链表相交：a 走过 a + c + b 步、b 走过 b + c + a 步后，两指针必然同时抵达第一个相交节点；
// 2. 若两链表不相交：两指针走完 a + b 步后同时变为 null，循环结束并返回 null。
//
// 【图示推演】
// 以 listA = [4, 1, 8, 4, 5], listB = [5, 6, 1, 8, 4, 5] 为例（交点为 8）：
// a 路径: 4 -> 1 -> 8 -> 4 -> 5 -> null -> 5 -> 6 -> 1 -> [8]
// b 路径: 5 -> 6 -> 1 -> 8 -> 4 -> 5 -> null -> 4 -> 1 -> [8]
// 两者在第 10 步同时指向节点 8，循环条件 a != b 终止，返回节点 8。
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，m、n 分别为两链表长度，每个指针至多遍历两链表各一次。
// 空间复杂度：O(1)，仅使用两个指针变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     public var val: Int
 *     public var next: ListNode?
 *     public init(_ val: Int) {
 *         self.val = val
 *         self.next = nil
 *     }
 * }
 */

class Solution {
    func getIntersectionNode(_ headA: ListNode?, _ headB: ListNode?) -> ListNode? {
        var a = headA
        var b = headB
        // 使用引用恒等运算符 !== 比较节点实例身份而非节点值
        while a !== b {
            // a 走完链表 A 后转入 headB
            a = a == nil ? headB : a?.next
            // b 走完链表 B 后转入 headA
            b = b == nil ? headA : b?.next
        }
        return a
    }
}
