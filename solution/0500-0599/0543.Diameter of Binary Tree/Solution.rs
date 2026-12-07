// ============================================================================
// 543. 二叉树的直径 - 方法一：深度优先搜索 (DFS)
//
// 【题目描述】
// 给你一棵二叉树的根节点，返回该树的 直径 。
//
// 二叉树的 直径 是指树中任意两个节点之间最长路径的 长度 。这条路径可能经过也可能不经过根节点 root 。
//
// 两节点之间路径的 长度 由它们之间边数表示。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5]
// 输出：3
// 解释：3 ，取路径 [4,2,1,3] 或 [5,2,1,3] 的长度。
//
// 示例 2：
//
// 输入：root = [1,2]
// 输出：1
//
// 提示：
//
// - 树中节点数目在范围 [1, 10^4] 内
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 二叉树中任意一条简单路径都可以看作「以某个节点为最高拐点，向下分别延伸至左子树和右子树某节点」的路径。
// 因此经过节点 root 的最长路径边数，恰好等于其左子树最大深度 l 与右子树最大深度 r 之和（l + r）。
// 设计递归函数 dfs(root) 返回以 root 为根的子树最大深度（空节点返回 0，否则返回 1 + max(l, r)）；在回溯计算深度的同时，顺便用 l + r 更新全局最大直径 ans。
//
// 【图示推演】
// 示例：root = [1, 2, 3, 4, 5]（4、5 为 2 的左右子，3 为 1 的右子）
// 节点 4、5、3：左右深度均为 0 -> ans=0，返回深度 1
// 节点 2：l=1, r=1 -> ans = max(0, 1+1) = 2，返回深度 1 + max(1, 1) = 2
// 节点 1：l=2, r=1 -> ans = max(2, 2+1) = 3，返回深度 3 -> 最终直径 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被访问一次，n 为二叉树节点数。
// - 空间复杂度：O(n)，递归栈深度最坏情况下等于树高 O(n)。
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
    pub fn diameter_of_binary_tree(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut ans = 0;
        fn dfs(root: Option<Rc<RefCell<TreeNode>>>, ans: &mut i32) -> i32 {
            match root {
                Some(node) => {
                    let node = node.borrow();
                    // 分别递归求解左右子树高度
                    let l = dfs(node.left.clone(), ans);
                    let r = dfs(node.right.clone(), ans);

                    // 以当前节点为枢纽更新最大直径 l + r
                    *ans = (*ans).max(l + r);

                    // 返回当前子树高度 1 + max(l, r)
                    1 + l.max(r)
                }
                None => 0,
            }
        }
        dfs(root, &mut ans);
        ans
    }
}
