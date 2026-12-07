// ============================================================================
// 199. 二叉树的右视图 - 方法二：DFS（根 -> 右 -> 左）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
//
// 示例 1：
//
// 输入：root = [1,2,3,null,5,null,4]
//
// 输出：[1,3,4]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,null,null,null,5]
//
// 输出：[1,3,4,5]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [1,null,3]
//
// 输出：[1,3]
//
// 示例 4：
//
// 输入：root = []
//
// 输出：[]
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,100]
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 采用「根 -> 右子树 -> 左子树」的先右后左深度优先遍历，并携带当前深度 depth（根节点 depth = 0）。
// 由于同一深度的节点总是右半侧先于左半侧被访问，当且仅当首次抵达深度 depth 时（此时恰好满足 ans.size() == depth），当前节点必为该层最右节点。
// 此时将其值加入 ans，同一深度后续访问到的左侧节点因 ans.size() > depth 而自动跳过。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 5, null, 4]
// 访问 1 (d=0): len=0 == 0 -> ans=[1]
//   先右访问 3 (d=1): len=1 == 1 -> ans=[1, 3]
//     先右访问 4 (d=2): len=2 == 2 -> ans=[1, 3, 4]
//   回溯再左访问 2 (d=1): len=3 != 1（跳过）-> 访问 5 (d=2): len=3 != 2（跳过）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅访问一次（n 为节点数）。
// - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏退化为链时为 O(n)。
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
    pub fn right_side_view(root: Option<Rc<RefCell<TreeNode>>>) -> Vec<i32> {
        let mut ans = Vec::new();
        fn dfs(node: Option<Rc<RefCell<TreeNode>>>, depth: usize, ans: &mut Vec<i32>) {
            if let Some(node_ref) = node {
                let node = node_ref.borrow();
                // 第一次到达深度 depth 时录入节点值
                if ans.len() == depth {
                    ans.push(node.val);
                }
                // 先访问右子树，保证每层最先被访问到的是最右节点
                dfs(node.right.clone(), depth + 1, ans);
                // 再访问左子树
                dfs(node.left.clone(), depth + 1, ans);
            }
        }
        dfs(root, 0, &mut ans);
        ans
    }
}
