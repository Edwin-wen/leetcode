// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法二：哈希表 + BFS
//
// 【题目描述】
// 给定一个二叉搜索树 root 和一个目标结果 k，如果二叉搜索树中存在两个元素且它们的和等于给定的目标结果，则返回 true。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 9
// 输出: true
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,3,6,2,4,null,7], k = 28
// 输出: false
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4].
//
// - -10^4 <= Node.val <= 10^4
//
// - 题目数据保证，输入的 root 是一棵 有效 的二叉搜索树
//
// - -10^5 <= k <= 10^5
//
// 【算法思路】
// 将方法一的递归深度优先遍历替换为基于队列的广度优先遍历（层序遍历），避免树退化成单链时产生过深的递归调用栈。
// 将根节点入队后不断从队首弹出节点，检查其补数（或预先存入的期望补数）是否已出现在哈希集合 vis 中：若命中则返回 true，否则登记当前节点并将其非空左右子节点依次入队。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始队列 q = [5], vis = {}
// 弹出 5 -> 9-5=4 未命中 -> vis={5}, q=[3, 6]
// 弹出 3 -> 9-3=6 未命中 -> vis={5,3}, q=[6, 2, 4]
// 弹出 6 -> 9-6=3 命中 vis 中的 3 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为树节点数，每个节点出入队及哈希表操作各一次。
// - 空间复杂度：O(n)，队列与哈希集合均最多存储 O(n) 个节点元素。
//
// 【语言实现说明】
// Rust 版本采用队列实现层序 BFS，并在哈希表中直接存入期望配对的补数 k - node.val。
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
use std::collections::{HashSet, VecDeque};
use std::rc::Rc;
impl Solution {
    pub fn find_target(root: Option<Rc<RefCell<TreeNode>>>, k: i32) -> bool {
        let mut set = HashSet::new();
        let mut q = VecDeque::new();
        // 使用队列执行层序遍历（BFS）
        q.push_back(root);
        while let Some(node) = q.pop_front() {
            if let Some(node) = node {
                let mut node = node.as_ref().borrow_mut();
                // 若当前节点值命中此前存入的期望补数，直接返回 true
                if set.contains(&node.val) {
                    return true;
                }
                // 将当前节点的期望补数 k - val 写入集合，并将左右子节点入队
                set.insert(k - node.val);
                q.push_back(node.left.take());
                q.push_back(node.right.take());
            }
        }
        false
    }
}
