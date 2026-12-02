// ============================================================================
// 206. 反转链表 - 方法二：递归反转
//
// 【算法思路】
// 递归终止条件为链表为空或仅有一个节点（head == null || head.next == null），此时直接返回 head 作为新头节点。
// 先递归反转 head.next 开始的子链表，得到新的链表头 ans；此时原 head.next 已成为反转后子链表的尾节点。
// 令 head.next.next = head 将 head 接到新尾之后，并断开 head.next = null 防止产生环。
//
// 【图示推演】
// 例：1 -> 2 -> 3 -> null
//   递归至最深层：3 无后继，返回 ans = 3
//   回溯到 2：2.next(3).next = 2, 2.next = null  => 3 -> 2 -> null
//   回溯到 1：1.next(2).next = 1, 1.next = null  => 3 -> 2 -> 1 -> null
//   返回 ans = 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，递归深度为链表长度 n。
// 空间复杂度：O(n)，递归调用栈占用 O(n) 空间。
//
// 【语言实现说明】
// Rust 版本采用尾递归辅助函数 rev(pre, cur) 自顶向下翻转指针，逻辑上等价于用递归栈模拟双指针迭代。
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
    // 尾递归函数：pre 为已反转前缀，cur 为待处理后缀
    fn rev(pre: Option<Box<ListNode>>, cur: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        match cur {
            // 后缀为空时 pre 即完整反转后的新头节点
            None => pre,
            Some(mut node) => {
                // 取出 cur 的后继，把 cur.next 指回 pre 后尾递归进入下一层
                let next = node.next;
                node.next = pre;
                Self::rev(Some(node), next)
            }
        }
    }

    pub fn reverse_list(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        Self::rev(None, head)
    }
}
