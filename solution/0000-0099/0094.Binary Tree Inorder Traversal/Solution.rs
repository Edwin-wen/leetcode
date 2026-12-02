// ============================================================================
// 94. 二叉树的中序遍历 - 方法一：递归遍历
//
// 【算法思路】
// 二叉树的中序遍历定义为按照「左子树 -> 根节点 -> 右子树」的顺序访问所有节点。
// 使用递归函数 dfs(root)：若当前节点为空则直接返回；否则先递归遍历 root.left，再将 root.val 加入结果数组，最后递归遍历 root.right。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
//     1
//      ╲
//       2
//      ╱
//     3
// 执行顺序：dfs(1) -> 左子树空 -> 记录 1 -> dfs(2) -> dfs(3) -> 左空记录 3 -> 右空 -> 返回记录 2 -> 右空
// 遍历结果：[1, 3, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好访问一次；空间复杂度：O(n)，取决于递归调用栈深度。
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
        if root.is_none() {
            return;
        }
        // 借用内部节点，按左-根-右次序递归遍历
        let node = root.as_ref().unwrap().borrow();
        // 先递归左子节点
        Self::dfs(&node.left, ans);
        // 记录当前节点值，再递归右子节点
        ans.push(node.val);
        Self::dfs(&node.right, ans);
    }

    pub fn inorder_traversal(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut ans = vec![];
        Self::dfs(&root, &mut ans);
        ans
    }
}
