// ============================================================================
// 606. 根据二叉树创建字符串 - 方法一：递归前序遍历
//
// 【算法思路】
// 按前序遍历构造带括号的字符串，根据左右子树的空缺情况分四类处理：
// 1. 空节点返回空串；2. 叶子节点只返回节点值；3. 仅右子树为空时，只需用括号包裹左子树；4. 否则无论左子树是否为空，均先写括号包左子树，再写括号包右子树（左空右非空时自然保留 ()）。
//
// 【图示推演】
// 示例 root = [1, 2, 3, null, 4]:
//       1
//      ╱ ╲
//     2   3
//      ╲
//       4
//   dfs(4) = 「4」
//   dfs(2) = 「2() (4)」 -> 「2()(4)」 (左空右非空保留空括号)
//   dfs(3) = 「3」
//   dfs(1) = 「1(2()(4))(3)」
//
// 【复杂度分析】
// 时间复杂度 O(n)（若每次拼接产生新串最坏 O(n^2)，使用可变缓冲写入为 O(n)），空间复杂度 O(n)，其中 n 为节点数。
//
// 【语言实现说明】
// Rust 版本在 DFS 过程中直接向同一个可变 String 缓冲区追加字符，避免了各层递归返回新字符串导致的重复拷贝开销，时间复杂度为严格的 O(n)。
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
    fn dfs(root: &Option<Rc<RefCell<TreeNode>>>, res: &mut String) {
        if let Some(node) = root {
            let node = node.borrow();
            res.push_str(node.val.to_string().as_str());

            // 叶子节点在写入自身数值后直接返回，不加任何括号
            if node.left.is_none() && node.right.is_none() {
                return;
            }
            // 非叶子节点必先写入左子树括号对，保证左空右非空时留出 ()
            res.push('(');
            if node.left.is_some() {
                Self::dfs(&node.left, res);
            }
            res.push(')');
            // 仅当右子树存在时才写入右子树括号并递归
            if node.right.is_some() {
                res.push('(');
                Self::dfs(&node.right, res);
                res.push(')');
            }
        }
    }

    pub fn tree2str(root: Option<Rc<RefCell<TreeNode>>>) -> String {
        let mut res = String::new();
        Self::dfs(&root, &mut res);
        res
    }
}
