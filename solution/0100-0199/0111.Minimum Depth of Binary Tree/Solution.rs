// ============================================================================
// 111. 二叉树的最小深度 - 方法一：递归（分类讨论单侧空子树）
//
// 【题目描述】
// 给定一个二叉树，找出其最小深度。
//
// 最小深度是从根节点到最近叶子节点的最短路径上的节点数量。
//
// 说明：叶子节点是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：2
//
// 示例 2：
//
// 输入：root = [2,null,3,null,4,null,5,null,6]
// 输出：5
//
// 提示：
//
// - 树中节点数的范围在 [0, 10^5] 内
//
// - -1000
//
// 【算法思路】
// 最小深度定义为根节点到最近叶子节点（左右孩子均为空的节点）路径上的节点数。
// 需要特别注意单侧孩子为空的节点不是叶子节点，不能直接对空子树取 min 得到 0：
// 1. 若当前节点 root 为空，返回 0；
// 2. 若左子树为空，必须沿着右子树继续向下找叶子，返回 1 + minDepth(root.right)；
// 3. 若右子树为空，必须沿着左子树继续向下找叶子，返回 1 + minDepth(root.left)；
// 4. 若左右子树均非空，则返回 1 + min(minDepth(root.left), minDepth(root.right))。
//
// 【图示推演】
// 以退化链 root = [2, null, 3, null, 4] 为例：
//   2        <- left 为空，不能取 min(0, 2)，必须走 right -> 1 + 2 = 3
//    ╲
//     3      <- left 为空，必须走 right -> 1 + 1 = 2
//      ╲
//       4    <- 左右均空，是叶子节点 -> 返回 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次；空间复杂度：O(n)，最坏链状树时递归栈深度为 O(n)。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>) -> i32 {
        // 空节点对应深度 0
        if root.is_none() {
            return 0;
        }
        let node = root.as_ref().unwrap().borrow();
        // 左空则只递归右子树，保证路径终点为真叶子
        if node.left.is_none() {
            return 1 + Self::dfs(&node.right);
        }
        // 右空则只递归左子树
        if node.right.is_none() {
            return 1 + Self::dfs(&node.left);
        }
        // 左右均非空时取较小者加 1
        1 + Self::dfs(&node.left).min(Self::dfs(&node.right))
    }

    pub fn min_depth(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        Self::dfs(&root)
    }
}
