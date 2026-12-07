// ============================================================================
// 236. 二叉树的最近公共祖先 - 方法一：递归
//
// 【题目描述】
// 给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。
//
// 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
// 输出：3
// 解释：节点 5 和节点 1 的最近公共祖先是节点 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
// 输出：5
// 解释：节点 5 和节点 4 的最近公共祖先是节点 5 。因为根据定义最近公共祖先节点可以为节点本身。
//
// 示例 3：
//
// 输入：root = [1,2], p = 1, q = 2
// 输出：1
//
// 提示：
//
// - 树中节点数目在范围 [2, 10^5] 内。
//
// - -10^9
//
// - 所有 Node.val 互不相同 。
//
// - p != q
//
// - p 和 q 均存在于给定的二叉树中。
//
// 【算法思路】
// 普通二叉树不具备值有序性，无法直接判断分支方向，需要通过后序递归在左右子树中自底向上汇总搜索结果。
// 定义递归函数返回当前子树中 p、q 的最近公共祖先（若只包含其一则返回该节点，都不包含则返回空）：若当前节点为空或等于 p、q 之一则直接返回 root；否则分别递归左右子树得到 left 与 right。若 left 和 right 均非空，说明 p、q 分处左右两侧，当前 root 即为 LCA；若仅一侧非空，则将非空侧结果继续向上传递。
//
// 【图示推演】
// 以 root=[3,5,1,6,2,0,8,null,null,7,4]，查找 p=5, q=4 为例：
//         3
//        ╱ ╲      1. 在节点 5 处命中 root == p => 直接返回 5
//       5   1        (哪怕 4 就在 5 的子树中，1 侧返回 null，
//      ╱ ╲ ╱ ╲       root=3 处 left=5, right=null => 上送 5)
//     6  2 0  8   2. 若查 p=5, q=1: 3 的 left=5, right=1 均非空
//       ╱ ╲          => 在节点 3 汇合，返回 3。
//      7   4
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点至多被遍历一次。
// 空间复杂度：O(n)，最坏链状树时递归调用栈深度达到 O(n)。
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
    pub fn lowest_common_ancestor(
        root: Option<Rc<RefCell<TreeNode>>>,
        p: Option<Rc<RefCell<TreeNode>>>,
        q: Option<Rc<RefCell<TreeNode>>>,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        // 递归基：当前节点为 None 或匹配 p、q 之一时直接返回
        if root.is_none() || root == p || root == q {
            return root;
        }
        // 克隆左右子树 Rc 指针分别进行递归查找
        let left = Self::lowest_common_ancestor(
            root.as_ref().unwrap().borrow().left.clone(),
            p.clone(),
            q.clone(),
        );
        let right = Self::lowest_common_ancestor(
            root.as_ref().unwrap().borrow().right.clone(),
            p.clone(),
            q.clone(),
        );
        // 两侧均找到目标说明当前节点即为最近公共祖先，否则透传非空侧
        if left.is_some() && right.is_some() {
            return root;
        }
        if left.is_none() {
            return right;
        }
        return left;
    }
}
