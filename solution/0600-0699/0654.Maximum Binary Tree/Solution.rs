// ============================================================================
// 654. 最大二叉树 - 方法一：分治递归
//
// 【题目描述】
// 给定一个不重复的整数数组 nums 。 最大二叉树 可以用下面的算法从 nums 递归地构建:
//
// - 创建一个根节点，其值为 nums 中的最大值。
//
// - 递归地在最大值 左边 的 子数组前缀上 构建左子树。
//
// - 递归地在最大值 右边 的 子数组后缀上 构建右子树。
//
// 返回 nums 构建的 最大二叉树 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [3,2,1,6,0,5]
// 输出：[6,3,5,null,2,0,null,null,1]
// 解释：递归调用如下所示：
// - [3,2,1,6,0,5] 中的最大值是 6 ，左边部分是 [3,2,1] ，右边部分是 [0,5] 。
// - [3,2,1] 中的最大值是 3 ，左边部分是 [] ，右边部分是 [2,1] 。
// - 空数组，无子节点。
// - [2,1] 中的最大值是 2 ，左边部分是 [] ，右边部分是 [1] 。
// - 空数组，无子节点。
// - 只有一个元素，所以子节点是一个值为 1 的节点。
// - [0,5] 中的最大值是 5 ，左边部分是 [0] ，右边部分是 [] 。
// - 只有一个元素，所以子节点是一个值为 0 的节点。
// - 空数组，无子节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [3,2,1]
// 输出：[3,null,2,null,1]
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 0 <= nums[i] <= 1000
//
// - nums 中的所有整数 互不相同
//
// 【算法思路】
// 严格按照最大二叉树的定义进行分治递归构建：对于当前连续子数组区间，如果区间为空则返回空节点。
// 否则线性扫描当前区间找出最大值及其下标 idx，以 nums[idx] 创建根节点，再分别对 idx 左侧的前缀子区间和 idx 右侧的后缀子区间递归调用建树函数，作为当前节点的左子树和右子树。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 区间 [0..5] 最大值 6 (idx=3) -> 根 6
//   ├─ 左 [0..2]: [3, 2, 1] 最大值 3 -> 根 3，右 [2, 1] -> 根 2，右 [1] -> 根 1
//   └─ 右 [4..5]: [0, 5]    最大值 5 -> 根 5，左 [0] -> 根 0
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，当数组单调时树退化为链，每次线性查找最大值共需 n(n+1)/2 次比较。
// - 空间复杂度：O(n)，递归调用栈深度最坏为 n（若语言实现切片复制新数组，额外切片空间总计 O(n^2) 或栈内 O(n)）。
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
    fn construct(nums: &Vec<i32>, start: usize, end: usize) -> Option<Rc<RefCell<TreeNode>>> {
        // 左闭右开区间 [start, end) 为空时返回 None
        if start >= end {
            return None;
        }
        let mut idx = 0;
        let mut max_val = -1;
        // 扫描当前区间找出最大值 max_val 及其下标 idx
        for i in start..end {
            if nums[i] > max_val {
                idx = i;
                max_val = nums[i];
            }
        }
        // 创建树节点并递归构造左 [start, idx) 与右 [idx+1, end) 子树
        Some(Rc::new(RefCell::new(TreeNode {
            val: max_val,
            left: Self::construct(nums, start, idx),
            right: Self::construct(nums, idx + 1, end),
        })))
    }

    pub fn construct_maximum_binary_tree(nums: Vec<i32>) -> Option<Rc<RefCell<TreeNode>>> {
        Self::construct(&nums, 0, nums.len())
    }
}
