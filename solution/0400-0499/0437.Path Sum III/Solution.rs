// ============================================================================
// 437. 路径总和 III - 方法一：前缀和 + 哈希表 + 回溯
//
// 【题目描述】
// 给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。
//
// 路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
// 输出：3
// 解释：和等于 8 的路径有 3 条，如图所示。
//
// 示例 2：
//
// 输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
// 输出：3
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,1000]
//
// - -10^9
//
// - -1000
//
// 【算法思路】
// 树上自顶向下的路径和问题，可转化为从根节点到当前节点的路径前缀和之差：若祖先节点前缀和为 s - targetSum，则该祖先的下一节点到当前节点的路径和恰好为 targetSum。
// 先序递归遍历二叉树并维护全局哈希表 cnt（记录当前根到当前节点路径上各前缀和的出现次数，初始 cnt[0] = 1 以覆盖从根节点直接起步的路径）。
// 到达节点 node 时先累加当前前缀和 s，将 cnt[s - targetSum] 计入答案，再将 cnt[s] 加 1 递归左右子树；离开节点回溯时务必将 cnt[s] 减 1，防止跨分支误匹配。
//
// 【图示推演】
// 以根到路径 10 -> 5 -> 3，targetSum = 8 为例（初始 cnt = {0: 1}）：
//   访问 10: s=10, 查 cnt[10-8=2]=0; cnt[10]=1
//   访问  5: s=15, 查 cnt[15-8=7]=0; cnt[15]=1
//   访问  3: s=18, 查 cnt[18-8=10]=1 -> 找到路径 5->3 (和=8)！
//   回溯离开 3 和 5 时，分别将 cnt[18]、cnt[15] 减 1，避免影响右子树。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点访问一次且哈希表操作为 O(1)。
// 空间复杂度：O(n)，哈希表与递归栈在最坏情况下均占用 O(n) 空间。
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
use std::collections::HashMap;
use std::rc::Rc;

impl Solution {
    pub fn path_sum(root: Option<Rc<RefCell<TreeNode>>>, target_sum: i32) -> i32 {
        let mut cnt = HashMap::new();
        // 初始化前缀和 0 出现 1 次，并用 i64 防止累加溢出
        cnt.insert(0, 1);

        fn dfs(
            node: Option<Rc<RefCell<TreeNode>>>,
            s: i64,
            target: i64,
            cnt: &mut HashMap<i64, i32>,
        ) -> i32 {
            if let Some(n) = node {
                let n = n.borrow();
                let s = s + n.val as i64;
                // 统计以当前节点为终点的合法路径数
                let ans = cnt.get(&(s - target)).copied().unwrap_or(0);
                *cnt.entry(s).or_insert(0) += 1;
                let ans = ans
                    + dfs(n.left.clone(), s, target, cnt)
                    + dfs(n.right.clone(), s, target, cnt);
                // 回溯移除当前路径前缀和，确保不影响其他分支
                *cnt.get_mut(&s).unwrap() -= 1;
                ans
            } else {
                0
            }
        }

        dfs(root, 0, target_sum as i64, &mut cnt)
    }
}
