// ============================================================================
// 508. 出现次数最多的子树元素和 - 方法一：哈希表 + 后序 DFS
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
// 每个节点的子树元素和等于左子树和 + 右子树和 + 当前节点值，天然适合自底向上的后序遍历。
// 在递归回溯算出每棵子树和 s 后，立即在哈希表 cnt 中累加坡频次并实时维护最大频次 mx；整棵树遍历完毕后，收集 cnt 中出现次数等于 mx 的全部元素和。
//
// 【图示推演】
// 以 root = [5, 2, -3] 为例：
// 叶节点 2 -> 子树和 2 (cnt[2]=1)
// 叶节点 -3 -> 子树和 -3 (cnt[-3]=1)
// 根节点 5 -> 子树和 5 + 2 + (-3) = 4 (cnt[4]=1) -> 最大频次 mx=1，返回 [2, -3, 4]
//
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
use std::collections::HashMap;
use std::rc::Rc;

impl Solution {
    pub fn find_frequent_tree_sum(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        fn dfs(root: Option<Rc<RefCell<TreeNode>>>, cnt: &mut HashMap<i32, i32>) -> i32 {
            if let Some(node) = root {
                let l = dfs(node.borrow().left.clone(), cnt);
                let r = dfs(node.borrow().right.clone(), cnt);
                // 递归汇总左右子树和并加上当前节点值
                let s = l + r + node.borrow().val;
                // 更新哈希表 cnt 中该子树和的计数
                *cnt.entry(s).or_insert(0) += 1;
                s
            } else {
                0
            }
        }

        let mut cnt = HashMap::new();
        dfs(root, &mut cnt);

        // 求出最大频次并过滤收集所有满足条件的子树和
        let mx = cnt.values().cloned().max().unwrap_or(0);
        cnt.into_iter()
            .filter(|&(_, v)| v == mx)
            .map(|(k, _)| k)
            .collect()
    }
}
