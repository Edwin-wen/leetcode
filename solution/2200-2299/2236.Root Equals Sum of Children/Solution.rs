// ============================================================================
// 2236. 判断根结点是否等于子结点之和 - 方法一：直接判断
// 【算法思路】
// 题目保证二叉树恰好只包含 3 个结点：根结点 root、左子结点 root.left 和右子结点 root.right。
// 无需遍历或递归，直接比较根结点的值是否等于左右子结点值之和即可。
// 【图示推演】
// 示例 1：root = [10, 4, 6]
//      10
//     ╱  ╲
//    4    6
// 比较 10 == 4 + 6 -> 成立，返回 true。
// 【复杂度分析】
// 时间复杂度：O(1)，仅执行一次加法与比较。
// 空间复杂度：O(1)，不使用额外空间。
// ============================================================================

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
    pub fn check_tree(root: Option<Rc<RefCell<TreeNode>>>) -> bool {
        // 借用根结点以读取其值和左右子结点指针
        let node = root.as_ref().unwrap().borrow();
        // 分别读取左、右子结点的值
        let left = node.left.as_ref().unwrap().borrow().val;
        let right = node.right.as_ref().unwrap().borrow().val;
        // 判断根结点值是否等于左右子结点值之和
        node.val == left + right
    }
}
