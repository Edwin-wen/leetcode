// ============================================================================
// 226. 翻转二叉树 - 方法一：递归
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,7,1,3,6,9]
// 输出：[4,7,2,9,6,3,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：[2,3,1]
//
// 示例 3：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点数目范围在 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 翻转一棵二叉树等价于互换每个节点的左右子树，且对其左右子树递归执行同样的镜像翻转。
// 若当前节点为空直接返回；否则先分别递归翻转左子树和右子树，再将翻转后的右子树赋给当前节点的左指针、翻转后的左子树赋给当前节点的右指针，最后返回当前根节点。
//
// 【图示推演】
// 以 root = [4, 2, 7, 1, 3, 6, 9] 为例：
//         4                     4
//        ╱ ╲      递归翻转      ╱ ╲
//       2   7    =========>    7   2
//      ╱ ╲ ╱ ╲                ╱ ╲ ╱ ╲
//     1  3 6  9              9  6 3  1
//   对节点 2 交换 1,3 得 [3,1]；对节点 7 交换 6,9 得 [9,6]；最后根节点 4 交换左右孩子。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好被访问并交换一次。
// 空间复杂度：O(n)，递归调用栈深度取决于树高，最坏链状树时为 O(n)。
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
    pub fn invert_tree(root: Option<Rc<RefCell<TreeNode>>>) -> Option<Rc<RefCell<TreeNode>>> {
        if let Some(node) = root.clone() {
            let mut node = node.borrow_mut();
            // 使用 take() 取出左右子树的所有权，避免可变借用冲突
            let left = node.left.take();
            let right = node.right.take();
            // 将右子树递归翻转后赋给左指针，左子树递归翻转后赋给右指针
            node.left = Self::invert_tree(right);
            node.right = Self::invert_tree(left);
        }
        // 返回翻转完成后的原根节点
        root
    }
}
