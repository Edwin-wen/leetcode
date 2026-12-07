// ============================================================================
// 124. 二叉树中的最大路径和 - 方法一：递归
//
// 【题目描述】
// 二叉树中的 路径 被定义为一条节点序列，序列中每对相邻节点之间都存在一条边。同一个节点在一条路径序列中 至多出现一次 。该路径 至少包含一个 节点，且不一定经过根节点。
//
// 路径和 是路径中各节点值的总和。
//
// 给你一个二叉树的根节点 root ，返回其 最大路径和 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,3]
// 输出：6
// 解释：最优路径是 2 -> 1 -> 3 ，路径和为 2 + 1 + 3 = 6
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [-10,9,20,null,null,15,7]
// 输出：42
// 解释：最优路径是 15 -> 20 -> 7 ，路径和为 15 + 20 + 7 = 42
//
// 提示：
//
// - 树中节点数目范围是 [1, 3 * 10^4]
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 二叉树中任意一条路径必然有唯一的「最高点」（即路径上最靠近根的节点），路径在该节点处可能同时连接左子树的一条向下链和右子树的一条向下链。
// 定义 dfs(node) 返回以 node 为起点、向子树方向延伸的「单侧最大链和」（负贡献则舍弃并截断为 0）。
// 在后序遍历拿到左右子树的非负最大贡献 left、right 后，以当前节点为最高点的完整路径和为 node.val + left + right，用它更新全局最大值 ans；而向上返回给父节点时只能选左右中较大的一条链，即 node.val + max(left, right)。
//
// 【图示推演】
// 示例：root = [-10, 9, 20, null, null, 15, 7]
//        -10
//       ╱   ╲
//      9    20
//          ╱  ╲
//         15   7
// dfs(15)=15, dfs(7)=7 -> 节点20处 ans=max(-inf, 20+15+7)=42, 返回 20+15=35
// 节点-10处: left=max(0,9)=9, right=max(0,35)=35, ans=max(42, -10+9+35)=42 -> 返回 42
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被递归访问一次，n 为节点总数。
// - 空间复杂度：O(n)，递归调用栈深度最坏可达树高 O(n)。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, res: &mut i32) -> i32 {
        if root.is_none() {
            return 0;
        }
        let node = root.as_ref().unwrap().borrow();
        // 取左右子树贡献与 0 的最大值，丢弃负收益分支
        let left = (0).max(Self::dfs(&node.left, res));
        let right = (0).max(Self::dfs(&node.right, res));
        // 更新以当前节点为最高点连接左右两链的最大路径和
        *res = (node.val + left + right).max(*res);
        // 向上只返回单侧较大链加上当前节点值
        node.val + left.max(right)
    }

    pub fn max_path_sum(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        // 节点最小值为 -1000，初值设为 -1000 即可覆盖所有单节点路径
        let mut res = -1000;
        Self::dfs(&root, &mut res);
        res
    }
}
