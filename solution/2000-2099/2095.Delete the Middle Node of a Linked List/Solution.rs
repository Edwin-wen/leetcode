// ============================================================================
// 2095. 删除链表的中间节点 - 方法一：快慢指针
//
// 【题目描述】
// 给你一个链表的头节点 head 。删除 链表的 中间节点 ，并返回修改后的链表的头节点 head 。
//
// 长度为 n 链表的中间节点是从头数起第 ⌊n / 2⌋ 个节点（下标从 0 开始），其中 ⌊x⌋ 表示小于或等于 x 的最大整数。
//
// - 对于 n = 1、2、3、4 和 5 的情况，中间节点的下标分别是 0、1、1、2 和 2 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,3,4,7,1,2,6]
// 输出：[1,3,4,1,2,6]
// 解释：
// 上图表示给出的链表。节点的下标分别标注在每个节点的下方。
// 由于 n = 7 ，值为 7 的节点 3 是中间节点，用红色标注。
// 返回结果为移除节点后的新链表。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4]
// 输出：[1,2,4]
// 解释：
// 上图表示给出的链表。
// 对于 n = 4 ，值为 3 的节点 2 是中间节点，用红色标注。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [2,1]
// 输出：[2]
// 解释：
// 上图表示给出的链表。
// 对于 n = 2 ，值为 1 的节点 1 是中间节点，用红色标注。
// 值为 2 的节点 0 是移除节点 1 后剩下的唯一一个节点。
//
// 提示：
//
// - 链表中节点的数目在范围 [1, 10^5] 内
//
// - 1 <= Node.val <= 10^5
//
// 【算法思路】
// 1. 要删除下标为 floor(n / 2) 的中间节点，需要定位到它的前驱节点。引入虚拟头节点 dummy 指向 head，可统一处理链表长度为 1（删除头节点）的边界情况。
// 2. 令 slow 从 dummy 出发，fast 从 head 出发，每次 slow 走 1 步、fast 走 2 步；当 fast 为空或 fast.next 为空时循环终止，此时 slow 恰好停在中间节点的前驱，执行 slow.next = slow.next.next 即可删除中间节点。
//
// 【图示推演】
// 链表: dummy -> 1 -> 3 -> 4 -> 7 -> 1 -> 2 -> 6
//   初始: slow=dummy, fast=1
//   步1:  slow=1,     fast=4
//   步2:  slow=3,     fast=1(索引4)
//   步3:  slow=4,     fast=6 (fast.next==null 停止)
//   删除 slow.next (节点 7): 4 -> 1 -> 2 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，快慢指针一次遍历定位中间节点。
// 空间复杂度：O(1)，仅使用常数指针变量。
//
// 【语言实现说明】
// 受 Rust 借用检查器限制（不可同时持有同一链表的可变与不可变引用），先用不可变引用快指针统计慢指针步数 slow，再在第二遍用可变引用前进 slow 步删除中间节点。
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
    pub fn delete_middle(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        let mut slow = 0;
        let mut fast = head.as_ref();

        // 第一遍：仅用不可变引用 fast 每次跳两步，统计中间节点下标 slow
        while let Some(node) = fast {
            if node.next.is_none() {
                break;
            }
            slow += 1;
            fast = node.next.as_ref().unwrap().next.as_ref();
        }

        let mut dummy = Some(Box::new(ListNode { val: 0, next: head }));
        let mut cur = dummy.as_mut();

        // 第二遍：借助 dummy 可变引用前进 slow 步到达待删节点前驱
        for _ in 0..slow {
            cur = cur.unwrap().next.as_mut();
        }

        let node = cur.unwrap();
        // 摘除中间节点并将后继接回
        node.next = node.next.as_mut().unwrap().next.take();

        dummy.unwrap().next
    }
}
