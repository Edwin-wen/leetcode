// ============================================================================
// 108. 将有序数组转换为二叉搜索树 - 方法一：二分中点 + 分治递归
//
// 【题目描述】
// 给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [-10,-3,0,5,9]
// 输出：[0,-3,9,-10,null,5]
// 解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：
// [图示见题面]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [1,3]
// 输出：[3,1]
// 解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。
//
// 提示：
//
// - 1 <= nums.length <= 10^4
//
// - -10^4 <= nums[i] <= 10^4
//
// - nums 按 严格递增 顺序排列
//
// 【算法思路】
// 严格递增的有序数组等价于二叉搜索树（BST）的中序遍历序列。
// 为保证构造出的 BST 高度平衡（任意节点左右子树高度差不超过 1），每次取当前区间 [l, r] 的中点下标 mid = (l + r) >> 1 作为根节点：
// 1. 若 l > r，当前区间为空，返回空节点；
// 2. 以 nums[mid] 创建根节点，左区间 [l, mid - 1] 与右区间 [mid + 1, r] 的元素数量至多相差 1；
// 3. 分别递归构造左子树与右子树并挂接到根节点上。
//
// 【图示推演】
// 以 nums = [-10, -3, 0, 5, 9]（索引 0..4）为例：
//   区间 [0, 4]：mid = 2 (val=0)  -> 根为 0
//     ├── 左 [0, 1]：mid = 0 (val=-10)，左空，右 [1, 1] -> -3
//     └── 右 [3, 4]：mid = 3 (val=5)，  左空，右 [4, 4] -> 9
// 最终平衡 BST：0(-10(null, -3), 5(null, 9))
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个数组元素仅被访问一次用来创建节点；空间复杂度：O(log n)，递归树高度严格为 O(log n)。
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
    pub fn sorted_array_to_bst(nums: Vec<i32>) -> Option<Rc<RefCell<TreeNode>>> {
        fn dfs(nums: &Vec<i32>, l: usize, r: usize) -> Option<Rc<RefCell<TreeNode>>> {
            // 区间非法时返回 None
            if l > r {
                return None;
            }
            // 取中点 mid 将区间等分为左右两半
            let mid = (l + r) / 2;
            if mid >= nums.len() {
                return None;
            }
            let mut node = Rc::new(RefCell::new(TreeNode::new(nums[mid])));
            // 分别递归生成左子树与右子树并写入节点
            node.borrow_mut().left = dfs(nums, l, mid - 1);
            node.borrow_mut().right = dfs(nums, mid + 1, r);
            Some(node)
        }
        dfs(&nums, 0, nums.len() - 1)
    }
}
