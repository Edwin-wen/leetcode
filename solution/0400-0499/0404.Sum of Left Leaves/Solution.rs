// ============================================================================
// 404. 左叶子之和 - 方法一：递归
//
// 【题目描述】
// 给定二叉树的根节点 root ，返回所有左叶子之和。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [3,9,20,null,null,15,7]
// 输出: 24
// 解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
//
// 示例 2:
//
// 输入: root = [1]
// 输出: 0
//
// 提示:
//
// - 节点数在 [1, 1000] 范围内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 左叶子是指「某个节点的左子节点，且该左子节点没有任何孩子」。
// 递归处理当前节点 root：右子树一定继续递归求和；对于左子节点 root.left，若其左右指针均为空则直接累加 root.left.val，否则递归计算左子树。
// 空节点返回 0，自顶向下一次遍历完成所有左叶子的识别与累加。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
//         3
//        ╱ ╲
//       9   20
//          ╱  ╲
//         15   7
//   - 节点 3：左孩子 9 无左右子 -> 计入 9；递归右子树 20
//   - 节点 20：左孩子 15 无左右子 -> 计入 15；右孩子 7 非左孩子且无子 -> 0
//   - 总和 = 9 + 15 = 24
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问一次。
// 空间复杂度：O(n)，最坏情况二叉树退化为链，递归栈深度为 O(n)。
//
// 【语言实现说明】
// Rust 版本通过辅助函数 dfs(root, is_left) 将「是否为左子节点」标记向下传递到叶子节点处统一判断，而非在父节点提前检视左孩子的左右指针。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, is_left: bool) -> i32 {
        if root.is_none() {
            return 0;
        }
        let node = root.as_ref().unwrap().borrow();
        let left = &node.left;
        let right = &node.right;
        // 当前节点左右子树均为空时，若其由父节点左指针到达则计入 node.val
        if left.is_none() && right.is_none() {
            if is_left {
                return node.val;
            }
            return 0;
        }
        // 向左下探传入 is_left = true，向右下探传入 is_left = false
        Self::dfs(left, true) + Self::dfs(right, false)
    }

    pub fn sum_of_left_leaves(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        // 根节点本身不是左孩子，初始传入 is_left = false
        Self::dfs(&root, false)
    }
}
