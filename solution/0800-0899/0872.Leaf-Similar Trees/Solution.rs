// ============================================================================
// 872. 叶子相似的树 - 方法一：深度优先搜索（DFS）
//
// 【题目描述】
// 请考虑一棵二叉树上所有的叶子，这些叶子的值按从左到右的顺序排列形成一个 叶值序列 。
//
// [图示见题面]
//
// 举个例子，如上图所示，给定一棵叶值序列为 (6, 7, 4, 9, 8) 的树。
//
// 如果有两棵二叉树的叶值序列是相同，那么我们就认为它们是 叶相似 的。
//
// 如果给定的两个根结点分别为 root1 和 root2 的树是叶相似的，则返回 true；否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [3,5,1,6,2,9,8,null,null,7,4], root2 = [3,5,1,6,7,4,2,null,null,null,null,null,null,9,8]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [1,2,3], root2 = [1,3,2]
// 输出：false
//
// 提示：
//
// - 给定的两棵树结点数在 [1, 200] 范围内
//
// - 给定的两棵树上的值在 [0, 200] 范围内
//
// 【算法思路】
// 一棵树的叶值序列是按从左到右顺序排列的所有叶子节点值。对二叉树进行先左后右的深度优先搜索（DFS），即可天然按从左到右的顺序访问全部叶子。
// 分别对 root1 和 root2 执行 DFS，当某节点左右子节点均为空（即 root.left == root.right）时将其值加入列表，最后比较两个叶值序列是否完全相等。
//
// 【图示推演】
// 示例：root1 = [1, 2, 3], root2 = [1, 3, 2]
//     1              1
//    ╱ ╲            ╱ ╲
//   2   3          3   2
// DFS(root1) -> 叶值序列 l1 = [2, 3]
// DFS(root2) -> 叶值序列 l2 = [3, 2]
// l1 != l2 -> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：O(n1 + n2)，其中 n1、n2 分别为两棵树的节点数，每个节点访问一次。
// - 空间复杂度：O(n1 + n2)，用于存储叶值序列及 DFS 递归栈。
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
    pub fn leaf_similar(
        root1: Option<Rc<RefCell<TreeNode>>>,
        root2: Option<Rc<RefCell<TreeNode>>>,
    ) -> bool {
        let mut l1 = Vec::new();
        let mut l2 = Vec::new();
        // 分别对两棵树执行 DFS 收集叶值序列
        Self::dfs(&root1, &mut l1);
        Self::dfs(&root2, &mut l2);
        l1 == l2
    }

    fn dfs(node: &Option<Rc<RefCell<TreeNode>>>, nums: &mut Vec<i32>) {
        if let Some(n) = node {
            let n = n.borrow();
            // 左右子节点均为空时，将当前叶子节点值加入列表
            if n.left.is_none() && n.right.is_none() {
                nums.push(n.val);
                return;
            }
            // 先左后右递归，确保叶子顺序从左到右
            if n.left.is_some() {
                Self::dfs(&n.left, nums);
            }
            if n.right.is_some() {
                Self::dfs(&n.right, nums);
            }
        }
    }
}
