// ============================================================================
// 865. 具有所有最深节点的最小子树 - 方法一：递归（后序遍历）
// 【题目描述】
// 给定一个根为 root 的二叉树，每个节点的深度是 该节点到根的最短距离 。
//
// 返回包含原始树中所有 最深节点 的 最小子树 。
//
// 如果一个节点在 整个树 的任意节点之间具有最大的深度，则该节点是 最深的 。
//
// 一个节点的 子树 是该节点加上它的所有后代的集合。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,5,1,6,2,0,8,null,null,7,4]
// 输出：[2,7,4]
// 解释：
// 我们返回值为 2 的节点，在图中用黄色标记。
// 在图中用蓝色标记的是树的最深的节点。
// 注意，节点 5、3 和 2 包含树中最深的节点，但节点 2 的子树最小，因此我们返回它。
//
// 示例 2：
//
// 输入：root = [1]
// 输出：[1]
// 解释：根节点是树中最深的节点。
//
// 示例 3：
//
// 输入：root = [0,1,3,null,2]
// 输出：[2]
// 解释：树中最深的节点为 2 ，有效子树为节点 2、1 和 0 的子树，但节点 2 的子树最小。
//
// 提示：
//
// - 树中节点的数量在 [1, 500] 范围内。
//
// - 0 <= Node.val <= 500
//
// - 每个节点的值都是 独一无二 的。
//
// 注意：本题与力扣 1123 重复：https://leetcode.cn/problems/lowest-common-ancestor-of-deepest-leaves
//
// 【算法思路】
// 包含全树所有最深节点的最小子树，等价于所有最深叶子节点的最近公共祖先。
// 设计后序递归函数 dfs(root)，同时向上返回二元组 (包含当前子树最深节点的最小子树根, 当前子树最大深度)。
// 若左子树深度 ld > 右子树深度 rd，最深节点全在左子树，返回 (l, ld + 1)；若 ld < rd 则全在右子树，返回 (r, rd + 1)；若 ld == rd 说明左右两棵子树拥有相同最大深度，当前 root 即为最近公共祖先，返回 (root, ld + 1)。
//
// 【图示推演】
// 树: 3 ─> (5 ─> (6, 2 ─> (7, 4)), 1 ─> (0, 8))
// dfs(7)=(7,1), dfs(4)=(4,1) ─> dfs(2): ld=1==rd=1 ─> 返回 (2, 2)
// dfs(6)=(6,1) ─> dfs(5): ld=1 < rd=2 ─> 返回 (2, 3)
// dfs(1): 左右深度均为 1 ─> 返回 (1, 2)
// dfs(3): 左深 3 > 右深 2 ─> 返回 (2, 4), 最终答案节点 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，一次后序遍历访问每个节点一次。
// 空间复杂度：O(n)，递归栈空间最坏为树高 O(n)。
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
    pub fn subtree_with_all_deepest(
        root: Option<Rc<RefCell<TreeNode>>>,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        fn dfs(root: Option<Rc<RefCell<TreeNode>>>) -> (Option<Rc<RefCell<TreeNode>>>, i32) {
            if let Some(node) = root {
                let left = node.borrow().left.clone();
                let right = node.borrow().right.clone();

                // 递归求得左右子树的候选最小子树节点与深度
                let (l, ld) = dfs(left);
                let (r, rd) = dfs(right);

                // 比较左右子树深度，偏深一侧继承其候选节点
                if ld > rd {
                    (l, ld + 1)
                } else if ld < rd {
                    (r, rd + 1)
                } else {
                    // 左右最大深度相等时，当前节点即覆盖所有最深叶子
                    (Some(node), ld + 1)
                }
            } else {
                (None, 0)
            }
        }

        dfs(root).0
    }
}
