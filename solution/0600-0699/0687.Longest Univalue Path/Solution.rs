// ============================================================================
// 687. 最长同值路径 - 方法一：树形 DFS
//
// 【题目描述】
// 给定一个二叉树的 root ，返回 最长的路径的长度 ，这个路径中的 每个节点具有相同值 。 这条路径可以经过也可以不经过根节点。
//
// 两个节点之间的路径长度 由它们之间的边数表示。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [5,4,5,1,1,5]
// 输出：2
//
// 示例 2:
//
// [图示见题面]
//
// 输入：root = [1,4,5,4,4,5]
// 输出：2
//
// 提示:
//
// - 树的节点数的范围是 [0, 10^4]
//
// - -1000 <= Node.val <= 1000
//
// - 树的深度将不超过 1000
//
// 【算法思路】
// 同值路径既可以是一条从祖先到后代的直链，也可以在某个节点 root 处「左支 + 根 + 右支」拐弯拼接，路径长度按边数统计。
// 设计递归函数 dfs(root)，返回以 root 为上端点、只能向左右其中一侧向下延伸的最长同值路径边数。
// 先递归求得左、右子树各自向下延伸的最长同值边数 l 和 r：若左孩子存在且值等于 root.val，则左分支可接上当前边，令 l = l + 1，否则清零；右分支同理处理 r。
// 以 root 为拐点的完整同值路径长度为 l + r，用其更新全局最大值 ans；而 root 能继续向上提供给父节点的只能是单侧最长边数 max(l, r)。
//
// 【图示推演】
// 示例：root = [5, 4, 5, 1, 1, 5]
//         5(A)
//        ╱    ╲
//      4       5(B)
//     ╱ ╲        ╲
//    1   1        5(C)
// 1) 叶节点 1、1、5(C) 返回 0
// 2) 节点 4：左右孩子值均为 1 != 4 -> l=0, r=0，返回 0
// 3) 节点 5(B)：右孩子 5(C) 同值 -> l=0, r=0+1=1，ans=max(0, 1)=1，返回 1
// 4) 根 5(A)：左 4!=5 -> l=0；右 5(B)==5 -> r=1+1=2，ans=max(1, 0+2)=2
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅在 DFS 中被访问一次，n 为节点总数。
// - 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)。
//
// 【语言实现说明】
// Rust 实现通过递归参数 target 将父节点的值向下传递，在子节点返回时直接判断是否与父节点同值：与 target 相等则向上返回 max(left, right) + 1，否则返回 0，与在父节点判断逻辑等价。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, target: i32, ans: &mut i32) -> i32 {
        if root.is_none() {
            return 0;
        }

        let root = root.as_ref().unwrap().borrow();
        // 以当前节点值作为目标值，递归求左右子树贡献的同值边数
        let left = Self::dfs(&root.left, root.val, ans);
        let right = Self::dfs(&root.right, root.val, ans);

        // 左右子树返回的均是与当前节点同值的边数，直接相加更新答案
        *ans = (*ans).max(left + right);

        // 若当前节点值等于父节点传入的 target，向上反馈单侧最大边数加 1
        if root.val == target {
            return left.max(right) + 1;
        }

        0
    }

    pub fn longest_univalue_path(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        if root.is_none() {
            return 0;
        }

        let mut ans = 0;
        Self::dfs(&root, root.as_ref().unwrap().borrow().val, &mut ans);
        ans
    }
}
