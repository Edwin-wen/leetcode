// ============================================================================
// 1302. 层数最深叶子节点的和 - 方法二：DFS
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你返回 层数最深的叶子节点的和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 输出：15
//
// 示例 2：
//
// 输入：root = [6,7,8,2,7,1,3,9,null,1,4,null,null,null,5]
// 输出：19
//
// 提示：
//
// - 树中节点数目在范围 [1, 10^4] 之间。
//
// - 1
//
// 【算法思路】
// 通过深度优先搜索遍历整棵二叉树，递归时携带当前节点深度，同时全局维护已访问的最大深度 mx 与对应层的节点和 ans。
// 若当前深度大于 mx，则更新 mx 并重置 ans 为当前节点值；若当前深度等于 mx，则将当前节点值累加到 ans 中。
// 【图示推演】
// 示例: root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 访问 1(深度1): 1>0 -> mx=1, ans=1
// 访问 2(深度2)->4(深度3)->7(深度4): mx=4, ans=7
// 访问 5(深度3): 3<4 忽略
// 访问 3(深度2)->6(深度3)->8(深度4): 4==mx -> ans=7+8=15
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次。
// 空间复杂度：O(n)，递归调用栈深度最坏为树的高度 O(n)。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, depth: i32, max_depth: &mut i32, res: &mut i32) {
        if let Some(node) = root {
            let node = node.borrow();
            // 仅在叶子节点处比较深度并更新最深叶子和
            if node.left.is_none() && node.right.is_none() {
                if depth == *max_depth {
                    *res += node.val;
                // 发现更深叶子时更新最大深度并重置累加和
                } else if depth > *max_depth {
                    *max_depth = depth;
                    *res = node.val;
                }
                return;
            }
            // 递归遍历左右子树
            Self::dfs(&node.left, depth + 1, max_depth, res);
            Self::dfs(&node.right, depth + 1, max_depth, res);
        }
    }

    pub fn deepest_leaves_sum(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut res = 0;
        let mut max_depth = 0;
        Self::dfs(&root, 0, &mut max_depth, &mut res);
        res
    }
}
