// ============================================================================
// 637. 二叉树的层平均值 - 方法一：BFS
//
// 【题目描述】
// 给定一个非空二叉树的根节点 root , 以数组的形式返回每一层节点的平均值。与实际答案相差 10^-5 以内的答案可以被接受。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：[3.00000,14.50000,11.00000]
// 解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
// 因此返回 [3, 14.5, 11] 。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root = [3,9,20,15,7]
// 输出：[3.00000,14.50000,11.00000]
//
// 提示：
//
// - 树中节点数量在 [1, 10^4] 范围内
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 利用队列按层进行广度优先遍历（BFS）。
// 每轮循环开始前先记录当前层的节点总数 n = len(q)，随后依次弹出这 n 个节点，将节点值累加到 s（注意防 32 位整型溢出），并把非空左右孩子入队；本层遍历完毕后将 s / n 加入结果数组。
//
// 【图示推演】
// root = [3, 9, 20, null, null, 15, 7]
//   第0层 q=[3],     n=1, s=3       -> 均值 3.0
//   第1层 q=[9, 20], n=2, s=9+20=29 -> 均值 14.5
//   第2层 q=[15, 7], n=2, s=15+7=22 -> 均值 11.0
// 输出 [3.0, 14.5, 11.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    pub fn average_of_levels(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<f64> {
        let mut ans = vec![];
        let mut q = VecDeque::new();
        if let Some(root_node) = root {
            q.push_back(root_node);
        }
        while !q.is_empty() {
            // 记录当前层的节点个数 n
            let n = q.len();
            let mut s: i64 = 0;
            for _ in 0..n {
                if let Some(node) = q.pop_front() {
                    let node_borrow = node.borrow();
                    // 使用 i64 累加当前层所有节点值，防止溢出
                    s += node_borrow.val as i64;
                    if let Some(left) = node_borrow.left.clone() {
                        q.push_back(left);
                    }
                    if let Some(right) = node_borrow.right.clone() {
                        q.push_back(right);
                    }
                }
            }
            // 将当前层平均值推入结果向量
            ans.push((s as f64) / (n as f64));
        }
        ans
    }
}
