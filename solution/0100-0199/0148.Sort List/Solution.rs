// ============================================================================
// 148. 排序链表 - 方法一：自顶向下归并排序
//
// 【题目描述】
// 给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [4,2,1,3]
// 输出：[1,2,3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [-1,5,3,4,0]
// 输出：[-1,0,3,4,5]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 5 * 10^4] 内
//
// - -10^5 <= Node.val <= 10^5
//
// 进阶：你可以在 O(n log n) 时间复杂度和常数级空间复杂度下，对链表进行排序吗？
//
// 【算法思路】
// 链表不支持随机访问，最适合采用归并排序以达到 O(n log n) 时间复杂度：
// 1. 递归边界：链表为空或仅有一个节点时已有序，直接返回；
// 2. 寻找中点并切分：初始化 slow = head, fast = head->next，使 slow 停在左半段尾节点，从 slow->next 断开成 l1 和 l2；
// 3. 递归排序 l1、l2，再用哑节点 dummy 线性合并两个有序链表。
//
// 【图示推演】
// 以 head = [4, 2, 1, 3] 为例：
// 切分: [4, 2, 1, 3] -> [4, 2] 和 [1, 3]
// 再分: [4, 2] -> [4] 和 [2] ──合并──> [2, 4]
//       [1, 3] -> [1] 和 [3] ──合并──> [1, 3]
// 最终合并: [2, 4] 与 [1, 3] -> 1 -> 2 -> 3 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，共分治 log n 层，每层找中点与合并合计耗时 O(n)。
// 空间复杂度：O(log n)，主要为递归调用栈深度。
//
// 【语言实现说明】
// 由于 Rust 的 Box<ListNode> 独占所有权机制难以同时持有快慢两个可变/不可变引用，本实现先线性统计链表长度再走 length/2 - 1 步通过 take() 切分右半段，并采用递归 merge 合并（合并过程额外占用 O(n) 递归栈空间）。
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
    pub fn sort_list(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        fn merge(l1: Option<Box<ListNode>>, l2: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
            // 递归归并两个有序链表：每次取出较小表头并递归合并其后继
            match (l1, l2) {
                (None, Some(node)) | (Some(node), None) => Some(node),
                (Some(mut node1), Some(mut node2)) => {
                    if node1.val < node2.val {
                        node1.next = merge(node1.next.take(), Some(node2));
                        Some(node1)
                    } else {
                        node2.next = merge(Some(node1), node2.next.take());
                        Some(node2)
                    }
                }
                _ => None,
            }
        }

        fn sort(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
            // 递归基：空链表或单节点链表直接返回
            if head.is_none() || head.as_ref().unwrap().next.is_none() {
                return head;
            }
            let mut head = head;
            let mut length = 0;
            // Rust 不便用快慢指针同时借用，先扫一遍统计总长度
            let mut cur = &head;
            while cur.is_some() {
                length += 1;
                cur = &cur.as_ref().unwrap().next;
            }
            let mut cur = &mut head;
            for _ in 0..length / 2 - 1 {
                cur = &mut cur.as_mut().unwrap().next;
            }
            // 推进到前一半末尾并用 take() 剥离出后半段链表
            let right = cur.as_mut().unwrap().next.take();

            merge(sort(head), sort(right))
        }
        sort(head)
    }
}
