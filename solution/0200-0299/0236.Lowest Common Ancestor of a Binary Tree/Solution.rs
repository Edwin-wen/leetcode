// ============================================================================
// 236. 二叉树的最近公共祖先 - 方法一：递归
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
