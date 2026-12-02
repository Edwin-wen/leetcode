// ============================================================================
// 1290. 二进制链表转整数 - 方法一：一次遍历 + 位运算
// 【算法思路】
// 链表从表头到表尾依次给出二进制数从高位到低位的每一位，且节点数不超过 30（不会超出 32 位有符号整数范围）。
// 初始化十进制结果 ans = 0，遍历链表时每经过一个节点，将 ans 左移一位（等价于乘 2）再按位或上当前节点值 val。
// 遍历完成后 ans 即为对应的十进制整数，无需额外空间存储各位。
// 【图示推演】
// 示例 1：head = [1, 0, 1]，初始 ans = 0
//   节点 1：ans = (0 << 1) | 1 = 1  (二进制 1)
//   节点 0：ans = (1 << 1) | 0 = 2  (二进制 10)
//   节点 1：ans = (2 << 1) | 1 = 5  (二进制 101)
//   遍历结束，返回 5
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度；空间复杂度：O(1)。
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
    pub fn get_decimal_value(mut head: Option<Box<ListNode>>) -> i32 {
        // 初始化累积的十进制结果
        let mut ans = 0;
        while let Some(node) = head {
            // 左移一位并按位或入当前节点的值
            ans = (ans << 1) | node.val;
            // 所有权移动到下一个节点继续遍历
            head = node.next;
        }
        ans
    }
}
