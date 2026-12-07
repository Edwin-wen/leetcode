// ============================================================================
// 1161. 最大层内元素和 - 方法一：BFS
// 【题目描述】
// 给你一个二叉树的根节点 root。设根节点位于二叉树的第 1 层，而根节点的子节点位于第 2 层，依此类推。
//
// 返回总和 最大 的那一层的层号 x。如果有多层的总和一样大，返回其中 最小 的层号 x。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,7,0,7,-8,null,null]
// 输出：2
// 解释：
// 第 1 层各元素之和为 1，
// 第 2 层各元素之和为 7 + 0 = 7，
// 第 3 层各元素之和为 7 + -8 = -1，
// 所以我们返回第 2 层的层号，它的层内元素之和最大。
//
// 示例 2：
//
// 输入：root = [989,null,10250,98693,-89388,null,null,null,-32127]
// 输出：2
//
// 提示：
//
// - 树中的节点数在 [1, 10^4]范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 使用队列按层进行广度优先搜索（BFS），每轮取出当前层全部节点并累加其节点值得到该层元素和 s，同时将子节点加入队列。
// 维护全局最大层和 mx 与对应层号 ans；仅当 s 严格大于 mx 时才更新，从而在多层并列最大时自动保留最小层号。
// 【图示推演】
// 以 root = [1, 7, 0, 7, -8, null, null] 为例：
//   第 1 层: [1]      -> s = 1,  mx = 1, ans = 1
//   第 2 层: [7, 0]   -> s = 7,  mx = 7, ans = 2
//   第 3 层: [7, -8]  -> s = -1, mx = 7, ans = 2
// 最终返回最大层和对应的最小层号 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列最多存储一层节点。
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
    pub fn max_level_sum(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut q = VecDeque::new();
        if let Some(r) = root {
            q.push_back(r);
        }

        let mut i = 0;
        let mut mx = i32::MIN;
        let mut ans = 0;

        while !q.is_empty() {
            i += 1;
            let mut s = 0;
            let sz = q.len();

            // 按当前层节点数出队并累加本层元素和
            for _ in 0..sz {
                let node = q.pop_front().unwrap();
                let node = node.borrow();

                s += node.val;

                // 将非空左右子节点克隆指针后入队
                if let Some(left) = node.left.clone() {
                    q.push_back(left);
                }
                if let Some(right) = node.right.clone() {
                    q.push_back(right);
                }
            }

            // 严格大于当前最大值时更新结果层号
            if s > mx {
                mx = s;
                ans = i;
            }
        }

        ans
    }
}
