// ============================================================================
// 783. 二叉搜索树节点最小距离 - 方法一：中序遍历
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
// - 树中节点的数目范围是 [2, 100]
//
// - 0 <= Node.val <= 10^5
//
// 注意：本题与 530：https://leetcode.cn/problems/minimum-absolute-difference-in-bst/ 相同
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列是严格单调递增的，因此任意两节点值的最小绝对差必然出现在中序遍历的某两个相邻节点之间。
// 在递归中序遍历过程中维护前驱节点的值 pre（初始置为极小值 -inf）与当前最小差值 ans（初始置为极大值 inf）。
// 每次访问当前节点时，先递归左子树，然后用 root.val - pre 更新 ans 并更新 pre = root.val，最后递归右子树。
//
// 【图示推演】
// 示例：root = [4, 2, 6, 1, 3]
// 中序访问顺序：1 -> 2 -> 3 -> 4 -> 6
// 访问 1: pre=-inf -> pre=1
// 访问 2: ans=min(inf, 2-1)=1, pre=2
// 访问 3: ans=min(1, 3-2)=1, pre=3
// 访问 4: ans=min(1, 4-3)=1, pre=4 -> 最终返回 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为二叉搜索树节点总数，每个节点访问一次。
// - 空间复杂度：O(h)，递归栈深度为树高 h，最坏退化为链表时为 O(n)。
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
    pub fn min_diff_in_bst(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        const inf: i32 = 1 << 30;
        let mut ans = inf;
        let mut pre = -inf;

        // 递归中序遍历 BST，引用传递可变状态 ans 与 pre
        fn dfs(node: Option<Rc<RefCell<TreeNode>>>, ans: &mut i32, pre: &mut i32) {
            if let Some(n) = node {
                let n = n.borrow();
                dfs(n.left.clone(), ans, pre);
                // 利用中序单调递增性，仅需比较相邻访问节点之差
                *ans = (*ans).min(n.val - *pre);
                *pre = n.val;
                // 更新前驱值后递归遍历右子树
                dfs(n.right.clone(), ans, pre);
            }
        }

        dfs(root, &mut ans, &mut pre);
        ans
    }
}
