// ============================================================================
// 669. 修剪二叉搜索树 - 方法一：递归剪枝
//
// 【题目描述】
// 给你二叉搜索树的根节点 root ，同时给定最小边界low 和最大边界 high。通过修剪二叉搜索树，使得所有节点的值在[low, high]中。修剪树 不应该 改变保留在树中的元素的相对结构 (即，如果没有被移除，原有的父代子代关系都应当保留)。 可以证明，存在 唯一的答案 。
//
// 所以结果应当返回修剪好的二叉搜索树的新的根节点。注意，根节点可能会根据给定的边界发生改变。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,0,2], low = 1, high = 2
// 输出：[1,null,2]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,0,4,null,2,null,null,1], low = 1, high = 3
// 输出：[3,2,null,1]
//
// 提示：
//
// - 树中节点数在范围 [1, 10^4] 内
//
// - 0 <= Node.val <= 10^4
//
// - 树中每个节点的值都是 唯一 的
//
// - 题目数据保证输入是一棵有效的二叉搜索树
//
// - 0 <= low <= high <= 10^4
//
// 【算法思路】
// 利用二叉搜索树（BST）左小右大的有序性质，可以在 O(1) 次判断内整棵舍弃不合格的半边子树：
// 1) 若当前节点 root 为空，直接返回空；
// 2) 若 root.val < low，则 root 及其整个左子树的所有值均小于 low，必然全部被修剪掉，直接返回对右子树递归修剪的结果 trimBST(root.right, low, high)；
// 3) 若 root.val > high，则 root 及其整个右子树的所有值均大于 high，必然全部被修剪掉，直接返回对左子树递归修剪的结果 trimBST(root.left, low, high)；
// 4) 若 root.val ∈ [low, high]，则当前节点保留，分别递归修剪其左右子树并接回 root.left 与 root.right，最后返回 root。
//
// 【图示推演】
// 示例：root = [3, 0, 4, null, 2, null, null, 1], low = 1, high = 3
// 节点 3 ∈ [1, 3] 保留：
//   ├─ 右子 4 > 3 -> 舍弃 4 与右枝，递归 4.left (null) -> 3.right = null
//   └─ 左子 0 < 1 -> 舍弃 0 与左枝，递归 0.right (2) -> 2 ∈ [1, 3] 保留（左子 1 也保留）
// 最终返回 [3, 2, null, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉搜索树节点数，每个节点至多被访问一次。
// - 空间复杂度：O(n)，递归调用栈深度最坏可达树高 n。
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
    pub fn trim_bst(
        mut root: Option<Rc<RefCell<TreeNode>>>,
        low: i32,
        high: i32,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        if root.is_none() {
            return root;
        }
        {
            let mut node = root.as_mut().unwrap().borrow_mut();
            // 节点值小于 low 时放弃当前节点与左枝，递归处理并提升右子树
            if node.val < low {
                return Self::trim_bst(node.right.take(), low, high);
            }
            // 节点值大于 high 时放弃当前节点与右枝，递归处理并提升左子树
            if node.val > high {
                return Self::trim_bst(node.left.take(), low, high);
            }
            // 节点值合法，利用 take() 取出左右子树递归修剪后写回
            node.left = Self::trim_bst(node.left.take(), low, high);
            node.right = Self::trim_bst(node.right.take(), low, high);
        }
        root
    }
}
