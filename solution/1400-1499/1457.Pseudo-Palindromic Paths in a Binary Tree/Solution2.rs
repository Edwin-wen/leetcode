// ============================================================================
// 1457. 二叉树中的伪回文路径 - 方法二：显式栈迭代 + 位运算状态压缩
// 【算法思路】
// 为避免树退化为长度为 10^5 的链导致递归栈溢出，使用显式栈模拟先序遍历。
// 栈中存储 (节点, 到达该节点前的奇偶掩码 mask)；弹出后异或更新 mask ^= 1 << node.val，若为叶子节点则用 mask & (mask - 1) == 0 判定并计数，否则将右、左子节点连同新掩码压栈。
// 【图示推演】
// root = [2, 3, 1, 3, 1, null, 1]
// 入栈 (2, 0) -> 弹出更新 mask=0b100 -> 压入 (1, 0b100), (3, 0b100)
// 到达叶子 3(路径 2-3-3): mask=0b100 -> 伪回文(+1)
// 到达叶子 1(路径 2-1-1): mask=0b100 -> 伪回文(+1) -> 返回 2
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
use std::rc::Rc;

impl Solution {
    pub fn pseudo_palindromic_paths(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut ans = 0;
        let mut stk = vec![(root, 0)];
        while let Some((node, mask)) = stk.pop() {
            if let Some(node) = node {
                let node = node.borrow();
                // 异或更新路径数字奇偶掩码
                let mask = mask ^ (1 << node.val);
                if node.left.is_none() && node.right.is_none() {
                    // 叶子节点判断 mask & (mask - 1) == 0
                    if mask & (mask - 1) == 0 {
                        ans += 1;
                    }
                } else {
                    // 非叶子节点先压右子节点再压左子节点
                    stk.push((node.right.clone(), mask));
                    stk.push((node.left.clone(), mask));
                }
            }
        }
        ans
    }
}
