// ============================================================================
// 654. 最大二叉树 - 方法四：显式栈模拟区间分治
//
// 【算法思路】
// 在数组递增或递减的极端输入下，方法一的递归深度可达 n。为消除递归栈溢出的风险，使用显式栈保存待构建的子问题帧 Frame(l, r, side, parent)，表示把区间 [l, r]（或半开区间 [l, r)）构建出的子树挂到 parent 的左（side=0）或右（side=1）孩子上。
// 每次从栈顶弹出一帧：若区间为空则跳过；否则线性扫描区间找出最大值下标并创建节点 node，将其挂接到父节点对应侧（若 parent 为空则作为全局 root），再按「先右后左」顺序将右子区间和左子区间压栈。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 初始栈：[Frame(0, 5, root)]
// 弹出 [0,5]: 最大值 6 (idx=3) -> root=6，压入右 [4,5]、左 [0,2]
// 先弹出左 [0,2]: 最大值 3 -> 6.left=3，压入右 [1,2]、左 [0,-1](空)
// 依此类推直到显式栈为空，返回 root
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每次出栈对区间做线性扫描求最大值。
// - 空间复杂度：O(n)，显式栈最多保存 O(n) 个待处理区间帧。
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
    pub fn construct_maximum_binary_tree(nums: Vec<i32>) -> Option<Rc<RefCell<TreeNode>>> {
        let n = nums.len();
        let mut root: Option<Rc<RefCell<TreeNode>>> = None;
        let mut stk: Vec<(usize, usize, Option<Rc<RefCell<TreeNode>>>, u8)> = vec![(0, n, None, 0)];
        // 显式栈逐帧弹出待处理的半开区间 [l, r)
        while let Some((l, r, parent, side)) = stk.pop() {
            if l >= r {
                continue;
            }
            let mut idx = l;
            // 线性查找区间最大值所在下标 idx
            for i in l + 1..r {
                if nums[i] > nums[idx] {
                    idx = i;
                }
            }
            let node = Rc::new(RefCell::new(TreeNode {
                val: nums[idx],
                left: None,
                right: None,
            }));
            if let Some(p) = parent {
                if side == 0 {
                    p.borrow_mut().left = Some(Rc::clone(&node));
                } else {
                    p.borrow_mut().right = Some(Rc::clone(&node));
                }
            } else {
                root = Some(Rc::clone(&node));
            }
            // 右区间先入栈、左区间后入栈，保证左侧优先构造
            stk.push((idx + 1, r, Some(Rc::clone(&node)), 1));
            stk.push((l, idx, Some(Rc::clone(&node)), 0));
        }
        root
    }
}
