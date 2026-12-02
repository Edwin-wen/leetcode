// ============================================================================
// 572. 另一棵树的子树 - 方法一：DFS 递归匹配
//
// 【算法思路】
// 设计辅助函数 same(p, q) 判断两棵二叉树结构和节点值是否完全相同。
// 在主函数 isSubtree 中遍历 root 的每个节点，只要以当前节点为根的子树与 subRoot 相同，或其左、右子树包含 subRoot 即返回 true。
//
// 【图示推演】
//       3               4
//      ╱ ╲             ╱ ╲
//     4   5    与     1   2   -> 在 root=3 处 same(3,4)=false
//    ╱ ╲                       递归左子树 root=4 -> same(4,4)=true 返回 true
//   1   2
//
// 【复杂度分析】
// 时间复杂度 O(n * m)，空间复杂度 O(max(n, m))（递归栈空间），其中 n、m 分别为两棵树的节点数。
//
// 【语言实现说明】
// Rust 使用 Option<Rc<RefCell<TreeNode>>> 表示节点，递归时通过 borrow() 借用节点内部字段并 clone() 子节点指针。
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
    pub fn is_subtree(
        root: Option<Rc<RefCell<TreeNode>>>,
        sub_root: Option<Rc<RefCell<TreeNode>>>,
    ) -> bool {
        // 当前节点为空则不可能匹配成功
        if root.is_none() {
            return false;
        }
        // 先比对当前子树，未命中则克隆左右子节点继续递归
        Self::same(&root, &sub_root)
            || Self::is_subtree(
                root.as_ref().unwrap().borrow().left.clone(),
                sub_root.clone(),
            )
            || Self::is_subtree(
                root.as_ref().unwrap().borrow().right.clone(),
                sub_root.clone(),
            )
    }

    // 模式匹配两棵树的当前节点，按值与左右子树递归比较
    fn same(p: &Option<Rc<RefCell<TreeNode>>>, q: &Option<Rc<RefCell<TreeNode>>>) -> bool {
        match (p, q) {
            (None, None) => true,
            (Some(p), Some(q)) => {
                let p = p.borrow();
                let q = q.borrow();
                p.val == q.val && Self::same(&p.left, &q.left) && Self::same(&p.right, &q.right)
            }
            _ => false,
        }
    }
}
