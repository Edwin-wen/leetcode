// ============================================================================
// 82. 删除排序链表中的重复元素 II：一次遍历
//
// 【题目描述】
// 给定一个 已排序 的链表的头节点 head。
//
// 删除原始链表中所有 重复 数字的节点，只留下 不同 的数字。
//
// 返回 已排序 的链表。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,3,4,4,5]
// 输出：[1,2,5]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,1,1,2,3]
// 输出：[2,3]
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
// 已排序链表中相同值的节点必然连续成段。由于头节点本身也可能因重复而被整体删除，引入虚拟头节点 dummy 指向 head，令 pre 始终指向「已确认保留链表的最后一个节点」。
// 使用指针 cur 从 head 出发，每次将 cur 滑动到当前值段的最后一个节点：若 pre.next == cur，说明该值段仅有 1 个节点，将 pre 前移到 cur；否则该值段至少有 2 个节点，直接令 pre.next = cur.next 整段跳过。
//
// 【图示推演】
// 示例：head = [1, 2, 3, 3, 4, 4, 5]
// dummy -> 1 -> 2 -> 3 -> 3 -> 4 -> 4 -> 5
// pre=dummy, cur=1: cur 无后续同值, pre.next==cur -> pre=1, cur=2
// pre=1, cur=2:     cur 无后续同值, pre.next==cur -> pre=2, cur=3
// pre=2, cur=3:     滑至第2个3, pre.next!=cur -> pre.next 指向4, cur=4
// pre=2, cur=4:     滑至第2个4, pre.next!=cur -> pre.next 指向5, cur=5
// pre=2, cur=5:     cur 无后续同值, pre.next==cur -> pre=5, cur=null
// 结果：dummy.next = [1, 2, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点至多被 cur 访问一次；空间复杂度：O(1)。
//
// 【语言实现说明】
// 由于 Rust 所有权机制不便同时持有前驱可变借用和游标滑动，代码改用数值哨兵 pre（初值 101 超出 [-100, 100] 值域）记录上一节点的值，配合 node.next.take() 拆下当前节点并向前探测下一个节点值。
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
    pub fn delete_duplicates(mut head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        // 使用值域外的哨兵节点 101 构造 dummy，pev 指向新链表尾部
        let mut dummy = Some(Box::new(ListNode::new(101)));
        let mut pev = dummy.as_mut().unwrap();
        let mut cur = head;
        let mut pre = 101;
        while let Some(mut node) = cur {
            // 通过 take() 取出剩余链表所有权，避免悬空或双重可变借用
            cur = node.next.take();
            // 若当前值等于前驱值 pre 或等于后继值，则属于重复段需丢弃
            if node.val == pre || (cur.is_some() && cur.as_ref().unwrap().val == node.val) {
                pre = node.val;
            } else {
                pre = node.val;
                // 仅当前后值均不相等时才确认为唯一节点，接入 pev 尾部
                pev.next = Some(node);
                pev = pev.next.as_mut().unwrap();
            }
        }
        dummy.unwrap().next
    }
}
