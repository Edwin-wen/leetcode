// ============================================================================
// 998. 最大二叉树 II - 方法一：递归
// 【算法思路】
// 新元素 val 追加在原数组末尾，因此它一定位于所有原元素的右侧。若当前子树为空或 val > root.val，则 val 成为新的子树根，原 root 整体作为其左子树。
// 否则 val 小于当前根节点，只能被插入到 root 的右子树中，递归更新 root.right = insertIntoMaxTree(root.right, val) 并返回 root。
// 【图示推演】
// 示例：root = [5, 2, 4, null, 1]（数组 [2,1,5,4]）, val = 3
//   root=5 > 3 -> 递归进入右子树 (4)
//   root=4 > 3 -> 递归进入右子树 (null)
//   root=null  -> 创建新节点 3 返回并挂在 4 的右孩子处
// 【复杂度分析】
// 时间复杂度：O(h)，h 为树高（最坏 O(n)）。空间复杂度：O(h)，递归调用栈开销。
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
    pub fn insert_into_max_tree(
        mut root: Option<Rc<RefCell<TreeNode>>>,
        val: i32,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        // 若为空或 val 大于当前根值，构造新根并将原树移入左子树
        if root.is_none() || root.as_ref().unwrap().as_ref().borrow().val < val {
            return Some(Rc::new(RefCell::new(TreeNode {
                val,
                left: root.take(),
                right: None,
            })));
        }
        {
            let mut root = root.as_ref().unwrap().as_ref().borrow_mut();
            // 否则可变借用当前节点并递归插入右子树
            root.right = Self::insert_into_max_tree(root.right.take(), val);
        }
        // 返回原根节点
        root
    }
}
