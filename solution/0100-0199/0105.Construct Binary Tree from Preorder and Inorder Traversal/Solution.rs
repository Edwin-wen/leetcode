// ============================================================================
// 105. 从前序与中序遍历序列构造二叉树 - 方法一：哈希表 + 分治递归
//
// 【题目描述】
// 给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并返回其根节点。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
// 输出: [3,9,20,null,null,15,7]
//
// 示例 2:
//
// 输入: preorder = [-1], inorder = [-1]
// 输出: [-1]
//
// 提示:
//
// - 1 <= preorder.length <= 3000
//
// - inorder.length == preorder.length
//
// - -3000 <= preorder[i], inorder[i] <= 3000
//
// - preorder 和 inorder 均 无重复 元素
//
// - inorder 均出现在 preorder
//
// - preorder 保证 为二叉树的前序遍历序列
//
// - inorder 保证 为二叉树的中序遍历序列
//
// 【算法思路】
// 前序遍历的顺序为「根 -> 左子树 -> 右子树」，中序遍历为「左子树 -> 根 -> 右子树」。
// 1. 题目保证节点值互不相同，先用哈希表 d 预处理中序序列中每个值对应的下标，实现 O(1) 定位根节点；
// 2. 设计递归函数 dfs(i, j, n)，表示以 preorder[i..i+n-1] 和 inorder[j..j+n-1] 构造长度为 n 的子树：
//    - 取当前前序首元素 v = preorder[i] 作为根，查表得其在中序中的下标 k = d[v]；
//    - 左子树节点数为 left_len = k - j，右子树节点数为 n - 1 - left_len；
//    - 递归构造左子树 dfs(i + 1, j, k - j) 与右子树 dfs(i + 1 + k - j, k + 1, n - 1 - (k - j))。
//
// 【图示推演】
// 以 preorder = [3, 9, 20, 15, 7], inorder = [9, 3, 15, 20, 7] 为例：
// 根节点 v = preorder[0] = 3，在中序下标 k = 1：
//   preorder: [3] | [9] | [20, 15, 7]   (左长 k-j = 1，右长 5-1-1 = 3)
//   inorder:  [9] | [3] | [15, 20, 7]
//              ╱           ╲
//         左子树 [9]     右子树 [20,15,7] -> 根 20，左 15，右 7
//
// 【复杂度分析】
// 时间复杂度：O(n)，哈希表预处理与每个节点构造均为常数时间；空间复杂度：O(n)，哈希表及递归栈空间。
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
    pub fn build_tree(preorder: Vec<i32>, inorder: Vec<i32>) -> Option<Rc<RefCell<TreeNode>>> {
        let mut d = HashMap::new();
        // 将中序遍历的值与下标存入 HashMap
        for (i, &x) in inorder.iter().enumerate() {
            d.insert(x, i);
        }
        Self::dfs(&preorder, &d, 0, 0, preorder.len())
    }

    pub fn dfs(
        preorder: &Vec<i32>,
        d: &HashMap<i32, usize>,
        i: usize,
        j: usize,
        n: usize,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        // 空子树区间返回 None
        if n <= 0 {
            return None;
        }
        let v = preorder[i];
        // 根据根节点在中序中的位置 k 计算左右子树长度
        let k = d[&v];
        let mut root = TreeNode::new(v);
        root.left = Self::dfs(preorder, d, i + 1, j, k - j);
        // 切分右子树对应的前序与中序子区间并递归建树
        root.right = Self::dfs(preorder, d, i + k - j + 1, k + 1, n - k + j - 1);
        Some(Rc::new(RefCell::new(root)))
    }
}
