// ============================================================================
// 814. 二叉树剪枝 - 方法一：递归
// 【题目描述】
// 给你二叉树的根结点 root ，此外树的每个结点的值要么是 0 ，要么是 1 。
//
// 返回移除了所有不包含 1 的子树的原二叉树。
//
// 节点 node 的子树为 node 本身加上所有 node 的后代。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,0,0,1]
// 输出：[1,null,0,null,1]
// 解释：
// 只有红色节点满足条件“所有不包含 1 的子树”。 右图为返回的答案。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,0,1,0,0,0,1]
// 输出：[1,null,1,null,1]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：root = [1,1,0,1,1,0,1,0]
// 输出：[1,1,0,1,1,null,1]
//
// 提示：
//
// - 树中节点的数目在范围 [1, 200] 内
//
// - Node.val 为 0 或 1
//
// 【算法思路】
// 一棵子树是否需要被移除，取决于它自身及其所有后代中是否完全不包含值为 1 的节点，这天然适合后序遍历（自底向上）处理。
// 先递归对左、右子树进行剪枝并更新 root.left 和 root.right；回溯到当前节点时，若 root.val == 0 且剪枝后的左右子树均为空，则说明以 root 为根的子树全为 0，应返回空节点将其剪除，否则保留 root。
// 【图示推演】
// 示例：root = [1, null, 0, 0, 1]
//        1                1
//         ╲                ╲
//          0       ==>      0
//         ╱ ╲                ╲
//        0   1                1
// 底层左侧值为 0 的叶节点被剪成 null；中间值为 0 的节点因右孩子仍为 1 故保留。
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
// 空间复杂度：O(n)，递归栈空间最坏情况下与树高成正比。
//
// 【语言实现说明】
// Rust 版本通过 take() 取出 Rc<RefCell<TreeNode>> 的左右孩子所有权进行递归剪枝，若保留节点再写回。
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
    pub fn prune_tree(root: Option<Rc<RefCell<TreeNode>>>) -> Option<Rc<RefCell<TreeNode>>> {
        if root.is_none() {
            return None;
        }

        let root = root.unwrap();
        // 利用 take() 移出左右子树所有权并递归执行后序剪枝
        let left = Self::prune_tree(root.borrow_mut().left.take());
        let right = Self::prune_tree(root.borrow_mut().right.take());
        // 若当前节点为 0 且剪枝后左右子树均为空，直接返回 None 剪除
        if root.borrow().val == 0 && left.is_none() && right.is_none() {
            return None;
        }

        // 将保留下来的左右子树重新挂回当前节点
        root.borrow_mut().left = left;
        root.borrow_mut().right = right;
        Some(root)
    }
}
