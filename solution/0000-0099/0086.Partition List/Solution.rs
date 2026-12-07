// ============================================================================
// 86. 分隔链表：模拟
//
// 【题目描述】
// 给你一个链表的头节点 head 和一个特定值 x ，请你对链表进行分隔，使得所有 小于 x 的节点都出现在 大于或等于 x 的节点之前。
//
// 你应当 保留 两个分区中每个节点的初始相对位置。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,4,3,2,5,2], x = 3
// 输出：[1,2,2,4,3,5]
//
// 示例 2：
//
// 输入：head = [2,1], x = 2
// 输出：[1,2]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 200] 内
//
// - -100
//
// - -200
//
// 【算法思路】
// 维护两条带虚拟头节点的临时链表：l 专门收集节点值严格小于 x 的节点，r 专门收集节点值大于或等于 x 的节点，并分别用尾指针 tl 和 tr 追踪两条链的末尾。
// 顺序遍历原链表，将每个节点依次挂到对应链表尾部，从而天然保持两分区内节点的初始相对顺序。遍历结束后务必将 tr.next 置空以防止成环，再将 tl.next 接到 r.next 完成拼接。
//
// 【图示推演】
// 示例：head = [1, 4, 3, 2, 5, 2], x = 3
// 依次分流节点到 l 链与 r 链：
//   l 链 (val < 3):  dummy_l -> 1 -> 2 -> 2
//   r 链 (val >= 3): dummy_r -> 4 -> 3 -> 5
// 置空大链尾部：5.next = null（断开源先可能指向 2 的指针，防止成环）
// 拼接两链：    2.next = dummy_r.next (4)
// 最终结果：    1 -> 2 -> 2 -> 4 -> 3 -> 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需顺序遍历链表一次；空间复杂度：O(1)，仅复用原有节点。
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
    pub fn partition(head: Option<Box<ListNode>>, x: i32) -> Option<Box<ListNode>> {
        // 分别创建两条分区链的哨兵节点 l 与 r
        let mut l = ListNode::new(0);
        let mut r = ListNode::new(0);
        let mut tl = &mut l;
        let mut tr = &mut r;
        let mut current = head;
        while let Some(mut node) = current {
            // 使用 take() 取出当前节点后继所有权，断开原链连接
            current = node.next.take();
            // 小于 x 的节点所有权移入 tl 尾部，其余移入 tr 尾部
            if node.val < x {
                tl.next = Some(node);
                tl = tl.next.as_mut().unwrap();
            } else {
                tr.next = Some(node);
                tr = tr.next.as_mut().unwrap();
            }
        }
        // 显式置空大值链尾节点（尽管 take 后已为 None，仍保持逻辑对称）
        tr.next = None;
        // 将大值链剩余部分接入小值链末尾
        tl.next = r.next;
        l.next
    }
}
