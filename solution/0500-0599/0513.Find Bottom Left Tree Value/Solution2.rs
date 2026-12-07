// ============================================================================
// 513. 找树左下角的值 - 方法二：深度优先搜索（DFS）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root。
//
// 请找出该二叉树的 最底层 最左边 节点的值。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：1
// 解释：最后一行是 [1, 3]，因此最左边的值是 1。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：[1,2,3,4,null,5,6,null,null,7]
// 输出：7
// 解释：最后一层只有节点 7。
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 采用先左后右的遍历顺序递归整棵树，并携带当前深度 curr（根为 1）以及全局最大深度 mx。
// 由于同深度下最左侧节点总是最先被访问到，因此仅当 curr 严格大于 mx（首次抵达更深的一层）时更新 mx 与答案 ans。
//
// 【图示推演】
// 先左后右遍历 [2, 1, 3]：
// 访问 2 (curr=1)：1 > mx(0) -> mx=1, ans=2
// 访问 1 (curr=2)：2 > mx(1) -> mx=2, ans=1
// 访问 3 (curr=2)：2 == mx(2) 不更新 -> 最终返回 1
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(h)（递归栈深度，最坏 O(n)）。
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
use std::collections::VecDeque;
use std::rc::Rc;
impl Solution {
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, cur: i32, max: &mut i32, res: &mut i32) {
        if root.is_none() {
            return;
        }
        let root = root.as_ref().unwrap().borrow();
        // 按先左后右顺序深度优先递归
        Self::dfs(&root.left, cur + 1, max, res);
        Self::dfs(&root.right, cur + 1, max, res);
        // 首次到达更深层 cur > *max 时记录该层最左节点值
        if *max < cur {
            *max = cur;
            *res = root.val;
        }
    }

    pub fn find_bottom_left_value(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let mut max = 0;
        let mut res = 0;
        // 从根节点与深度 1 启动递归求解
        Self::dfs(&root, 1, &mut max, &mut res);
        res
    }
}
