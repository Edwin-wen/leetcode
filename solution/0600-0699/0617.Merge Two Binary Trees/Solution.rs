// ============================================================================
// 617. 合并二叉树 - 方法一：递归
//
// 【题目描述】
// 给你两棵二叉树： root1 和 root2 。
//
// 想象一下，当你将其中一棵覆盖到另一棵之上时，两棵树上的一些节点将会重叠（而另一些不会）。你需要将这两棵树合并成一棵新二叉树。合并的规则是：如果两个节点重叠，那么将这两个节点的值相加作为合并后节点的新值；否则，不为 null 的节点将直接作为新二叉树的节点。
//
// 返回合并后的二叉树。
//
// 注意: 合并过程必须从两个树的根节点开始。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
// 输出：[3,4,5,5,4,null,7]
//
// 示例 2：
//
// 输入：root1 = [1], root2 = [1,2]
// 输出：[2,2]
//
// 提示：
//
// - 两棵树中的节点数目在范围 [0, 2000] 内
//
// - -10^4 <= Node.val <= 10^4
//
// 【算法思路】
// 同时从两棵树的根节点出发同步前序遍历合并：
// 若某一方当前节点为空，则直接返回另一方子树；若双方均非空，则将两节点值相加构造新节点（或累加到其中一方），并递归合并左子树与右子树。
//
// 【图示推演】
//    树1: 1       树2: 2         合并后: 3
//        ╱ ╲          ╱ ╲               ╱ ╲
//       3   2        1   3             4   5
//      ╱                ╲   ╲           ╱ ╲   ╲
//     5                  4   7         5   4   7
//   root1=null 返回 root2; root2=null 返回 root1; 均非空则相加并递归左右
//
// 【复杂度分析】
// 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))（递归栈深度），其中 m, n 分别为两棵树的节点数。
//
// 【语言实现说明】
// Rust 版本通过模式匹配判断两侧节点是否存在，并在均非空时直接通过 RefCell::borrow_mut 原地更新 root1 的节点值与左右子树（利用 Option::take 转移所有权），避免额外分配新节点。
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
    pub fn merge_trees(
        root1: Option<Rc<RefCell<TreeNode>>>,
        root2: Option<Rc<RefCell<TreeNode>>>,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        // 按左右两树当前节点存在性分四种情况匹配处理
        match (root1.is_some(), root2.is_some()) {
            (false, false) => None,
            (true, false) => root1,
            (false, true) => root2,
            (true, true) => {
                {
                    let mut r1 = root1.as_ref().unwrap().borrow_mut();
                    let mut r2 = root2.as_ref().unwrap().borrow_mut();
                    // 两节点均非空时，原地将 root2 的值累加到 root1
                    r1.val += r2.val;
                    // 通过 take 取出左右子树所有权并递归合并后写回 root1
                    r1.left = Self::merge_trees(r1.left.take(), r2.left.take());
                    r1.right = Self::merge_trees(r1.right.take(), r2.right.take());
                }
                root1
            }
        }
    }
}
