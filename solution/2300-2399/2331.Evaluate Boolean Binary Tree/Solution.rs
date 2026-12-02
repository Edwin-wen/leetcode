// ============================================================================
// 2331. 计算布尔二叉树的值 - 方法一：递归
// 【算法思路】
// 题目给定的是完整二叉树，每个节点要么是叶子节点（左右子树均为空，值为 0 或 1），要么是拥有两个子节点的逻辑运算节点（2=OR，3=AND）。
// 递归求值：若 root.left 为空，直接返回 root.val == 1；否则根据 root.val 是 2 还是 3，对左右子树的递归结果执行逻辑或（||）或逻辑与（&&）。
// 【图示推演】
// root = [2(OR), 1(T), 3(AND), null, null, 0(F), 1(T)]
//   右子树 AND(0, 1) -> False && True = False
//   根节点 OR(1, False) -> True || False = True
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次（短路求值时可能更少）。
// 空间复杂度：O(h)，h 为树高，最坏 O(n) 为递归调用栈空间。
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
    pub fn evaluate_tree(root: Option<Rc<RefCell<TreeNode>>>) -> bool {
        match root {
            Some(node) => {
                let node = node.borrow();
                // 无左子节点即为叶节点，返回 val == 1
                if node.left.is_none() {
                    return node.val == 1;
                }
                // 节点值为 2 时计算左右子树逻辑或
                if node.val == 2 {
                    return Self::evaluate_tree(node.left.clone())
                        || Self::evaluate_tree(node.right.clone());
                }
                // 节点值为 3 时计算左右子树逻辑与
                Self::evaluate_tree(node.left.clone()) && Self::evaluate_tree(node.right.clone())
            }
            None => false,
        }
    }
}
