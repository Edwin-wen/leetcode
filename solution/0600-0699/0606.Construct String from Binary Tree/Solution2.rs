// ============================================================================
// 606. 根据二叉树创建字符串 - 方法二：显式栈前序遍历
//
// 【算法思路】
// 为避免深树递归栈溢出与反复拼接子串，使用显式栈配合状态机 (node, state) 模拟前序输出到单一字符串缓冲区：
// state=0 首次访问节点并写入值，若非叶子则写左括号并压入 (node, 1) 与左子节点；state=1 表示左子树结束，补右括号，若有右子树则再写左括号并压入 (node, 2) 与右子节点；state=2 补右子树闭括号。
//
// 【图示推演】
// 以 2 -> (null, 4) 为例:
//   弹出 (2, 0): 写入 「2(」, 压入 (2, 1), (null, 0)
//   弹出 (null, 0): 跳过
//   弹出 (2, 1): 写入 「)」 -> 形成 「2()」; 右子非空写入 「(」, 压入 (2, 2), (4, 0)
//   弹出 (4, 0): 叶子写入 「4」
//   弹出 (2, 2): 写入 「)」 -> 最终 「2()(4)」
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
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
    pub fn tree2str(root: Option<Rc<RefCell<TreeNode>>>) -> String {
        let mut res = String::new();
        // 使用 Vec 模拟调用栈，压入根节点及状态 0
        let mut stk = vec![(root, 0)];
        while let Some((node, state)) = stk.pop() {
            // state=0：借用节点读取值与左孩子，非叶子则写入左括号
            if state == 0 {
                if let Some(node) = node {
                    let (val, left, leaf) = {
                        let b = node.borrow();
                        (b.val, b.left.clone(), b.left.is_none() && b.right.is_none())
                    };
                    res.push_str(&val.to_string());
                    // 叶子节点直接跳过括号写入
                    if leaf {
                        continue;
                    }
                    res.push('(');
                    stk.push((Some(node), 1));
                    if left.is_some() {
                        stk.push((left, 0));
                    }
                }
            // state=1：左子树结束补右括号，若存在右孩子则继续展开
            } else if state == 1 {
                if let Some(node) = node {
                    res.push(')');
                    let right = node.borrow().right.clone();
                    if right.is_some() {
                        res.push('(');
                        stk.push((Some(node), 2));
                        stk.push((right, 0));
                    }
                }
            } else {
                // state=2：闭合右子树括号
                res.push(')');
            }
        }
        res
    }
}
