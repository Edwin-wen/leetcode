// ============================================================================
// 25. K 个一组翻转链表 - 方法一：模拟
//
// 【题目描述】
// 给你链表的头节点 head ，每 k 个节点一组进行翻转，请你返回修改后的链表。
//
// k 是一个正整数，它的值小于或等于链表的长度。如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。
//
// 你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 2
// 输出：[2,1,4,3,5]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 3
// 输出：[3,2,1,4,5]
//
// 提示：
//
// - 链表中的节点数目为 n
//
// - 1 <= k <= n <= 5000
//
// - 0 <= Node.val <= 1000
//
// 进阶：你可以设计一个只用 O(1) 额外内存空间的算法解决此问题吗？
//
// 【算法思路】
// 引入虚拟头节点 dummy，令 pre 始终指向待翻转分组的前驱节点。
// 每轮从 pre 出发向后探测 k 步定位当前组尾节点 cur：若途中遇到空指针说明不足 k 个，保持原序直接返回 dummy->next。
// 若凑满 k 个，则记录组头 node 与下一组入口 nxt，断开 cur->next 后翻转该段，并将翻转后的新头接回 pre->next、原组头 node（现为组尾）接向 nxt，最后令 pre = node。
//
// 【图示推演】
// dummy -> 1 -> 2 -> 3 -> 4 -> 5, k = 2   (pre = dummy)
//   1) 探测 k=2 步: cur = 2, 记录 node = 1, nxt = 3
//   2) 断开并翻转 [1->2]: 得到 2 -> 1
//   3) 重接: pre->next = 2, node(1)->next = nxt(3) => dummy->2->1->3->4->5
//   4) 推进 pre = 1, 下一轮翻转 [3->4], 最后剩余 [5] 不足 2 个直接返回
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在探测阶段与翻转阶段各被访问常数次。
// 空间复杂度：O(1)，仅使用有限个指针变量完成原地链表翻转。
//
// 【语言实现说明】
// Rust 版本用所有权拆段实现模拟：探测 k-1 步定位当前组第 k 个节点并 take() 出后续链表，翻转当前段后再沿链表走到段尾作为新的 pre。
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
    pub fn reverse_k_group(head: Option<Box<ListNode>>, k: i32) -> Option<Box<ListNode>> {
        // 所有权迭代翻转链表辅助函数
        fn reverse(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
            let mut head = head;
            let mut pre = None;
            while let Some(mut node) = head {
                head = node.next.take();
                node.next = pre.take();
                pre = Some(node);
            }
            pre
        }

        let mut dummy = Some(Box::new(ListNode::new(0)));
        let mut pre = &mut dummy;
        let mut cur = head;
        while cur.is_some() {
            let mut q = &mut cur;
            // 从 cur 出发再走 k - 1 步定位第 k 个节点 q
            for _ in 0..k - 1 {
                if q.is_none() {
                    break;
                }
                q = &mut q.as_mut().unwrap().next;
            }
            // 若不足 k 个节点，将剩余链表原样接回 pre 后直接返回
            if q.is_none() {
                pre.as_mut().unwrap().next = cur;
                return dummy.unwrap().next;
            }

            // 使用 take() 切下第 k 个节点之后的剩余链表 b，隔离当前组
            let b = q.as_mut().unwrap().next.take();
            pre.as_mut().unwrap().next = reverse(cur);
            // 翻转后将 pre 顺着已接上的翻转段走到末尾，准备处理下一组
            while pre.is_some() && pre.as_mut().unwrap().next.is_some() {
                pre = &mut pre.as_mut().unwrap().next;
            }
            cur = b;
        }
        dummy.unwrap().next
    }
}
