// ============================================================================
// 61. 旋转链表 - 方法一：快慢指针 + 链表拼接
//
// 【题目描述】
// 给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 2
// 输出：[4,5,1,2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [0,1,2], k = 4
// 输出：[2,0,1]
//
// 提示：
//
// - 链表中节点的数目在范围 [0, 500] 内
//
// - -100 <= Node.val <= 100
//
// - 0 <= k <= 2 * 10^9
//
// 【算法思路】
// 链表长度为 n 时，向右旋转 k 个位置等价于旋转 k % n 个位置。
// 当节点数小于 2 或 k % n == 0 时链表结构不变；否则需要把倒数第 k 个节点作为新头节点。
// 先遍历统计总长度 n，再让快指针先走 k 步，随后快慢指针同步前进直到快指针到达尾节点。
// 此时慢指针恰好位于新头节点的前驱，断开 slow->next 并把尾节点连向原头节点即可。
//
// 【图示推演】
// 以 head = [1, 2, 3, 4, 5], k = 2 为例（n = 5, k % n = 2）：
// 1. 快指针先走 2 步：slow -> 1, fast -> 3
// 2. 同步走到尾节点：slow -> 3, fast -> 5
// 3. 记录 ans = 4，断开 3 -> None，连接 5 -> 1
// 4. 结果链表：4 -> 5 -> 1 -> 2 -> 3 -> None
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多遍历链表两次；空间复杂度：O(1)，仅使用常数个指针变量。
//
// 【语言实现说明】
// 受限于 Rust 借用检查（同一时刻不能持有两个指向链表的可变引用），本实现不采用快慢双指针，而是先求长度 n，再单次向前走 n - k - 1 步定位断点，通过 take() 拆出新头链表并遍历至其末尾拼接原前半段。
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
    pub fn rotate_right(mut head: Option<Box<ListNode>>, mut k: i32) -> Option<Box<ListNode>> {
        // 空链表或 k == 0 时无需旋转，直接返回
        if head.is_none() || k == 0 {
            return head;
        }
        // 只读遍历统计链表总长度 n
        let n = {
            let mut cur = &head;
            let mut res = 0;
            while cur.is_some() {
                cur = &cur.as_ref().unwrap().next;
                res += 1;
            }
            res
        };
        // 取模化简移动步数，若有效步数为 0 则直接返回
        k = k % n;
        if k == 0 {
            return head;
        }

        let mut cur = &mut head;
        // 单指针前进 n - k - 1 步，停在新尾节点处
        for _ in 0..n - k - 1 {
            cur = &mut cur.as_mut().unwrap().next;
        }
        // 利用 take() 拆出后半段作为新头节点 res，同时截断新尾
        let mut res = cur.as_mut().unwrap().next.take();
        cur = &mut res;
        // 沿新链表走到末尾空位，将原前半段 head 拼接上去
        while cur.is_some() {
            cur = &mut cur.as_mut().unwrap().next;
        }
        *cur = head.take();
        res
    }
}
