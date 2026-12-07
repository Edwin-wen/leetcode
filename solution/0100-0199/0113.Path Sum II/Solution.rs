// ============================================================================
// 113. 路径总和 II - 方法一：DFS + 回溯
//
// 【题目描述】
// 给你二叉树的根节点 root 和一个整数目标和 targetSum ，找出所有 从根节点到叶子节点 路径总和等于给定目标和的路径。
//
// 叶子节点 是指没有子节点的节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
// 输出：[[5,4,11,2],[5,8,4,5]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3], targetSum = 5
// 输出：[]
//
// 示例 3：
//
// 输入：root = [1,2], targetSum = 0
// 输出：[]
//
// 提示：
//
// - 树中节点总数在范围 [0, 5000] 内
//
// - -1000
//
// - -1000
//
// 【算法思路】
// 需要找出所有从根节点到叶子节点且总和等于 targetSum 的完整路径，采用深度优先搜索配合回溯：
// 1. 维护当前路径缓冲区 t 和当前剩余目标和 s（或累加和）；
// 2. 访问非空节点时，将节点值加入路径 t 并更新和；
// 3. 若当前节点为叶子节点且剩余目标和恰为 0（或累加和等于 targetSum），将路径 t 的一份深拷贝加入答案 ans；
// 4. 递归探索左右子树后，在返回前从路径末尾弹出当前节点（回溯恢复现场），供兄弟分支复用同一缓冲区。
//
// 【图示推演】
// 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1], targetSum = 22 为例：
// 向下推进：t=[5, 4, 11, 7] (和27!=22) -> 回溯弹出 7
//           t=[5, 4, 11, 2] (叶子且和=22) -> 拷贝 [5, 4, 11, 2] 入 ans -> 逐级弹出回溯
// 另一分支：t=[5, 8, 4, 5]  (叶子且和=22) -> 拷贝 [5, 8, 4, 5] 入 ans
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，最坏情况下满足条件的叶子路径可达 O(n) 条，每条路径拷贝耗费 O(n)；空间复杂度：O(n)，路径数组与递归栈深度均不超过 n。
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
    fn dfs(
        root: Option<Rc<RefCell<TreeNode>>>,
        paths: &mut Vec<i32>,
        mut target_sum: i32,
        res: &mut Vec<Vec<i32>>,
    ) {
        if let Some(node) = root {
            let mut node = node.borrow_mut();
            // 扣减剩余目标和并将当前值压入路径栈 paths
            target_sum -= node.val;
            paths.push(node.val);
            if node.left.is_none() && node.right.is_none() {
                // 叶子节点且剩余和为 0 时克隆当前路径加入结果集
                if target_sum == 0 {
                    res.push(paths.clone());
                }
            } else {
                if node.left.is_some() {
                    Self::dfs(node.left.take(), paths, target_sum, res);
                }
                if node.right.is_some() {
                    Self::dfs(node.right.take(), paths, target_sum, res);
                }
            }
            // 无论是否命中，当前子树探索结束后弹出 paths 末尾元素完成回溯
            paths.pop();
        }
    }

    pub fn path_sum(root: Option<Rc<RefCell<TreeNode>>>, target_sum: i32) -> Vec<Vec<i32>> {
        let mut res = vec![];
        let mut paths = vec![];
        Self::dfs(root, &mut paths, target_sum, &mut res);
        res
    }
}
