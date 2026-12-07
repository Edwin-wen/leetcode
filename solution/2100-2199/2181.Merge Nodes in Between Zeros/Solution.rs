// ============================================================================
// 2181. 合并零之间的节点 - 方法一：模拟
// 【题目描述】
// 给你一个链表的头节点 head ，该链表包含由 0 分隔开的一连串整数。链表的 开端 和 末尾 的节点都满足 Node.val == 0 。
//
// 对于每两个相邻的 0 ，请你将它们之间的所有节点合并成一个节点，其值是所有已合并节点的值之和。然后将所有 0 移除，修改后的链表不应该含有任何 0 。
//
// 返回修改后链表的头节点 head 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [0,3,1,0,4,5,2,0]
// 输出：[4,11]
// 解释：
// 上图表示输入的链表。修改后的链表包含：
// - 标记为绿色的节点之和：3 + 1 = 4
// - 标记为红色的节点之和：4 + 5 + 2 = 11
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [0,1,0,3,0,2,2,0]
// 输出：[1,3,4]
// 解释：
// 上图表示输入的链表。修改后的链表包含：
// - 标记为绿色的节点之和：1 = 1
// - 标记为红色的节点之和：3 = 3
// - 标记为黄色的节点之和：2 + 2 = 4
//
// 提示：
//
// - 列表中的节点数目在范围 [3, 2 * 10^5] 内
//
// - 0 <= Node.val <= 1000
//
// - 不 存在连续两个 Node.val == 0 的节点
//
// - 链表的 开端 和 末尾 节点都满足 Node.val == 0
//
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
