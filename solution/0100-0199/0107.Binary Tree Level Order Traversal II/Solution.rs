// ============================================================================
// 107. 二叉树的层序遍历 II - 方法一：BFS + 结果反转
//
// 【题目描述】
// 给你二叉树的根节点 root ，返回其节点值 自底向上的层序遍历 。 （即按从叶子节点所在层到根节点所在的层，逐层从左向右遍历）
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：[[15,7],[9,20],[3]]
//
// 示例 2：
//
// 输入：root = [1]
// 输出：[[1]]
//
// 示例 3：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点数目在范围 [0, 2000] 内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 题目要求自底向上逐层返回节点值，但每层内部依然是从左向右。
// 1. 首先执行标准的自顶向下广度优先搜索（BFS），逐层将每层节点值列表存入 ans；
// 2. 每轮锁定当前队列大小，依次出队并按先左后右将其非空子节点入队；
// 3. 整棵树遍历结束后，将 ans 整体逆序（或通过双端链表头插），即得自底向上的层序结果。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
// BFS 按层正向收集：
//   第 1 层 -> [3]
//   第 2 层 -> [9, 20]
//   第 3 层 -> [15, 7]
// 整体反转 ans：[[3], [9, 20], [15, 7]]  ==>  [[15, 7], [9, 20], [3]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，BFS 访问每个节点一次且末尾反转层数组总耗时不超过 O(n)；空间复杂度：O(n)，队列占用 O(n) 空间。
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
use std::{cell::RefCell, collections::VecDeque, rc::Rc};
impl Solution {
    pub fn level_order_bottom(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<Vec<i32>> {
        let mut ans = Vec::new();
        if let Some(root_node) = root {
            let mut q = VecDeque::new();
            q.push_back(root_node);
            while !q.is_empty() {
                let mut t = Vec::new();
                // 快照本层节点数，逐个出队并收集节点值
                for _ in 0..q.len() {
                    if let Some(node) = q.pop_front() {
                        let node_ref = node.borrow();
                        t.push(node_ref.val);
                        // 通过 Rc::clone 复制子节点的智能指针并压入队列
                        if let Some(ref left) = node_ref.left {
                            q.push_back(Rc::clone(left));
                        }
                        if let Some(ref right) = node_ref.right {
                            q.push_back(Rc::clone(right));
                        }
                    }
                }
                ans.push(t);
            }
        }
        // 就地反转外层向量，使深层节点排在最前
        ans.reverse();
        ans
    }
}
