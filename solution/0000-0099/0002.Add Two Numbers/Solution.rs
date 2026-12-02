// ============================================================================
// 2. 两数相加 - 方法一：模拟
//
// 【算法思路】
// 链表按逆序存放各位数字（表头为最低位），正好与小学竖式加法从低位到高位的计算顺序一致。
// 使用哑节点 dummy 简化结果链表的头插处理，并维护进位变量 carry。只要 l1、l2 尚未走完或仍有进位 carry，就取出两链当前位（为空则按 0 处理）与 carry 相加。
// 和的个位 s % 10 写入新节点并挂到结果链表尾部，新进位 s / 10 传给下一位，直至两条链表与进位均处理完毕。
//
// 【图示推演】
// 示例：l1 = [2 -> 4 -> 3], l2 = [5 -> 6 -> 4] (表示 342 + 465)
// step 1: 2 + 5 + 0 = 7  -> 节点 7, carry = 0
// step 2: 4 + 6 + 0 = 10 -> 节点 0, carry = 1
// step 3: 3 + 4 + 1 = 8  -> 节点 8, carry = 0
// 结果：dummy -> 7 -> 0 -> 8 (即 807)
//
// 【复杂度分析】
// - 时间复杂度：O(max(m, n))，m 和 n 分别为两链表的长度，需遍历至多 max(m, n) + 1 步。
// - 空间复杂度：O(1)，除返回值链表外仅使用常数级额外变量。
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
    pub fn add_two_numbers(
        mut l1: Option<Box<ListNode>>,
        mut l2: Option<Box<ListNode>>,
    ) -> Option<Box<ListNode>> {
        // 哑节点 dummy，cur 持有尾部可变引用
        let mut dummy = Some(Box::new(ListNode::new(0)));
        let mut cur = &mut dummy;
        let mut sum = 0;
        // sum 复用为上一位的进位，非零时继续处理最高位
        while l1.is_some() || l2.is_some() || sum != 0 {
            if let Some(node) = l1 {
                sum += node.val;
                l1 = node.next;
            }
            if let Some(node) = l2 {
                sum += node.val;
                l2 = node.next;
            }
            // 写入当前位 sum % 10 的新节点并将 cur 移至新尾部
            cur.as_mut().unwrap().next = Some(Box::new(ListNode::new(sum % 10)));
            cur = &mut cur.as_mut().unwrap().next;
            // sum 除以 10 保留进位传给下一轮
            sum /= 10;
        }
        dummy.unwrap().next.take()
    }
}
