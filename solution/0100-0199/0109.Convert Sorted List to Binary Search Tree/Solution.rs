// ============================================================================
// 109. 有序链表转换二叉搜索树 - 方法一：链表转数组 + 二分分治
//
// 【题目描述】
// 给定一个单链表的头节点 head ，其中的元素 按升序排序 ，将其转换为 平衡 二叉搜索树。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: head = [-10,-3,0,5,9]
// 输出: [0,-3,9,-10,null,5]
// 解释: 一个可能的答案是[0，-3,9，-10,null,5]，它表示所示的高度平衡的二叉搜索树。
//
// 示例 2:
//
// 输入: head = []
// 输出: []
//
// 提示:
//
// - head 中的节点数在[0, 2 * 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 单链表无法按 O(1) 时间随机访问中点，若每层用快慢指针寻找中点时间复杂度将退化为 O(n log n)。
// 先线性遍历链表，将所有节点值顺序存入数组 nums（以 O(n) 空间换取 O(1) 随机访问）：
// 1. 随后转化为「有序数组转平衡 BST」问题，定义 dfs(i, j) 处理子区间 [i, j]；
// 2. 若 i > j 返回空，否则取中点 mid = (i + j) >> 1 作为根，递归构建 [i, mid - 1] 与 [mid + 1, j]。
//
// 【图示推演】
// 以 head = [-10, -3, 0, 5, 9] 为例：
// 步骤 1：收集链表值 -> nums = [-10, -3, 0, 5, 9]
// 步骤 2：二分递归建树：
//         [0, 4] mid=2 -> 根 0
//        ╱                 ╲
//   [0, 1] mid=0 -> -10   [3, 4] mid=3 -> 5
//       ╲                       ╲
//     [1, 1] -> -3            [4, 4] -> 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，链表转数组 O(n)，分治建树每个元素访问一次 O(n)；空间复杂度：O(n)，数组 nums 占用 O(n) 空间，递归栈 O(log n)。
//
// 【语言实现说明】
// 直接向 dfs 传递不可变切片 &[i32]，以 &nums[..mid] 和 &nums[mid + 1..] 递归划分左右区间。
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
// Definition for a binary tree node.
// #[derive(Debug, PartialEq, Eq)]
// pub struct TreeNode {
//   pub val: i32,
//   pub left: Option<Rc<RefCell<TreeNode>>>,
//   pub right: Option<Rc<RefCell<TreeNode>>>,
// }
//
// impl TreeNode {
//   #[inline]
//   pub fn new(val: i32) -> Self {
//     TreeNode {
//       val,
//       left: None,
//       right: None
//     }
//   }
// }
use std::cell::RefCell;
use std::rc::Rc;

impl Solution {
    pub fn sorted_list_to_bst(head: Option<Box<ListNode>>) -> Option<Rc<RefCell<TreeNode>>> {
        let mut nums = Vec::new();
        let mut current = head;
        // 消耗链表收集有序数值到 Vec
        while let Some(node) = current {
            nums.push(node.val);
            current = node.next;
        }

        fn dfs(nums: &[i32]) -> Option<Rc<RefCell<TreeNode>>> {
            // 切片为空时返回 None
            if nums.is_empty() {
                return None;
            }
            // 以切片中点为根，利用子切片划分左右子树
            let mid = nums.len() / 2;
            Some(Rc::new(RefCell::new(TreeNode {
                val: nums[mid],
                left: dfs(&nums[..mid]),
                right: dfs(&nums[mid + 1..]),
            })))
        }

        dfs(&nums)
    }
}
