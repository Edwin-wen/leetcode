// ============================================================================
// 876. 链表的中间结点 - 方法一：快慢指针
//
// 【题目描述】
// 给你单链表的头结点 head ，请你找出并返回链表的中间结点。
//
// 如果有两个中间结点，则返回第二个中间结点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[3,4,5]
// 解释：链表只有一个中间结点，值为 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5,6]
// 输出：[4,5,6]
// 解释：该链表有两个中间结点，值分别为 3 和 4 ，返回第二个结点。
//
// 提示：
//
// - 链表的结点数范围是 [1, 100]
//
// - 1 <= Node.val <= 100
//
// 【算法思路】
// 定义快慢指针 fast 和 slow，初始均指向链表头结点 head。
// 每轮循环中，快指针 fast 前进两步，慢指针 slow 前进一步；当 fast 为空或 fast.next 为空时循环终止。
// 由于快指针速度是慢指针的两倍，当快指针到达链表末尾时，慢指针恰好停在中间结点（偶数长度时恰好停在第二个中间结点）。
//
// 【图示推演】
// 示例（偶数长度）：1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
// 初始：slow=1, fast=1
// 第1步：slow=2, fast=3
// 第2步：slow=3, fast=5
// 第3步：slow=4, fast=null（循环结束）
// 返回 slow = 节点 4（第二个中间结点）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为链表长度，只需遍历一次链表。
// - 空间复杂度：O(1)，仅使用两个指针变量。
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
    pub fn middle_node(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        // 使用不可变引用初始化快慢指针
        let mut slow = &head;
        let mut fast = &head;
        // 快指针每次推进两步，慢指针推进一步
        while fast.is_some() && fast.as_ref().unwrap().next.is_some() {
            slow = &slow.as_ref().unwrap().next;
            fast = &fast.as_ref().unwrap().next.as_ref().unwrap().next;
        }
        // 克隆并返回慢指针指向的中间子链表
        slow.clone()
    }
}
