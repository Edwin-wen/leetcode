// ============================================================================
// 530. 二叉搜索树的最小绝对差 - 方法二：显式栈迭代中序遍历
//
// 【题目描述】
// 给你一个二叉搜索树的根节点 root ，返回 树中任意两不同节点值之间的最小差值 。
//
// 差值是一个正数，其数值等于两值之差的绝对值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [4,2,6,1,3]
// 输出：1
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,0,48,null,null,12,49]
// 输出：1
//
// 提示：
//
// - 树中节点的数目范围是 [2, 10^4]
//
// - 0 <= Node.val <= 10^5
//
// 注意：本题与 783 https://leetcode.cn/problems/minimum-distance-between-bst-nodes/ 相同
//
// 【算法思路】
// 当节点数达 10^4 且树退化为单链时，递归中序遍历可能导致栈溢出；改用显式栈模拟状态机进行迭代中序遍历。
// 栈中每个元素保存 (node, state)：state == 0 表示首次访问，先压入 (node, 1) 再压入左孩子 (node.left, 0)；state == 1 表示左子树已完成遍历。
// 弹出 state == 1 的节点时，用当前节点值与前驱 pre 的差更新 ans，刷新 pre = node.val，再将右孩子 (node.right, 0) 压栈。
//
// 【图示推演】
// 示例：root = [4, 2, 6]，初始栈 [(4, 0)], pre = -inf
// 弹 (4,0) -> 压 (4,1), (2,0); 弹 (2,0) -> 压 (2,1), (null,0)
// 弹 (2,1) -> 更新 pre=2; 弹 (4,1) -> ans = 4-2 = 2, pre=4, 压 (6,0)
// 弹 (6,0) -> 压 (6,1); 弹 (6,1) -> ans = min(2, 6-4) = 2 -> 返回 2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈两次、出栈两次，n 为节点总数。
// - 空间复杂度：O(n)，显式栈最多同时存储 O(n) 个栈帧。
//
// 【语言实现说明】
// Rust 通过局部作用域限定 RefCell 借用生命周期，确保在释放借用后再移动节点所有权。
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
    pub fn get_minimum_difference(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        const INF: i32 = 1 << 30;
        let mut ans = INF;
        let mut pre = -INF;
        // 显式栈存放 (节点, 状态)：0 为展开左子树，1 为结算当前节点
        let mut stk = vec![(root, 0)];
        while let Some((node, state)) = stk.pop() {
            if let Some(node) = node {
                // 首次出栈先克隆左孩子并重压 (node, 1)，再压入左孩子
                if state == 0 {
                    let left = node.borrow().left.clone();
                    stk.push((Some(node), 1));
                    if left.is_some() {
                        stk.push((left, 0));
                    }
                } else {
                    // 在块作用域内借用节点计算差值并克隆右孩子，随后将右孩子压栈
                    let right = {
                        let b = node.borrow();
                        ans = ans.min(b.val - pre);
                        pre = b.val;
                        b.right.clone()
                    };
                    if right.is_some() {
                        stk.push((right, 0));
                    }
                }
            }
        }
        ans
    }
}
