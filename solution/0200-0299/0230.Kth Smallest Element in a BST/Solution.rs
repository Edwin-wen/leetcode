// ============================================================================
// 230. 二叉搜索树中第 K 小的元素 - 方法一：中序遍历
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列天然严格递增，因此中序遍历访问到的第 k 个节点即为整棵树第 k 小的元素。
// 使用显式栈模拟中序遍历：不断向左下压栈直至为空，每次弹栈访问节点时将 k 减 1，一旦 k == 0 立刻返回当前节点值，从而无需遍历完后续节点。
//
// 【图示推演】
// 以 BST root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例：
//   压左链入栈: [5, 3, 2, 1]
//   弹出 1 -> k=2 (右空)
//   弹出 2 -> k=1 (右空)
//   弹出 3 -> k=0 => 命中！直接返回 3（节点 4、5、6 无需访问）。
//
// 【复杂度分析】
// 时间复杂度：O(H + k)，其中 H 为树高（平衡时 O(log n)，最坏退化为 O(n)），先沿左链下探 H 步再弹出 k 个节点。
// 空间复杂度：O(H)，显式栈最多保存从根到叶路径上的 H 个节点。
//
// 【语言实现说明】
// Rust 版本采用递归中序遍历，将结果收集至容量为 k 的数组并在长度达到 k 时提前返回。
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
    fn dfs(root: Option<Rc<RefCell<TreeNode>>>, res: &mut Vec<i32>, k: usize) {
        if let Some(node) = root {
            let mut node = node.borrow_mut();
            // 先递归遍历左子树以保持升序收集
            Self::dfs(node.left.take(), res, k);
            // 记录当前节点值，若已收集满 k 个元素则剪枝返回
            res.push(node.val);
            if res.len() >= k {
                return;
            }
            // 数量未达 k 时继续递归遍历右子树
            Self::dfs(node.right.take(), res, k);
        }
    }
    pub fn kth_smallest(root: Option<Rc<RefCell<TreeNode>>>, k: i32) -> i32 {
        let k = k as usize;
        let mut res: Vec<i32> = Vec::with_capacity(k);
        Self::dfs(root, &mut res, k);
        res[k - 1]
    }
}
