// ============================================================================
// 144. 二叉树的前序遍历 - 方法一：递归遍历
//
// 【题目描述】
// 给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[1,2,3]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[1,2,4,5,6,7,3,8,9]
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
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 前序遍历的访问顺序为「根节点 -> 左子树 -> 右子树」。
// 利用递归定义：遇空节点直接返回；否则先将当前节点值加入结果列表，再依次递归遍历左、右子树。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
//     1
//      ╲
//       2
//      ╱
//     3
// dfs(1): 记录 1 -> dfs(null) 返回 -> dfs(2)
// dfs(2): 记录 2 -> dfs(3) -> dfs(null) 返回
// dfs(3): 记录 3 -> 左右均为空返回  => ans = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好被访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树高 n（链状树）。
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
        // 节点为空时直接返回
        if root.is_none() {
            return;
        }
        // 通过 Rc<RefCell> 借用当前节点并记录其值
        let node = root.as_ref().unwrap().borrow();
        ans.push(node.val);
        // 递归遍历左右子节点
        Self::dfs(&node.left, ans);
        Self::dfs(&node.right, ans);
    }

    pub fn preorder_traversal(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut ans = vec![];
        Self::dfs(&root, &mut ans);
        ans
    }
}
