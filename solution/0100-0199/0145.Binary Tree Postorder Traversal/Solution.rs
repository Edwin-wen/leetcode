// ============================================================================
// 145. 二叉树的后序遍历 - 方法一：递归
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[3,2,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[4,6,7,5,2,9,8,3,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = []
//
// 输出：[]
//
// 示例 4：
//
// 输入：root = [1]
//
// 输出：[1]
//
// 提示：
//
// - 树中节点的数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 后序遍历的访问顺序为「左子树 -> 右子树 -> 根节点」。
// 按递归定义先分别遍历左子树与右子树，最后才将当前根节点值加入结果列表。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 先 dfs(null) -> 再 dfs(2) -> 最后记 1
// dfs(2): 先 dfs(3) (记 3) -> 再 dfs(null) -> 最后记 2
// 回溯到 1 记录 1 => ans = [3, 2, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次。
// 空间复杂度：O(n)，递归栈深度最坏为树高 n。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, ans: &mut Vec<i32>) {
        // 空节点直接回退
        if root.is_none() {
            return;
        }
        let node = root.as_ref().unwrap().borrow();
        // 先递归左右子节点
        Self::dfs(&node.left, ans);
        Self::dfs(&node.right, ans);
        // 最后压入当前节点值完成「左-右-根」
        ans.push(node.val);
    }

    pub fn postorder_traversal(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut ans = vec![];
        Self::dfs(&root, &mut ans);
        ans
    }
}
