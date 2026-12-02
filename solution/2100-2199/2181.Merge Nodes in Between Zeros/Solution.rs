// ============================================================================
// 2181. 合并零之间的节点 - 方法一：模拟
// 【算法思路】
// 链表首尾节点均为 0，且不存在连续两个 0。只需一次遍历链表，用变量 s 累加相邻两个 0 之间的所有非零节点值。
// 使用虚拟头节点 dummy 和尾指针 tail 维护结果链表：每当遇到 0 时，创建值为 s 的新节点接到 tail 后方，移动 tail 并将 s 清零，最后返回 dummy.next。
// 【图示推演】
// 以 head = [0, 3, 1, 0, 4, 5, 2, 0] 为例：
// cur=3(≠0) -> s=3
// cur=1(≠0) -> s=4
// cur=0     -> 新建节点(4)接在 tail 后，s 归 0，结果链表: 4
// cur=4,5,2 -> s=4+5+2=11
// cur=0     -> 新建节点(11)接在 tail 后，s 归 0，结果链表: 4 -> 11
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅遍历一次。
// 空间复杂度：O(1)（不计返回的新链表空间，若计入则为 O(n)）。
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
    pub fn merge_nodes(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        // 创建虚拟头节点 dummy 及可变尾引用 tail
        let mut dummy = Box::new(ListNode::new(0));
        let mut tail = &mut dummy;
        let mut s = 0;
        // 跳过首部 0 节点，获取后续链表所有权
        let mut cur = head.unwrap().next;

        while let Some(mut node) = cur {
            if node.val != 0 {
                // 非零节点累加到区间和 s
                s += node.val;
            } else {
                // 遇到 0 节点时将区间和 s 封装为新节点接到 tail 后
                tail.next = Some(Box::new(ListNode::new(s)));
                tail = tail.next.as_mut().unwrap();
                s = 0;
            }
            cur = node.next.take();
        }

        dummy.next
    }
}
