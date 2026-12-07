// ============================================================================
// 206. 反转链表 - 方法一：迭代（头插法 / 双指针反转）
//
// 【题目描述】
// 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[5,4,3,2,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2]
// 输出：[2,1]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
//
// 提示：
//
// - 链表中节点的数目范围是 [0, 5000]
//
// - -5000
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
//
// 【算法思路】
// 顺序遍历原链表的每个节点，通过修改 next 指针方向实现原地反转。
// 头插法引入虚拟头节点 dummy，每次取出当前节点 curr（先暂存 next = curr.next 防断链），将 curr 插入 dummy 之后（curr.next = dummy.next; dummy.next = curr）。
// 等价地，也可省略 dummy 直接维护前驱指针 pre，将 curr.next 指向 pre 并整体右移。
//
// 【图示推演】
// 例：1 -> 2 -> 3 -> null（头插法）
//   初始：dummy -> null, curr = 1
//   处理 1：dummy -> 1 -> null, curr = 2
//   处理 2：dummy -> 2 -> 1 -> null, curr = 3
//   处理 3：dummy -> 3 -> 2 -> 1 -> null, curr = null
//   返回 dummy.next 即为 3 -> 2 -> 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问并改指针一次。
// 空间复杂度：O(1)，只使用常数个辅助指针。
//
// 【语言实现说明】
// Rust 版本未使用 dummy 节点，而是直接用 pre 指针配合 take() 转移所有权完成原地双指针反转。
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
    pub fn reverse_list(head: Option<Box<ListNode>>) -> Option<Box<ListNode>> {
        let mut head = head;
        // pre 保存已经反转好的链表前缀头
        let mut pre = None;
        while let Some(mut node) = head {
            // 用 take() 摘下后续节点所有权赋值给 head，防止所有权冲突
            head = node.next.take();
            // 把当前节点指向已反转前缀 pre，并更新 pre 为当前节点
            node.next = pre.take();
            pre = Some(node);
        }
        pre
    }
}
