// ============================================================================
// 655. 输出二叉树 - 方法一：两次 DFS（先求树高再填表）
//
// 【算法思路】
// 题目规定高度为 height（根节点高度为 0，单节点树 height = 0）的二叉树需要放在 m = height + 1 行、n = 2^(height + 1) - 1 列的矩阵中。
// 因此分两步完成：第一步通过 DFS 计算树的高度 h（空节点返回 -1，非空节点返回 1 + max(左高, 右高)）；据此初始化 m x n 的空字符串矩阵。
// 第二步从根节点放置在顶行正中 (0, (n - 1) / 2) 开始再次 DFS 填表：每到一个节点 (r, c)，写入节点值字符串，若存在左、右子节点，则分别放在下一行的 (r + 1, c - 2^(h - r - 1)) 与 (r + 1, c + 2^(h - r - 1))。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4]，求得高度 h = 2 -> m = 3, n = 7
// 第 0 行：根 1 放在 c = (7-1)/2 = 3
// 第 1 行：偏移 2^(2-0-1) = 2 -> 左子 2 在 (1, 1)，右子 3 在 (1, 5)
// 第 2 行：偏移 2^(2-1-1) = 1 -> 节点 2 的右子 4 在 (2, 1+1) = (2, 2)
// 结果矩阵：[['','','','1','','',''], ['','2','','','','3',''], ['','','4','','','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，其中 h 为树高，需要初始化并填充 (h + 1) x (2^(h + 1) - 1) 的矩阵。
// - 空间复杂度：O(h)，不计返回结果矩阵，两次递归调用栈深度均为 O(h)。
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
    // 递归计算二叉树高度，空节点返回 h - 1 使根高度从 0 计
    fn get_height(root: &Option<Rc<RefCell<TreeNode>>>, h: u32) -> u32 {
        if let Some(node) = root {
            let node = node.borrow();
            return Self::get_height(&node.left, h + 1).max(Self::get_height(&node.right, h + 1));
        }
        h - 1
    }

    fn dfs(
        root: &Option<Rc<RefCell<TreeNode>>>,
        i: usize,
        j: usize,
        res: &mut Vec<Vec<String>>,
        height: u32,
    ) {
        if root.is_none() {
            return;
        }
        let node = root.as_ref().unwrap().borrow();
        // 将当前节点值写入 res[i][j]，并按 2^(height - i - 1) 偏移递归左右子树
        res[i][j] = node.val.to_string();
        Self::dfs(
            &node.left,
            i + 1,
            j - (2usize).pow(height - (i as u32) - 1),
            res,
            height,
        );
        Self::dfs(
            &node.right,
            i + 1,
            j + (2usize).pow(height - (i as u32) - 1),
            res,
            height,
        );
    }

    pub fn print_tree(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<Vec<String>> {
        let height = Self::get_height(&root, 0);
        // 计算矩阵行列尺寸 m 与 n，从顶行正中列 (n - 1) >> 1 启动填表
        let m = (height + 1) as usize;
        let n = (2usize).pow(height + 1) - 1;
        let mut res = vec![vec![String::new(); n]; m];
        Self::dfs(&root, 0, (n - 1) >> 1, &mut res, height);
        res
    }
}
