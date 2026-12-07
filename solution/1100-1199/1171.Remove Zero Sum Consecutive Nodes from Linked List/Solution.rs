// ============================================================================
// 1171. 从链表中删去总和值为零的连续节点 - 方法一：前缀和 + 哈希表
//
// 【题目描述】
// 给你一个链表的头节点 head，请你编写代码，反复删去链表中由 总和 值为 0 的连续节点组成的序列，直到不存在这样的序列为止。
//
// 删除完毕后，请你返回最终结果链表的头节点。
//
// 你可以返回任何满足题目要求的答案。
//
// （注意，下面示例中的所有序列，都是对 ListNode 对象序列化的表示。）
//
// 示例 1：
//
// 输入：head = [1,2,-3,3,1]
// 输出：[3,1]
// 提示：答案 [1,2,1] 也是正确的。
//
// 示例 2：
//
// 输入：head = [1,2,3,-3,4]
// 输出：[1,2,4]
//
// 示例 3：
//
// 输入：head = [1,2,3,-3,-2]
// 输出：[1]
//
// 提示：
//
// - 给你的链表中可能有 1 到 1000 个节点。
//
// - 对于链表中的每个节点，节点的值：-1000 <= node.val <= 1000.
//
// 【算法思路】
// 引入哑节点 dummy 指向 head（这样可以从头部开始消去零和段），如果两处前缀和相同，则中间夹着的连续节点和必为 0。
// 第一遍遍历链表，用哈希表 last 记录每个前缀和 s 最后一次出现的节点指针（后出现覆盖先出现）。
// 第二遍从 dummy 出发再次累加前缀和 s，直接将 cur.next 指向 last[s].next，一次性跳过中间和为 0 的所有连续节点。
//
// 【图示推演】
// head = [1, 2, -3, 3, 1]，加上 dummy(0) 后序列为 [0, 1, 2, -3, 3, 1]
// 第一遍扫描前缀和: 0@dummy, 1@node1, 3@node2, 0@node(-3), 3@node3, 4@node1
//   last = {0: node(-3), 1: node1, 3: node3, 4: node1}
// 第二遍扫描:
//   cur=dummy, s=0 -> dummy.next = last[0].next = node3 (跳过 1,2,-3)
//   cur=node3, s=3 -> node3.next = last[3].next = node1
//   cur=node1, s=4 -> node1.next = null -> 结果 [3, 1]
//
// 【复杂度分析】
// 时间复杂度 O(n)，链表仅需两次线性遍历；空间复杂度 O(n)，哈希表存储最多 n+1 个前缀和。
//
// 【语言实现说明】
// 受 Rust 所有权与可变借用规则限制，第一遍只读遍历 dummy 并用 HashMap 记录前缀和到 &ListNode 的引用；第二遍新建 dummy 链表，通过 last.get(&s) 克隆对应节点的 next 指针重建去零和后的结果链表。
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
    pub fn remove_zero_sum_sublists(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        let dummy = Some(Box::new(ListNode { val: 0, next: head }));
        let mut last = std::collections::HashMap::new();
        let mut s = 0;
        let mut p = dummy.as_ref();
        // 第一遍只读遍历原链表，建立前缀和到最后出现节点引用的映射
        while let Some(node) = p {
            s += node.val;
            last.insert(s, node);
            p = node.next.as_ref();
        }

        // 新建结果链表的哑节点以规避原地双可变借用冲突
        let mut dummy = Some(Box::new(ListNode::new(0)));
        let mut q = dummy.as_mut();
        s = 0;
        while let Some(cur) = q {
            s += cur.val;
            // 通过相同前缀和最后节点的 next 克隆续接，跳过中间零和子段
            if let Some(node) = last.get(&s) {
                cur.next = node.next.clone();
            }
            q = cur.next.as_mut();
        }
        dummy.unwrap().next
    }
}
