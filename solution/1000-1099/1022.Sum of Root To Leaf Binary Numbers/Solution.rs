// ============================================================================
// 1022. 从根到叶的二进制数之和 - 方法一：递归
//
// 【题目描述】
// 给出一棵二叉树，其上每个结点的值都是 0 或 1 。每一条从根到叶的路径都代表一个从最高有效位开始的二进制数。
//
// - 例如，如果路径为 0 -> 1 -> 1 -> 0 -> 1，那么它表示二进制数 01101，也就是 13 。
//
// 对树上的每一片叶子，我们都要找出从根到该叶子的路径所表示的数字。
//
// 返回这些数字之和。题目数据保证答案是一个 32 位 整数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,0,1,0,1,0,1]
// 输出：22
// 解释：(100) + (101) + (110) + (111) = 4 + 5 + 6 + 7 = 22
//
// 示例 2：
//
// 输入：root = [0]
// 输出：0
//
// 提示：
//
// - 树中的节点数在 [1, 1000] 范围内
//
// - Node.val 仅为 0 或 1
//
// 【算法思路】
// 每条从根节点到叶节点的路径对应一个从高位到低位的二进制数。沿着树向下递归时，把父节点传下的路径前缀值 x 左移一位并或上当前节点值 root.val，即 x = (x << 1) | root.val。
// 若当前节点为空，说明不存在有效路径，返回 0。
// 若当前节点左右子树皆为空（即叶节点），直接返回累计好的二进制数 x；否则递归返回左右子树的路径和之和。
//
// 【图示推演】
// 以 root = [1, 0, 1, 0, 1, 0, 1] 为例：
//         1 (x=1)
//       ╱         ╲
//     0 (10=2)    1 (11=3)
//    ╱   ╲       ╱   ╲
//   0(4)  1(5)  0(6)  1(7)
// 叶子总和 = 4 + 5 + 6 + 7 = 22。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
// 空间复杂度：O(n)，最坏情况（链状树）递归调用栈深度为 n。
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
    pub fn sum_root_to_leaf(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        fn dfs(node: Option<Rc<RefCell<TreeNode>>>, x: i32) -> i32 {
            if let Some(n) = node {
                let n_ref = n.borrow();
                // 将父路径值左移一位并合并当前节点二进制位
                let x = (x << 1) | n_ref.val;

                // 左右子节点均为 None 即叶节点，直接返回路径值 x
                if n_ref.left.is_none() && n_ref.right.is_none() {
                    return x;
                }

                // 递归汇总左右子树的路径二进制和
                dfs(n_ref.left.clone(), x) + dfs(n_ref.right.clone(), x)
            } else {
                0
            }
        }

        dfs(root, 0)
    }
}
