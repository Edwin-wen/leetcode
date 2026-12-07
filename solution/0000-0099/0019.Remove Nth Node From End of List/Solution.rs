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
//
// 【语言实现说明】
// Rust 借用规则不允许同时持有同一结点的两个可变引用，本实现先克隆 fast 作为只读引用并前移 n + 1 步（for _ in 0..=n），从而在 while fast.is_some() 结束时使 slow 恰好指向待删结点的前驱。
// ============================================================================

// Definition for singly-linked list.
// #[derive(PartialEq, Eq, Clone, Debug)]
// pub struct ListNode {
//   pub val: i32,
//   pub next: Option<Box<ListNode>>
// }
//
// impl ListNode {
//   #[inline]
//   fn new(val: i32) -> Self {
//     ListNode {
//       next: None,
//       val
//     }
//   }
// }
impl Solution {
    pub fn remove_nth_from_end(head: Option<Box<ListNode>>, n: i32) -> Option<Box<ListNode>> {
        // 使用虚拟头结点 dummy 避免删除首结点时的特判
        let mut dummy = Some(Box::new(ListNode { val: 0, next: head }));
        let mut slow = &mut dummy;
        let mut fast = &slow.clone();
        // 只读快指针先行 n + 1 步，以便循环条件使用 fast.is_some()
        for _ in 0..=n {
            fast = &fast.as_ref().unwrap().next;
        }
        // 快慢指针同步走到 fast 为 None，slow 停在待删结点前驱
        while fast.is_some() {
            fast = &fast.as_ref().unwrap().next;
            slow = &mut slow.as_mut().unwrap().next;
        }
        // 利用 take() 接管所有权并跳过倒数第 n 个结点
        slow.as_mut().unwrap().next = slow.as_mut().unwrap().next.as_mut().unwrap().next.take();
        dummy.unwrap().next
    }
}
