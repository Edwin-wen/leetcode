// ============================================================================
// 445. 两数相加 II - 方法一：链表翻转
//
// 【题目描述】
// 给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
//
// 你可以假设除了数字 0 之外，这两个数字都不会以零开头。
//
// 示例1：
//
// [图示见题面]
//
// 输入：l1 = [7,2,4,3], l2 = [5,6,4]
// 输出：[7,8,0,7]
//
// 示例2：
//
// 输入：l1 = [2,4,3], l2 = [5,6,4]
// 输出：[8,0,7]
//
// 示例3：
//
// 输入：l1 = [0], l2 = [0]
// 输出：[0]
//
// 提示：
//
// - 链表的长度范围为 [1, 100]
//
// - 0 <= node.val <= 9
//
// - 输入数据保证链表代表的数字无前导 0
//
// 进阶：如果输入链表不能翻转该如何解决？
//
// 【算法思路】
// 链表高位在前而加法需从最低位开始进位，因此先分别翻转两条输入链表 l1 与 l2，使个位对齐在链表头部。
// 随后按位同步遍历两条翻转后的链表并维护进位 sum，依次生成新节点尾插到结果链表中，直到两链表均耗尽且进位为 0。
// 最后将得到的结果链表再翻转一次，恢复高位在前的顺序并返回。
//
// 【图示推演】
// 以 l1 = [7, 2, 4, 3], l2 = [5, 6, 4] 为例：
// 1) 翻转输入: l1 -> [3, 4, 2, 7], l2 -> [4, 6, 5]
// 2) 逐位相加: 3+4=7 -> 4+6=10(写0进1) -> 2+5+1=8 -> 7(无进位)，得 [7, 0, 8, 7]
// 3) 翻转结果: [7, 0, 8, 7] -> [7, 8, 0, 7]
//
// 【复杂度分析】
// 时间复杂度：O(max(m, n))，三次翻转与一次相加均为线性遍历。
// 空间复杂度：O(1)，原地翻转链表指针，不计入返回链表空间时仅用常数额外变量。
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
    // 迭代翻转单链表，将原链表指针逐个反向链接
    fn reverse(mut head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        let mut pre = None;
        while let Some(mut node) = head {
            let next = node.next.take();
            node.next = pre.take();
            pre = Some(node);
            head = next;
        }
        pre
    }

    pub fn add_two_numbers(
        mut l1: Option<Box<ListNode>>,
        mut l2: Option<Box<ListNode>>,
    ) -> Option<Box<ListNode>> {
        // 先将 l1 和 l2 翻转，使低位位于链表头部便于对齐相加
        l1 = Self::reverse(l1);
        l2 = Self::reverse(l2);
        let mut dummy = Some(Box::new(ListNode::new(0)));
        let mut cur = &mut dummy;
        let mut sum = 0;
        while l1.is_some() || l2.is_some() || sum != 0 {
            if let Some(node) = l1 {
                sum += node.val;
                l1 = node.next;
            }
            if let Some(node) = l2 {
                sum += node.val;
                l2 = node.next;
            }
            // 计算当前位并尾插到结果链表，更新进位 sum /= 10
            cur.as_mut().unwrap().next = Some(Box::new(ListNode::new(sum % 10)));
            cur = &mut cur.as_mut().unwrap().next;
            sum /= 10;
        }
        // 再次翻转结果链表，恢复高位在前的输出格式
        Self::reverse(dummy.unwrap().next.take())
    }
}
