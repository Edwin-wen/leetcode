// ============================================================================
// 513. 找树左下角的值 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root。
//
// 请找出该二叉树的 最底层 最左边 节点的值。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：1
// 解释：最后一行是 [1, 3]，因此最左边的值是 1。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：[1,2,3,4,null,5,6,null,null,7]
// 输出：7
// 解释：最后一层只有节点 7。
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 按层从左到右进行 BFS 层序遍历，每进入新的一层时，队首节点恰好就是当前层的最左侧节点。
// 因此在每层循环开始前用队首节点值覆盖 ans，当整棵树层序遍历结束时，ans 记录的就是最底层最左节点的值。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, null, 5, 6, null, null, 7] 为例：
// 第 1 层：[1] -> ans = 1
// 第 2 层：[2, 3] -> ans = 2
// 第 3 层：[4, 5, 6] -> ans = 4
// 第 4 层：[7] -> ans = 7 -> 队列空，返回 7
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
//
// 【语言实现说明】
// Rust 实现使用 take() 将左右子节点从 RefCell 中直接移入队列，避免多余的 Rc::clone。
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
    pub fn find_bottom_left_value(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut queue = VecDeque::new();
        queue.push_back(root);
        let mut res = 0;
        while !queue.is_empty() {
            // 读取当前层最左端队首节点的值
            res = queue.front().unwrap().as_ref().unwrap().borrow_mut().val;
            for _ in 0..queue.len() {
                let node = queue.pop_front().unwrap();
                // 可变借用当前节点并通过 take() 移出非空左右子树入队
                let mut node = node.as_ref().unwrap().borrow_mut();
                if node.left.is_some() {
                    queue.push_back(node.left.take());
                }
                if node.right.is_some() {
                    queue.push_back(node.right.take());
                }
            }
        }
        // 层序遍历结束时 res 为最底层最左节点的值
        res
    }
}
