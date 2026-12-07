// ============================================================================
// 965. 单值二叉树 - 方法一：深度优先搜索（DFS）
// 【题目描述】
// 如果二叉树每个节点都具有相同的值，那么该二叉树就是单值二叉树。
//
// 只有给定的树是单值二叉树时，才返回 true；否则返回 false。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：[1,1,1,1,1,null,1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：[2,2,2,5,2]
// 输出：false
//
// 提示：
//
// - 给定树的节点数范围是 [1, 100]。
//
// - 每个节点的值都是整数，范围为 [0, 99] 。
//
// 【算法思路】
// 单值二叉树要求所有节点的值都与根节点值 x 相同。
// 先记录根节点的值 x = root.val，再通过 DFS 遍历整棵树：若当前节点为空则返回 true；否则检查当前节点值是否等于 x，并递归检验左右子树是否均为单值二叉树。
// 【图示推演】
// 例：root = [2, 2, 2, 5, 2]，记录 x = 2
// 访问根 2 == 2 -> 左子 2 == 2 -> 左孙 5 != 2（返回 false）
// 逻辑与短路向上返回 false。
// 【复杂度分析】
// 时间复杂度：O(n)，最多访问每个节点一次。空间复杂度：O(h)，h 为二叉树高度（递归栈空间）。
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
    pub fn is_unival_tree(root: Option<Rc<RefCell<TreeNode>>>) -> bool {
        // 获取根节点的值 x 作为基准
        let x = root.as_ref().unwrap().borrow().val;

        fn dfs(node: Option<Rc<RefCell<TreeNode>>>, x: i32) -> bool {
            if let Some(n) = node {
                let n = n.borrow();
                // 递归验证当前节点及左右子树的值是否全为 x
                n.val == x && dfs(n.left.clone(), x) && dfs(n.right.clone(), x)
            } else {
                // 空节点返回 true
                true
            }
        }

        dfs(root, x)
    }
}
