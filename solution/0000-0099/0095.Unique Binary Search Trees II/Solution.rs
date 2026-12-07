// ============================================================================
// 95. 不同的二叉搜索树 II：DFS
//
// 【题目描述】
// 给你一个整数 n ，请你生成并返回所有由 n 个节点组成且节点值从 1 到 n 互不相同的不同 二叉搜索树 。可以按 任意顺序 返回答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3
// 输出：[[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
//
// 示例 2：
//
// 输入：n = 1
// 输出：[[1]]
//
// 提示：
//
// - 1
//
// 【算法思路】
// 利用二叉搜索树的性质（左子树所有节点值 < 根节点值 < 右子树所有节点值），设计递归函数 dfs(i, j) 返回用闭区间 [i, j] 内全部整数构造出的所有互异 BST 的根节点列表。
// 当 i > j 时空区间对应唯一的空树（列表只含 null）；当 i <= j 时，枚举每个数 v 作为根节点，递归生成左子树列表 dfs(i, v-1) 与右子树列表 dfs(v+1, j)，再通过二重循环做笛卡尔积组合成以 v 为根的所有 BST。
//
// 【图示推演】
// 示例：n = 3，调用 dfs(1, 3) 枚举根节点 v = 1, 2, 3：
// ├─ v = 1: 左 dfs(1,0)=[null], 右 dfs(2,3)=[2->null/3, 3->2/null] -> 拼出 2 棵树
// ├─ v = 2: 左 dfs(1,1)=[1],    右 dfs(3,3)=[3]                    -> 拼出 1 棵树 (2->1/3)
// └─ v = 3: 左 dfs(1,2)=[1->null/2, 2->1/null], 右 dfs(4,3)=[null] -> 拼出 2 棵树
// 合计生成 2 + 1 + 2 = 5 棵不同的二叉搜索树
//
// 【复杂度分析】
// 时间复杂度：O(n * G(n))，G(n) 为卡特兰数（合法 BST 总数），每棵树至多含 n 个节点；空间复杂度：O(n * G(n))。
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
    pub fn generate_trees(n: i32) -> Vec<Option<Rc<RefCell<TreeNode>>>> {
        Self::dfs(1, n)
    }

    fn dfs(i: i32, j: i32) -> Vec<Option<Rc<RefCell<TreeNode>>>> {
        let mut ans = Vec::new();
        // i > j 时返回仅包含 None 的向量，表示空子树方案
        if i > j {
            ans.push(None);
            return ans;
        }
        // 枚举值域 [i, j] 内的每个整数 v 作为当前子树根节点
        for v in i..=j {
            let left = Self::dfs(i, v - 1);
            let right = Self::dfs(v + 1, j);
            // 利用 Rc::clone 共享复用子树节点，对左右子树集合求笛卡尔积
            for l in &left {
                for r in &right {
                    ans.push(Some(Rc::new(RefCell::new(TreeNode {
                        val: v,
                        left: l.clone(),
                        right: r.clone(),
                    }))));
                }
            }
        }
        ans
    }
}
