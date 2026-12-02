// ============================================================================
// 173. 二叉搜索树迭代器 - 方法一：递归
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历序列恰好是严格递增序列。
// 在构造函数中一次性递归执行「左 -> 根 -> 右」中序遍历，将所有节点值按升序存入数组 vals，并初始化读取指针 cur = 0。
// next() 直接返回 vals[cur++]，hasNext() 判断 cur < vals.size()，单次调用均为严格 O(1)。
//
// 【图示推演】
// BST:     7
//         ╱ ╲
//        3   15
//           ╱  ╲
//          9   20
//   构造中序展平 -> vals = [3, 7, 9, 15, 20], cur = 0
//   next()->3 (cur=1), next()->7 (cur=2), hasNext()->true (2<5)
//
// 【复杂度分析】
// 时间复杂度：构造为 O(n)，next() 与 hasNext() 均为 O(1)。
// 空间复杂度：O(n)，需要数组存储树中全部 n 个节点的值。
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
struct BSTIterator {
    vals: Vec<i32>,
    index: usize,
}

use std::cell::RefCell;
use std::rc::Rc;
/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl BSTIterator {
    fn inorder(root: &Option<Rc<RefCell<TreeNode>>>, res: &mut Vec<i32>) {
        if let Some(node) = root {
            let node = node.as_ref().borrow();
            Self::inorder(&node.left, res);
            // 借用节点并按中序顺序把值推入扁平向量
            res.push(node.val);
            Self::inorder(&node.right, res);
        }
    }

    fn new(root: Option<Rc<RefCell<TreeNode>>>) -> Self {
        let mut vals = vec![];
        // 初始化时完成中序展平
        Self::inorder(&root, &mut vals);
        BSTIterator { vals, index: 0 }
    }

    fn next(&mut self) -> i32 {
        // 推进索引并返回刚越过的节点值
        self.index += 1;
        self.vals[self.index - 1]
    }

    fn has_next(&self) -> bool {
        self.index != self.vals.len()
    }
}
