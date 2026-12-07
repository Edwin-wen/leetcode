// ============================================================================
// 1302. 层数最深叶子节点的和 - 方法一：BFS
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
// 利用队列对二叉树进行层序遍历（BFS），每次处理完一整层的节点。
// 每进入新的一层都将 ans 重置为 0 并累加该层所有节点值，当队列为空时，最后一次统计的 ans 恰好就是最深一层叶子节点的和。
// 【图示推演】
// 示例: root = [1,2,3,4,5,null,6,7,null,null,null,null,8]
// 第 1 层: [1]       -> ans = 1
// 第 2 层: [2, 3]    -> ans = 5
// 第 3 层: [4, 5, 6] -> ans = 15
// 第 4 层: [7, 8]    -> ans = 15 (队列为空，循环结束)
// 返回 ans = 15
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队和出队各一次。
// 空间复杂度：O(n)，队列最多同时存储一层节点，最坏为 O(n)。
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
use std::collections::VecDeque;
use std::rc::Rc;

impl Solution {
    pub fn deepest_leaves_sum(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut q = VecDeque::new();
        q.push_back(root);
        let mut ans = 0;
        while !q.is_empty() {
            // 每层开始重置 ans 为 0
            ans = 0;
            // 按当前层长度出队并累加该层节点值
            for _ in 0..q.len() {
                if let Some(Some(node)) = q.pop_front() {
                    let node = node.borrow();
                    ans += node.val;
                    // 将非空左右子节点克隆指针后入队
                    if node.left.is_some() {
                        q.push_back(node.left.clone());
                    }
                    if node.right.is_some() {
                        q.push_back(node.right.clone());
                    }
                }
            }
        }
        ans
    }
}
