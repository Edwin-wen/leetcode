// ============================================================================
// 1038. 从二叉搜索树到更大和树 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历（左-根-右）是严格递增序列，因此反序中序遍历（右-根-左）恰好按节点值从大到小访问。
// 在反序中序遍历过程中维护累加和 s，每访问一个节点就将当前节点值加入 s，并将节点值更新为 s，即可一次性完成原地转换。
//
// 【图示推演】
// 示例 BST：  4
//           ╱   ╲
//          1     6
// 反序中序：6(s=6) -> 4(s=10) -> 1(s=11)
// 结果树：root=10, left=11, right=6
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为节点数，每个节点恰好访问一次。
// - 空间复杂度：O(n)，最坏情况下树退化为链表，递归栈深度为 O(n)。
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
    pub fn bst_to_gst(root: Option<Rc<RefCell<TreeNode>>>) -> Option<Rc<RefCell<TreeNode>>> {
        let mut s = 0;
        Self::dfs(&root, &mut s);
        root
    }

    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, s: &mut i32) {
        if let Some(node) = root {
            let mut node = node.borrow_mut();
            // 反序中序遍历：先递归右子树
            Self::dfs(&node.right, s);
            // 累加当前节点值并原地更新为更大和
            *s += node.val;
            node.val = *s;
            // 再递归处理左子树
            Self::dfs(&node.left, s);
        }
    }
}
