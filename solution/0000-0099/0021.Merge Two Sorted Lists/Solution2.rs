// ============================================================================
// 21. 合并两个有序链表 - 方法二：迭代
//
// 【题目描述】
// 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：l1 = [1,2,4], l2 = [1,3,4]
// 输出：[1,1,2,3,4,4]
//
// 示例 2：
//
// 输入：l1 = [], l2 = []
// 输出：[]
//
// 示例 3：
//
// 输入：l1 = [], l2 = [0]
// 输出：[0]
//
// 提示：
//
// - 两个链表的节点数目范围是 [0, 50]
//
// - -100
//
// - l1 和 l2 均按 非递减顺序 排列
//
// 【算法思路】
// 使用虚拟头节点 dummy 钉住结果链表起点，并用尾指针 curr 维护当前已合并部分的末尾。
// 当两条链表均非空时，比较两链表当前头节点的值，将较小节点接到 curr 之后并前移对应链表指针与 curr。
// 循环结束后至多还有一条链表非空，直接将其整段接到 curr->next，返回 dummy->next 即可。
//
// 【图示推演】
// dummy -> null (curr = dummy) | l1: [1,2,4], l2: [1,3,4]
//   step1: 1 <= 1, 接 l1(1), dummy -> 1,          l1=[2,4], l2=[1,3,4]
//   step2: 2 >  1, 接 l2(1), dummy -> 1 -> 1,     l1=[2,4], l2=[3,4]
//   step3: 2 <= 3, 接 l1(2), dummy -> 1 -> 1 -> 2, l1=[4],  l2=[3,4]
//   ... 某条耗尽后拼接剩余尾部 -> 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两链表长度，每个节点恰好访问一次。
// 空间复杂度：O(1)，仅使用常数个指针变量。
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
    pub fn merge_two_lists(
        mut list1: Option<Box<ListNode>>,
        mut list2: Option<Box<ListNode>>,
    ) -> Option<Box<ListNode>> {
        // 构建栈上哑节点作为新链表头部，cur 持有其可变借用
        let mut new_list = ListNode::new(0);
        let mut cur = &mut new_list;
        // 两链表均有节点时循环剥离并连接较小头节点
        while list1.is_some() && list2.is_some() {
            let (l1, l2) = (list1.as_deref_mut().unwrap(), list2.as_deref_mut().unwrap());
            // 取下较小节点的后继避免所有权冲突，再把节点移入 cur.next
            if l1.val < l2.val {
                let next = l1.next.take();
                cur.next = list1.take();
                list1 = next;
            } else {
                let next = l2.next.take();
                cur.next = list2.take();
                list2 = next;
            }
            cur = cur.next.as_deref_mut().unwrap();
        }
        // 任一链表为空后，将另一条剩余所有权直接赋给 cur.next
        cur.next = list1.or(list2);
        new_list.next
    }
}
