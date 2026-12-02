// ============================================================================
// 112. 路径总和 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// 从根节点向下递归遍历，在路径延伸的过程中同步维护路径累计和（或剩余目标和）：
// 1. 若当前节点为空，无法构成有效路径，返回 false；
// 2. 更新当前路径和 s += root.val（或从目标值中减去 root.val）；
// 3. 当且仅当到达叶子节点（左右孩子均为空）且路径和等于 targetSum（或剩余为 0）时返回 true；
// 4. 否则递归检查左子树或右子树是否存在满足条件的路径，任意一侧成立即可。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2], targetSum = 22 为例：
//   5 (s=5) -> 4 (s=9) -> 11 (s=20) -> 7 (叶子, s=27 != 22, false)
//                                   -> 2 (叶子, s=22 == 22, true!)
// 左分支短路命中 true，直接逐层返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多被访问一次；空间复杂度：O(h)，h 为树高（递归栈空间，最坏 O(n)）。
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
    pub fn has_path_sum(root: Option<Rc<RefCell<TreeNode>>>, target_sum: i32) -> bool {
        match root {
            // 空节点不存在根到叶子的路径，返回 false
            None => false,
            Some(node) => {
                let mut node = node.borrow_mut();
                // 若为叶子节点，判断剩余目标和是否等于当前节点值
                if node.left.is_none() && node.right.is_none() {
                    return target_sum - node.val == 0;
                }
                let val = node.val;
                // 向左右子树递归搜索，目标和减去当前节点值
                Self::has_path_sum(node.left.take(), target_sum - val)
                    || Self::has_path_sum(node.right.take(), target_sum - val)
            }
        }
    }
}
