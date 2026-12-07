// ============================================================================
// 100. 相同的树 - 方法一：DFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 两棵二叉树相同，当且仅当它们的根节点相同，且各自的左子树相同、右子树也相同。
// 递归基线：若 p 和 q 同为空（p == q）则返回 true；若仅一方为空或节点值不等（p.val != q.val）则返回 false；否则递归检验左右子树 isSameTree(p.left, q.left) && isSameTree(p.right, q.right)。
//
// 【图示推演】
// 示例：p = [1, 2, 1], q = [1, 1, 2]
//      1           1
//     ╱ ╲         ╱ ╲
//    2   1       1   2
// 1) 比较根：p(1) == q(1)，继续比较左子树
// 2) 比较左子：p.left(2) != q.left(1) -> 返回 false，短路终止
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))，至多访问两树中较小节点数；空间复杂度：O(min(m, n))，递归栈深度。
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
    fn dfs(p: &Option<Rc<RefCell<TreeNode>>>, q: &Option<Rc<RefCell<TreeNode>>>) -> bool {
        // 同为 None 时结构相同
        if p.is_none() && q.is_none() {
            return true;
        }
        // 仅一方为 None 时结构不对称，返回 false
        if p.is_none() || q.is_none() {
            return false;
        }
        let r1 = p.as_ref().unwrap().borrow();
        let r2 = q.as_ref().unwrap().borrow();
        // 校验当前值相等，并递归比对左右子引用
        r1.val == r2.val && Self::dfs(&r1.left, &r2.left) && Self::dfs(&r1.right, &r2.right)
    }

    pub fn is_same_tree(
        p: Option<Rc<RefCell<TreeNode>>>,
        q: Option<Rc<RefCell<TreeNode>>>,
    ) -> bool {
        Self::dfs(&p, &q)
    }
}
