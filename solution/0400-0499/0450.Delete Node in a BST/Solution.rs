// ============================================================================
// 450. 删除二叉搜索树中的节点 - 方法一：递归删除
//
// 【题目描述】
// 给定一个二叉搜索树的根节点 root 和一个值 key，删除二叉搜索树中的 key 对应的节点，并保证二叉搜索树的性质不变。返回二叉搜索树（有可能被更新）的根节点的引用。
//
// 一般来说，删除节点可分为两个步骤：
//
// - 首先找到需要删除的节点；
//
// - 如果找到了，删除它。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [5,3,6,2,4,null,7], key = 3
// 输出：[5,4,6,2,null,null,7]
// 解释：给定需要删除的节点值是 3，所以我们首先找到 3 这个节点，然后删除它。
// 一个正确的答案是 [5,4,6,2,null,null,7], 如下图所示。
// 另一个正确答案是 [5,2,6,null,4,null,7]。
//
// [图示见题面]
//
// 示例 2:
//
// 输入: root = [5,3,6,2,4,null,7], key = 0
// 输出: [5,3,6,2,4,null,7]
// 解释: 二叉树不包含值为 0 的节点
//
// 示例 3:
//
// 输入: root = [], key = 0
// 输出: []
//
// 提示:
//
// - 节点数的范围 [0, 10^4].
//
// - -10^5 <= Node.val <= 10^5
//
// - 节点值唯一
//
// - root 是合法的二叉搜索树
//
// - -10^5 <= key <= 10^5
//
// 进阶： 要求算法时间复杂度为 O(h)，h 为树的高度。
//
// 【算法思路】
// 利用二叉搜索树性质定位目标节点：若 root.val > key 则递归进入左子树删除；若 root.val < key 则递归进入右子树删除。
// 当 root.val == key 时分情况处理：若缺失左子树或右子树，直接返回非空一侧顶替原节点（双空返回 null）。
// 若左右子树均存在，可找到右子树中最左节点（即中序后继），将原左子树整体挂到该最左节点的左指针下，再用右子树根节点顶替被删除节点（或用后继值覆盖当前节点后在右子树中递归删除该后继）。
//
// 【图示推演】
// 以 root = [5,3,6,2,4,null,7], key = 3 为例：
//     5              5
//    ╱ ╲    删3     ╱ ╲
//   3   6  =====>  4   6
//  ╱ ╲   ╲        ╱     ╲
// 2   4   7      2       7
// 定位到 3 时左右均非空，右子树 4 的最左节点为 4，将 3 的左子树 2 挂到 4 的左侧，返回 4 顶替 3。
//
// 【复杂度分析】
// 时间复杂度：O(H)，其中 H 为二叉搜索树的高度，每次沿着树高向下查找并调整指针。
// 空间复杂度：O(H)，递归调用栈深度不超过树的高度 H。
//
// 【语言实现说明】
// 当被删除节点同时存在左右子树且右子节点有左子树时，Rust 版本采用「寻找中序后继值覆盖当前节点，再递归删除右子树中的后继节点」的策略，而非整体嫁接左子树。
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
    // 递归查找左子树最左端节点的值（即中序后继的值）
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>) -> i32 {
        let node = root.as_ref().unwrap().borrow();
        if node.left.is_none() {
            return node.val;
        }
        Self::dfs(&node.left)
    }

    pub fn delete_node(
        mut root: Option<Rc<RefCell<TreeNode>>>,
        key: i32,
    ) -> Option<Rc<RefCell<TreeNode>>> {
        if root.is_some() {
            let mut node = root.as_mut().unwrap().borrow_mut();
            // 比较当前节点值与 key，不相等则向左右子树递归删除
            match node.val.cmp(&key) {
                std::cmp::Ordering::Less => {
                    node.right = Self::delete_node(node.right.take(), key);
                }
                std::cmp::Ordering::Greater => {
                    node.left = Self::delete_node(node.left.take(), key);
                }
                std::cmp::Ordering::Equal => {
                    match (node.left.is_some(), node.right.is_some()) {
                        (false, false) => {
                            return None;
                        }
                        (true, false) => {
                            return node.left.take();
                        }
                        (false, true) => {
                            return node.right.take();
                        }
                        // 左右子树均存在时：若右子无左孩直接提升右子并接左子；否则用后继值替换并在右子树删去后继
                        (true, true) => {
                            if node.right.as_ref().unwrap().borrow().left.is_none() {
                                let mut r = node.right.take();
                                r.as_mut().unwrap().borrow_mut().left = node.left.take();
                                return r;
                            } else {
                                let val = Self::dfs(&node.right);
                                node.val = val;
                                node.right = Self::delete_node(node.right.take(), val);
                            }
                        }
                    };
                }
            }
        }
        root
    }
}
