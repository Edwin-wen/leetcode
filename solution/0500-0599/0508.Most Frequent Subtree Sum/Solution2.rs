// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法二：哈希表 + 显式栈后序遍历
//
// 【题目描述】
// 给你一个二叉树的根结点 root ，请返回出现次数最多的子树元素和。如果有多个元素出现的次数相同，返回所有出现次数最多的子树元素和（不限顺序）。
//
// 一个结点的 「子树元素和」 定义为以该结点为根的二叉树上所有结点的元素之和（包括结点本身）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入: root = [5,2,-3]
// 输出: [2,-3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入: root = [5,2,-5]
// 输出: [2]
//
// 提示:
//
// - 节点数在 [1, 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 为避免极端退化链树（节点数达 10^4）导致递归调用栈溢出，使用显式栈模拟后序遍历：每个栈帧记录 (node, state)，state=0 表示首次展开，先压回 (node, 1) 再压入右、左子节点。
// 当以 state=1 弹出时，左右子树和已计算并保存在映射 sub 中，由此算得当前子树和 s 并更新频次表 cnt 与 sub[node]，最后筛选出现次数等于最大频次 mx 的全部子树和。
//
// 【图示推演】
// 显式栈后序流转：
// 弹出 (node, 0) -> 入栈 (node, 1), (right, 0), (left, 0)
// 待左右子树均以 state=1 算完并写入 sub 后，弹出 (node, 1)：
// s = node.val + sub[left] + sub[right] -> 更新 cnt[s] 与 sub[node]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
//
// 【语言实现说明】
// Rust 使用 Rc::as_ptr(&node) as usize 作为节点唯一键，并在插入前显式 drop(b) 释放 RefCell 借用。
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
use std::collections::HashMap;
use std::rc::Rc;

impl Solution {
    pub fn find_frequent_tree_sum(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut cnt: HashMap<i32, i32> = HashMap::new();
        let mut sub: HashMap<usize, i32> = HashMap::new();
        let mut stk = vec![(root, 0)];
        while let Some((node, state)) = stk.pop() {
            if let Some(node) = node {
                // state == 0 时克隆左右子树指针，先压回状态 1 再依次入栈右、左节点
                if state == 0 {
                    let (left, right) = {
                        let b = node.borrow();
                        (b.left.clone(), b.right.clone())
                    };
                    stk.push((Some(node), 1));
                    if right.is_some() {
                        stk.push((right, 0));
                    }
                    if left.is_some() {
                        stk.push((left, 0));
                    }
                } else {
                    let b = node.borrow();
                    // 通过节点裸指针地址从 sub 中查找左右子树和
                    let l = b
                        .left
                        .as_ref()
                        .map(|n| sub[&(Rc::as_ptr(n) as usize)])
                        .unwrap_or(0);
                    let r = b
                        .right
                        .as_ref()
                        .map(|n| sub[&(Rc::as_ptr(n) as usize)])
                        .unwrap_or(0);
                    let s = l + r + b.val;
                    *cnt.entry(s).or_insert(0) += 1;
                    // 显式释放 RefCell 借用后再写入当前节点子树和
                    drop(b);
                    sub.insert(Rc::as_ptr(&node) as usize, s);
                }
            }
        }
        let mx = cnt.values().cloned().max().unwrap_or(0);
        cnt.into_iter()
            .filter(|&(_, v)| v == mx)
            .map(|(k, _)| k)
            .collect()
    }
}
