// ============================================================================
// 653. 两数之和 IV - 输入二叉搜索树 - 方法三：哈希表 + 显式栈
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
// 使用显式栈模拟深度优先遍历（前序），在保持先根后左再右遍历顺序的同时避免递归栈溢出。
// 弹出栈顶节点 node 时，先查询 k - node.val 是否在哈希集合 vis 中，命中则返回 true；否则把 node.val 加入 vis，并按「先右孩子、后左孩子」的顺序将非空子节点压栈（利用后进先出使左孩子先被弹出）。
//
// 【图示推演】
// 示例：root = [5, 3, 6, 2, 4, null, 7], k = 9
// 初始 stk = [5]
// 弹出 5: vis={5}, 压右 6、左 3 -> stk=[6, 3]
// 弹出 3: 9-3=6 未命中, vis={5,3}, 压右 4、左 2 -> stk=[6, 4, 2]
// 弹出 2: vis={5,3,2}; 弹出 4: 9-4=5 命中 vis -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅进栈、出栈与查表一次。
// - 空间复杂度：O(n)，显式栈和哈希集合占用 O(n) 空间。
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
use std::collections::HashSet;
use std::rc::Rc;

impl Solution {
    pub fn find_target(root: Option<Rc<RefCell<TreeNode>>>, k: i32) -> bool {
        let mut vis = HashSet::new();
        let mut stk = Vec::new();
        if root.is_some() {
            stk.push(root);
        }
        // 利用 Vec 作为显式栈进行迭代深度优先搜索
        while let Some(node) = stk.pop() {
            if let Some(node) = node {
                let (val, left, right) = {
                    let b = node.borrow();
                    (b.val, b.left.clone(), b.right.clone())
                };
                // 先查补数 k - val 是否存在，未命中再插入集合
                if vis.contains(&(k - val)) {
                    return true;
                }
                vis.insert(val);
                // 先压入右子树再压入左子树，保证出栈顺序为先左后右
                if right.is_some() {
                    stk.push(right);
                }
                if left.is_some() {
                    stk.push(left);
                }
            }
        }
        false
    }
}
