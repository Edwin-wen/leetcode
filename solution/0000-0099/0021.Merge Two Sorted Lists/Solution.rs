// ============================================================================
// 21. 合并两个有序链表 - 方法一：递归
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
// 两条链表均已按非递减排列，合并结果的下一个节点必然是当前两条链表头节点中的较小者。
// 选定较小头节点后，剩余部分依然是两条有序链表，与原问题完全同构，因此可用递归求解：
// 每次把较小头节点的 next 指向「剩余两表递归合并后的新头」，当任一链表为空时直接返回另一条链表。
//
// 【图示推演】
// l1: 1 -> 2 -> 4,  l2: 1 -> 3 -> 4
//   merge(1,1): l1.val <= l2.val 选 l1(1) -> merge(2, 1)
//   merge(2,1): l2.val <  l1.val 选 l2(1) -> merge(2, 3)
//   merge(2,3): l1.val <= l2.val 选 l1(2) -> merge(4, 3)
//   ... 触底返回 null 后逐层回溯串联: 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，每次递归至少消耗一个节点，共调用 m + n 次。
// 空间复杂度：O(m + n)，递归调用栈的深度最多为两条链表长度之和。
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
        list1: Option<Box<ListNode>>,
        list2: Option<Box<ListNode>>,
    ) -> Option<Box<ListNode>> {
        // 模式匹配处理两链表为空与非空的所有组合边界
        match (list1, list2) {
            (None, None) => None,
            (Some(list), None) => Some(list),
            (None, Some(list)) => Some(list),
            (Some(mut list1), Some(mut list2)) => {
                // 所有权拆箱后比较节点值，较小者留在当前位置
                if list1.val < list2.val {
                    // 将 list2 重新装回 Option 传入递归并更新 list1.next
                    list1.next = Self::merge_two_lists(list1.next, Some(list2));
                    Some(list1)
                } else {
                    // 将 list1 重新装回 Option 传入递归并更新 list2.next
                    list2.next = Self::merge_two_lists(Some(list1), list2.next);
                    Some(list2)
                }
            }
        }
    }
}
