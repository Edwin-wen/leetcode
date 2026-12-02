// ============================================================================
// 2130. 链表最大孪生和 - 方法一：模拟（数组转存）
// 【算法思路】
// 由于单链表不支持下标随机访问，先顺序遍历链表并将所有节点值存入数组中。
// 在长度为 n 的数组中，下标 i 与 n - 1 - i 互为孪生节点，遍历前一半下标 0 .. n/2 - 1，取 s[i] + s[n - 1 - i] 的最大值即可。
// 【图示推演】
// 以 head = [4, 2, 2, 3] 为例：
//   转存数组 s = [4, 2, 2, 3], n = 4
//   i = 0: s[0] + s[3] = 4 + 3 = 7
//   i = 1: s[1] + s[2] = 2 + 2 = 4 -> 最大孪生和为 7
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为链表的节点数。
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
    pub fn pair_sum(head: Option<Box<ListNode>>) -> i32 {
        let mut arr = Vec::new();
        let mut node = &head;
        while node.is_some() {
            let t = node.as_ref().unwrap();
            // 顺序遍历链表，将所有节点值存入数组 arr
            arr.push(t.val);
            node = &t.next;
        }
        let n = arr.len();
        let mut ans = 0;
        for i in 0..n >> 1 {
            // 枚举前一半下标，更新对称孪生节点之和的最大值
            ans = ans.max(arr[i] + arr[n - 1 - i]);
        }
        // 返回最大孪生和
        ans
    }
}
