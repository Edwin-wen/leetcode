// ============================================================================
// 92. 反转链表 II：一次遍历就地反转
//
// 【题目描述】
// 给你单链表的头指针 head 和两个整数 left 和 right ，其中 left 。请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], left = 2, right = 4
// 输出：[1,4,3,2,5]
//
// 示例 2：
//
// 输入：head = [5], left = 1, right = 1
// 输出：[5]
//
// 提示：
//
// - 链表中节点数目为 n
//
// - 1
//
// - -500
//
// - 1
//
// 进阶： 你可以使用一趟扫描完成反转吗？
//
// 【算法思路】
// 引入虚拟头节点 dummy 指向 head 以统一处理 left == 1（头节点参与反转）的边界情况。先让 pre 从 dummy 出发前进 left - 1 步，停在待反转区间的前驱节点位置。
// 记录区间前驱 p = pre 与原区间首节点 q = pre.next（反转后它将成为区间尾节点），随后从 cur = q 开始执行 right - left + 1 次标准的链表指针翻转，最后令 p.next 指向反转后的新头 pre、q.next 指向剩余未反转段的首节点 cur。
//
// 【图示推演】
// 示例：head = [1, 2, 3, 4, 5], left = 2, right = 4
// 1) 定位前驱：dummy -> 1(p) -> 2(q,cur) -> 3 -> 4 -> 5
// 2) 翻转 3 个节点 (2->3->4 变成 4->3->2)：
//    翻转后 pre = 4（新区间头）, cur = 5（后继段头）
// 3) 重新接线：
//    p.next = pre (1 -> 4),  q.next = cur (2 -> 5)
// 最终链表：1 -> 4 -> 3 -> 2 -> 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，一趟遍历完成定位与反转；空间复杂度：O(1)。
//
// 【语言实现说明】
// Rust 版本采用「头插法」配合所有权 take()：将 pre 停在第 left - 1 个节点，先拆下第 left 个节点起的所有权 cur，然后循环 right - left + 1 次把 cur 的首节点逐个头插到 pre.next 位置，最后再把 pre 走到新段尾部接回剩余的 cur。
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
    pub fn reverse_between(
        head: Option<Box<ListNode>>,
        left: i32,
        right: i32,
    ) -> Option<Box<ListNode>> {
        // 构造虚拟头节点 dummy 统一处理 left == 1 的情况
        let mut dummy = Some(Box::new(ListNode { val: 0, next: head }));
        let mut pre = &mut dummy;
        for _ in 1..left {
            pre = &mut pre.as_mut().unwrap().next;
        }
        // 拆下待反转段起点的所有权 cur，准备逐个头插
        let mut cur = pre.as_mut().unwrap().next.take();
        // 依次将区间内每个节点取下并头插到 pre 之后，实现反转
        for _ in 0..right - left + 1 {
            let mut next = cur.as_mut().unwrap().next.take();
            cur.as_mut().unwrap().next = pre.as_mut().unwrap().next.take();
            pre.as_mut().unwrap().next = cur.take();
            cur = next;
        }
        for _ in 0..right - left + 1 {
            pre = &mut pre.as_mut().unwrap().next;
        }
        // 将已反转区段的尾部连接到未反转的剩余链表 cur
        pre.as_mut().unwrap().next = cur;
        dummy.unwrap().next
    }
}
