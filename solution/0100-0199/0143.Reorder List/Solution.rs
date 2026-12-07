// ============================================================================
// 143. 重排链表：双端队列（VecDeque）辅助重排
//
// 【题目描述】
// 给定一个单链表 L 的头节点 head ，单链表 L 表示为：
//
// L_0 → L_1 → … → L_n - 1 → L_n
//
// 请将其重新排列后变为：
//
// L_0 → L_n → L_1 → L_n - 1 → L_2 → L_n - 2 → …
//
// 不能只是单纯的改变节点内部的值，而是需要实际的进行节点交换。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4]
// 输出：[1,4,2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[1,5,2,4,3]
//
// 提示：
//
// - 链表的长度范围为 [1, 5 * 10^4]
//
// - 1 <= node.val <= 1000
//
// 【算法思路】
// 由于 Rust 单链表使用 Option<Box<ListNode>> 独占所有权，不易直接做双指针原地切分反转。
// 本实现保留头节点不动，将其后继所有节点按顺序拆下存入双端队列 VecDeque 中；
// 随后按「先队尾、后队首」的交替顺序逐个弹出节点，重新串接到结果链表尾部。
//
// 【图示推演】
// 以 head = [1, 2, 3, 4, 5] 为例：
// 1. 保留 1，其余节点入队：deque = [2, 3, 4, 5], tail -> 1.next
// 2. 交替从队尾/队首弹出并挂接：
//    flag=false -> pop_back(5)  -> 1->5
//    flag=true  -> pop_front(2) -> 1->5->2
//    flag=false -> pop_back(4)  -> 1->5->2->4
//    flag=true  -> pop_front(3) -> 1->5->2->4->3
//
// 【复杂度分析】
// 时间复杂度：O(n)，节点入队与出队各遍历一次。
// 空间复杂度：O(n)，双端队列存储 n - 1 个链表节点。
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
use std::collections::VecDeque;
impl Solution {
    pub fn reorder_list(head: &mut Option<Box<ListNode>>) {
        // 保留首个节点作为最终表头，tail 指向后续待接续的 next 槽位
        let mut tail = &mut head.as_mut().unwrap().next;
        let mut head = tail.take();
        let mut deque = VecDeque::new();
        // 通过 take() 逐个转移节点所有权并顺序放入双端队列
        while head.is_some() {
            let next = head.as_mut().unwrap().next.take();
            deque.push_back(head);
            head = next;
        }
        let mut flag = false;
        // 交替从队尾（Ln, Ln-1...）和队首（L1, L2...）取节点重建链表
        while !deque.is_empty() {
            *tail = if flag {
                deque.pop_front().unwrap()
            } else {
                deque.pop_back().unwrap()
            };
            // 推进尾指针到刚接上的节点，准备挂接下一节点
            tail = &mut tail.as_mut().unwrap().next;
            flag = !flag;
        }
    }
}
