// ============================================================================
// 1008. 前序遍历构造二叉搜索树 - 方法一：DFS + 二分查找
// 【题目描述】
// 给定一个整数数组，它表示BST(即 二叉搜索树 )的 先序遍历 ，构造树并返回其根。
//
// 保证 对于给定的测试用例，总是有可能找到具有给定需求的二叉搜索树。
//
// 二叉搜索树 是一棵二叉树，其中每个节点， Node.left 的任何后代的值 严格小于 Node.val , Node.right 的任何后代的值 严格大于 Node.val。
//
// 二叉树的 前序遍历 首先显示节点的值，然后遍历Node.left，最后遍历Node.right。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：preorder = [8,5,1,7,10,12]
// 输出：[8,5,10,1,7,null,12]
//
// 示例 2:
//
// 输入: preorder = [1,3]
// 输出: [1,null,3]
//
// 提示：
//
// - 1 <= preorder.length <= 100
//
// - 1 <= preorder[i] <= 10^8
//
// - preorder 中的值 互不相同
//
// 【算法思路】
// 二叉搜索树的前序遍历序列具有「根节点 + 全小于根的左子树 + 全大于根的右子树」的分段结构。
// 设计递归函数 dfs(i, j) 构造区间 [i, j] 对应的 BST：以 preorder[i] 为根，在 [i + 1, j] 中用二分查找定位第一个大于 preorder[i] 的下标 l（右子树起点），再分别递归构造左子树 dfs(i + 1, l - 1) 和右子树 dfs(l, j)。
// 【图示推演】
// 示例：preorder = [8, 5, 1, 7, 10, 12]
//   dfs(0, 5): 根=8，二分找到第一个 >8 的下标 l=4 (值 10)
//   左子树 dfs(1, 3) -> [5, 1, 7]: 根=5，左=[1]，右=[7]
//   右子树 dfs(4, 5) -> [10, 12]: 根=10，左=null，右=[12]
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点执行一次二分查找。空间复杂度：O(h)，h 为树高（最坏 O(n)）。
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
    pub fn bst_from_preorder(preorder: Vec<i32>) -> Option<Rc<RefCell<TreeNode>>> {
        fn dfs(preorder: &Vec<i32>, i: usize, j: usize) -> Option<Rc<RefCell<TreeNode>>> {
            if i > j {
                return None;
            }
            // 以 preorder[i] 创建当前子树根节点
            let root = Rc::new(RefCell::new(TreeNode::new(preorder[i])));
            let mut l = i + 1;
            let mut r = j + 1;
            // 二分查找第一个大于根值的下标作为右子树起点
            while l < r {
                let mid = (l + r) >> 1;
                if preorder[mid] > preorder[i] {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            let mut root_ref = root.borrow_mut();
            // 递归构造左右子树并赋值给当前节点
            root_ref.left = dfs(preorder, i + 1, l - 1);
            root_ref.right = dfs(preorder, l, j);
            Some(root.clone())
        }

        dfs(&preorder, 0, preorder.len() - 1)
    }
}
