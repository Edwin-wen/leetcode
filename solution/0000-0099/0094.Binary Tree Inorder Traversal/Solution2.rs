// ============================================================================
// 94. 二叉树的中序遍历 - 方法二：栈实现非递归遍历
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3]
// 输出：[1,3,2]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1]
// 输出：[1]
//
// 提示：
//
// - 树中节点数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 用显式栈 stk 模拟系统递归栈：只要当前节点 root 非空或栈不为空，就不断循环。
// 当 root 非空时，将 root 压栈并一路向左下探（root = root.left）；当 root 为空时，说明左子树已访问完毕，弹出栈顶节点记录其值，并将指针转向其右子树（root = root.right）。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3]
// 1) root=1 非空 -> 压栈 [1], root=1.left(null)
// 2) root 空    -> 弹栈 1, 记录 [1], root=1.right(2)
// 3) root=2 非空 -> 压栈 [2], root=2.left(3)
// 4) root=3 非空 -> 压栈 [2,3], root=3.left(null)
// 5) root 空    -> 弹栈 3, 记录 [1,3], root=3.right(null)
// 6) root 空    -> 弹栈 2, 记录 [1,3,2], root=2.right(null)，循环结束
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入栈和出栈各一次；空间复杂度：O(n)，显式栈空间开销。
//
// 【语言实现说明】
// Rust 版本利用 borrow_mut() 配合 left.take() 与 right.take() 在压栈和出栈时直接夺取子节点所有权，从而在不复制 Rc 的情况下推进迭代，代价是会断开原树指针。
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
    pub fn inorder_traversal(mut root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut ans = vec![];
        let mut stk = vec![];
        while root.is_some() || !stk.is_empty() {
            if root.is_some() {
                // 通过 take() 取出左子节点所有权后将当前节点压栈
                let next = root.as_mut().unwrap().borrow_mut().left.take();
                stk.push(root);
                root = next;
            } else {
                // 左侧已耗尽，弹出栈顶节点并记录其值
                let mut node = stk.pop().unwrap();
                let mut node = node.as_mut().unwrap().borrow_mut();
                ans.push(node.val);
                // 取出右子节点所有权，继续对右子树执行左路入栈
                root = node.right.take();
            }
        }
        ans
    }
}
