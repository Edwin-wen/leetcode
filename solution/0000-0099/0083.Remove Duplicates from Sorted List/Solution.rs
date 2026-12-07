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
//
// 【语言实现说明】
// Rust 实现采用带值域外哨兵（i32::MAX）的虚拟头节点 dummy 与尾指针 p，逐个通过 take() 拆下原链表节点，仅当 node.val != p.val 时才将其接入结果链表尾部。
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
    pub fn delete_duplicates(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        // 构造值为 i32::MAX 的哨兵节点 dummy，确保首节点必然能通过比对
        let mut dummy = Some(Box::new(ListNode::new(i32::MAX)));
        let mut p = &mut dummy;

        let mut current = head;
        while let Some(mut node) = current {
            // 拆下当前节点后继的所有权以便独立判断是否接入结果链
            current = node.next.take();
            // 与保留链尾节点值不同时才保留该节点，自动过滤后续重复节点
            if p.as_mut().unwrap().val != node.val {
                p.as_mut().unwrap().next = Some(node);
                // 推进尾指针 p 到新接入的节点
                p = &mut p.as_mut().unwrap().next;
            }
        }
        dummy.unwrap().next
    }
}
