// ============================================================================
// 530. 二叉搜索树的最小绝对差 - 方法一：递归中序遍历
//
// 【题目描述】
// 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
//
// 差值是一个正数，其数值等于两值之差的绝对值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,6,1,3]
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,0,48,null,null,12,49]
// 输出：1
//
// 提示：
//
// - 树中节点的数目范围是 [2, 10^4]
//
// - 0 <= Node.val <= 10^5
//
// 注意：本题与 783 https://leetcode.cn/problems/minimum-distance-between-bst-nodes/ 相同
//
// 【算法思路】
// 二叉搜索树 (BST) 的中序遍历结果是一个单调非递减的有序序列，因此任意两不同节点值的最小绝对差必然出现在中序遍历的相邻两节点之间。
// 在递归中序遍历过程中，维护前驱节点的值 pre（初始设为足够小的负无穷，保证第一个节点不会产生有效更新）以及全局最小差值 ans。
// 按「左子树 -> 当前节点 -> 右子树」访问：处理当前节点时计算 root.val - pre 更新 ans，随后更新 pre = root.val。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3]，中序遍历顺序：1 -> 2 -> 3 -> 4 -> 6
// 访问 1: ans = min(inf, 1 - (-inf)), pre = 1
// 访问 2: ans = min(ans, 2 - 1) = 1, pre = 2
// 访问 3,4,6: 差值依次为 1, 1, 2 -> 最终返回 ans = 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点在中序遍历中恰好访问一次，n 为树中节点数。
// - 空间复杂度：O(n)，递归调用栈深度在树退化为链时达到 O(n)。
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
    pub fn get_minimum_difference(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        const inf: i32 = 1 << 30;
        let mut ans = inf;
        // pre 设为负极大值，避免首个中序节点参与有效最小值比较
        let mut pre = -inf;

        fn dfs(node: Option<Rc<RefCell<TreeNode>>>, ans: &mut i32, pre: &mut i32) {
            if let Some(n) = node {
                let n = n.borrow();
                // 先访问左子树
                dfs(n.left.clone(), ans, pre);
                // 利用有序序列性质更新相邻最小差并记录当前节点值为新前驱
                *ans = (*ans).min(n.val - *pre);
                *pre = n.val;
                dfs(n.right.clone(), ans, pre);
            }
        }

        dfs(root, &mut ans, &mut pre);
        ans
    }
}
