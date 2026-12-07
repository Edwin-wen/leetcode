// ============================================================================
// 2415. 反转二叉树的奇数层 - 方法一：BFS 收集层值 + 递归重建（Rust 实现）
// 【题目描述】
// 给你一棵 完美 二叉树的根节点 root ，请你反转这棵树中每个 奇数 层的节点值。
//
// - 例如，假设第 3 层的节点值是 [2,1,3,4,7,11,29,18] ，那么反转后它应该变成 [18,29,11,7,4,3,1,2] 。
//
// 反转后，返回树的根节点。
//
// 完美 二叉树需满足：二叉树的所有父节点都有两个子节点，且所有叶子节点都在同一层。
//
// 节点的 层数 等于该节点到根节点之间的边数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [2,3,5,8,13,21,34]
// 输出：[2,5,3,8,13,21,34]
// 解释：
// 这棵树只有一个奇数层。
// 在第 1 层的节点分别是 3、5 ，反转后为 5、3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [7,13,11]
// 输出：[7,11,13]
// 解释：
// 在第 1 层的节点分别是 13、11 ，反转后为 11、13 。
//
// 示例 3：
//
// 输入：root = [0,1,2,0,0,0,0,1,1,1,1,2,2,2,2]
// 输出：[0,2,1,0,0,0,0,2,2,2,2,1,1,1,1]
// 解释：奇数层由非零值组成。
// 在第 1 层的节点分别是 1、2 ，反转后为 2、1 。
// 在第 3 层的节点分别是 1、1、1、1、2、2、2、2 ，反转后为 2、2、2、2、1、1、1、1 。
//
// 提示：
//
// - 树中的节点数目在范围 [1, 2^14] 内
//
// - 0 <= Node.val <= 10^5
//
// - root 是一棵 完美 二叉树
//
// 【算法思路】
// 先通过 BFS 层序遍历将完美二叉树每一层的节点值收集到二维数组 vals 中，遇到奇数层时直接反转该层的数组。
// 再依据完美二叉树的满二叉索引规律（第 i 层第 j 个节点的左右子节点位于第 i+1 层的 2j 与 2j+1），递归重建整棵二叉树并返回根节点。
// 【图示推演】
// 以 root = [2, 3, 5, 8, 13, 21, 34] 为例：
//   BFS 收集各层值：vals = [[2], [3, 5], [8, 13, 21, 34]]
//   反转奇数层 (d=1)：vals = [[2], [5, 3], [8, 13, 21, 34]]
//   按 (i+1, 2j) 与 (i+1, 2j+1) 递归重建得 [2, 5, 3, 8, 13, 21, 34]
// 【复杂度分析】
// 时间复杂度：O(n)，BFS 收集与递归重建各访问每个节点一次。
// 空间复杂度：O(n)，用于存储层序值数组与队列。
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
    fn create_tree(vals: &Vec<Vec<i32>>, i: usize, j: usize) -> Option<Rc<RefCell<TreeNode>>> {
        if i == vals.len() {
            return None;
        }
        Some(Rc::new(RefCell::new(TreeNode {
            val: vals[i][j],
            // 按完美二叉树索引规律递归构建左右子树
            left: Self::create_tree(vals, i + 1, j * 2),
            right: Self::create_tree(vals, i + 1, j * 2 + 1),
        })))
    }

    pub fn reverse_odd_levels(
        root: Option<Rc<RefCell<TreeNode>>>,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        let mut queue = VecDeque::new();
        queue.push_back(root);
        let mut d = 0;
        let mut vals = Vec::new();
        while !queue.is_empty() {
            let mut val = Vec::new();
            for _ in 0..queue.len() {
                let mut node = queue.pop_front().unwrap();
                let mut node = node.as_mut().unwrap().borrow_mut();
                val.push(node.val);
                if node.left.is_some() {
                    queue.push_back(node.left.take());
                }
                if node.right.is_some() {
                    queue.push_back(node.right.take());
                }
            }
            // 奇数层反转该层的节点值数组
            if d % 2 == 1 {
                val.reverse();
            }
            vals.push(val);
            d += 1;
        }
        // 根据处理后的层序数组重建并返回二叉树
        Self::create_tree(&vals, 0, 0)
    }
}
