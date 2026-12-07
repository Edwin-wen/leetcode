// ============================================================================
// 23. 合并 K 个升序链表 - 方法一：优先队列（小根堆）
//
// 【题目描述】
// 给你一个链表数组，每个链表都已经按升序排列。
//
// 请你将所有链表合并到一个升序链表中，返回合并后的链表。
//
// 示例 1：
//
// 输入：lists = [[1,4,5],[1,3,4],[2,6]]
// 输出：[1,1,2,3,4,4,5,6]
// 解释：链表数组如下：
// [
// 1->4->5,
// 1->3->4,
// 2->6
// ]
// 将它们合并到一个有序链表中得到。
// 1->1->2->3->4->4->5->6
//
// 示例 2：
//
// 输入：lists = []
// 输出：[]
//
// 示例 3：
//
// 输入：lists = [[]]
// 输出：[]
//
// 提示：
//
// - k == lists.length
//
// - 0 <= k <= 10^4
//
// - 0 <= lists[i].length <= 500
//
// - -10^4 <= lists[i][j] <= 10^4
//
// - lists[i] 按 升序 排列
//
// - lists[i].length 的总和不超过 10^4
//
// 【算法思路】
// 任意时刻，合并结果链表的下一个节点只可能是当前尚未耗尽的各条链表头节点之一。
// 使用小根堆维护至多 k 个候选头节点，初始将所有非空链表的头节点入堆。
// 每次从堆顶弹出值最小的节点接到结果链表尾部，若该节点存在后继则将其后继入堆，直到堆为空。
//
// 【图示推演】
// lists = [[1,4,5], [1,3,4], [2,6]]
//   初始入堆: pq = {1(表0), 1(表1), 2(表2)}
//   pop 1(表0) -> 接入结果[1],   入堆 4 -> pq = {1(表1), 2, 4}
//   pop 1(表1) -> 接入结果[1,1], 入堆 3 -> pq = {2, 3, 4}
//   pop 2(表2) -> 接入结果[1,1,2], 入堆 6 -> pq = {3, 4, 6} ...
//   最终串成完整升序链表: 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n log k)，其中 n 为所有链表节点总数，k 为链表条数，每个节点进出堆各一次。
// 空间复杂度：O(k)，小根堆中同时至多保存 k 条链表的当前头节点。
//
// 【语言实现说明】
// Rust 的 BinaryHeap 默认为大根堆，代码中为 ListNode 实现了反转的 Ord 比较以模拟小根堆，并逐节点新建 Box 节点串联结果。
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
use std::cmp::Ordering;
use std::collections::BinaryHeap;

impl PartialOrd for ListNode {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        Some(self.cmp(other))
    }
}
// 反转比较顺序，使标准库大根堆 BinaryHeap 表现为小根堆
impl Ord for ListNode {
    fn cmp(&self, other: &Self) -> Ordering {
        self.val.cmp(&other.val).reverse()
    }
}
impl Solution {
    pub fn merge_k_lists(lists: Vec<Option<Box<ListNode>>>) -> Option<Box<ListNode>> {
        // 过滤空链表并一次性收集建堆
        let mut pq = lists
            .into_iter()
            .filter_map(|head| head)
            .collect::<BinaryHeap<_>>();
        let mut head = None;
        let mut cur = &mut head;
        // 不断弹出堆顶最小节点并追加新节点到结果链表末尾
        while let Some(node) = pq.pop() {
            cur = &mut cur.insert(Box::new(ListNode::new(node.val))).next;
            // 若弹出节点还有后继链表，将其所有权推入堆中
            if let Some(next) = node.next {
                pq.push(next);
            }
        }
        head
    }
}
