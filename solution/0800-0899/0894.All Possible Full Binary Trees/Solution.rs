// ============================================================================
// 894. 所有可能的真二叉树 - 方法一：记忆化搜索
//
// 【题目描述】
// 给你一个整数 n ，请你找出所有可能含 n 个节点的 真二叉树 ，并以列表形式返回。答案中每棵树的每个节点都必须符合 Node.val == 0 。
//
// 答案的每个元素都是一棵真二叉树的根节点。你可以按 任意顺序 返回最终的真二叉树列表。
//
// 真二叉树 是一类二叉树，树中每个节点恰好有 0 或 2 个子节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 7
// 输出：[[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,null,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
//
// 示例 2：
//
// 输入：n = 3
// 输出：[[0,0,0]]
//
// 提示：
//
// - 1 <= n <= 20
//
// 【算法思路】
// 真二叉树中每个结点要么有 0 个子结点，要么有 2 个子结点（总结点数必为奇数，偶数时构造结果为空列表）。
// 定义 dfs(n) 返回含 n 个结点的所有真二叉树根结点列表：当 n == 1 时直接返回仅含单根结点的列表。
// 当 n > 1 时，根结点占 1 个结点，枚举左子树结点数 i（0 到 n - 2），右子树结点数为 j = n - 1 - i，分别递归构造左右子树列表并进行笛卡尔积组合，同时用数组记忆化缓存中间结果。
//
// 【图示推演】
// 以 n = 5 为例（仅奇数子问题非空）：
// dfs(1) -> [单结点]
// dfs(3) -> 左=1, 右=1 -> 1 种：
//     0
//    ╱ ╲
//   0   0
// dfs(5) -> 两种合法拆分：(左=1, 右=3) 与 (左=3, 右=1)，各 1 * 1 = 1 种，共 2 种真二叉树。
//
// 【复杂度分析】
// 时间复杂度 O(2^n / sqrt(n))，空间复杂度 O(2^n / sqrt(n))，等价于对应卡特兰数级别的方案总数。
//
// 【语言实现说明】
// Rust 版本利用 Option<Vec<...>> 数组缓存结果，结点通过 Rc<RefCell<TreeNode>> 共享引用。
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
    pub fn all_possible_fbt(n: i32) -> Vec<Option<Rc<RefCell<TreeNode>>>> {
        let mut f: Vec<Option<Vec<Option<Rc<RefCell<TreeNode>>>>>> = vec![None; (n + 1) as usize];
        Self::dfs(n, &mut f)
    }

    fn dfs(
        n: i32,
        f: &mut Vec<Option<Vec<Option<Rc<RefCell<TreeNode>>>>>>,
    ) -> Vec<Option<Rc<RefCell<TreeNode>>>> {
        // 命中记忆化数组 f[n] 时克隆返回结果列表
        if let Some(ref result) = f[n as usize] {
            return result.clone();
        }

        let mut ans = Vec::new();
        // 1 个结点时构造单个零值根结点返回
        if n == 1 {
            ans.push(Some(Rc::new(RefCell::new(TreeNode::new(0)))));
            return ans;
        }

        // 枚举左子树结点数 i 与右子树结点数 j
        for i in 0..n - 1 {
            let j = n - 1 - i;
            // 将左右子树共享引用组合成新的真二叉树根结点
            for left in Self::dfs(i, f).iter() {
                for right in Self::dfs(j, f).iter() {
                    let new_node = Some(Rc::new(RefCell::new(TreeNode {
                        val: 0,
                        left: left.clone(),
                        right: right.clone(),
                    })));
                    ans.push(new_node);
                }
            }
        }
        // 将当前结果写入记忆化数组
        f[n as usize] = Some(ans.clone());
        ans
    }
}
