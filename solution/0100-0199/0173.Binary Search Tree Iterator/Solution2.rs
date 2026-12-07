// ============================================================================
// 173. 二叉搜索树迭代器 - 方法二：栈迭代
//
// 【题目描述】
// 实现一个二叉搜索树迭代器类BSTIterator ，表示一个按中序遍历二叉搜索树（BST）的迭代器：
//
// - BSTIterator(TreeNode root) 初始化 BSTIterator 类的一个对象。BST 的根节点 root 会作为构造函数的一部分给出。指针应初始化为一个不存在于 BST 中的数字，且该数字小于 BST 中的任何元素。
//
// - boolean hasNext() 如果向指针右侧遍历存在数字，则返回 true ；否则返回 false 。
//
// - int next()将指针向右移动，然后返回指针处的数字。
//
// 注意，指针初始化为一个不存在于 BST 中的数字，所以对 next() 的首次调用将返回 BST 中的最小元素。
//
// 你可以假设 next() 调用总是有效的，也就是说，当调用 next() 时，BST 的中序遍历中至少存在一个下一个数字。
//
// 示例：
//
// [图示见题面]
//
// 输入
// ["BSTIterator", "next", "next", "hasNext", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
// [[[7, 3, 15, null, null, 9, 20]], [], [], [], [], [], [], [], [], []]
// 输出
// [null, 3, 7, true, 9, true, 15, true, 20, false]
//
// 解释
// BSTIterator bSTIterator = new BSTIterator([7, 3, 15, null, null, 9, 20]);
// bSTIterator.next(); // 返回 3
// bSTIterator.next(); // 返回 7
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 9
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 15
// bSTIterator.hasNext(); // 返回 True
// bSTIterator.next(); // 返回 20
// bSTIterator.hasNext(); // 返回 False
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 内
//
// - 0
//
// - 最多调用 10^5 次 hasNext 和 next 操作
//
// 进阶：
//
// - 你可以设计一个满足下述条件的解决方案吗？next() 和 hasNext() 操作均摊时间复杂度为 O(1) ，并使用 O(h) 内存。其中 h 是树的高度。
//
// 【算法思路】
// 使用显式栈模拟递归中序遍历，实现「按需懒加载」：栈中仅保存当前路径上尚未访问的祖先及左链节点，空间降至 O(h)。
// 构造时从 root 出发一路向左压栈，栈顶即为整棵树的最小节点。
// 调用 next() 时弹出栈顶 cur；接着若 cur 存在右子树，则将 cur.right 及其沿途所有左子节点压栈，以保证新栈顶恰好是下一个中序后继，最后返回 cur.val。
// hasNext() 只需判断栈是否非空。
//
// 【图示推演】
// BST: [7, 3, 15, null, null, 9, 20]
//   构造沿左链入栈: stack = [7, 3]
//   next(): 弹出 3 (无右子) -> 返回 3, stack = [7]
//   next(): 弹出 7 (有右子 15) -> 沿 15 左链入栈 [15, 9] -> 返回 7, stack = [15, 9]
//   hasNext(): stack 非空 -> true
//
// 【复杂度分析】
// 时间复杂度：构造均摊、next() 均摊均为 O(1)（每个节点至多入栈、出栈各一次），hasNext() 为 O(1)。
// 空间复杂度：O(h)，其中 h 为二叉搜索树的高度，栈内最多同时存在 h 个节点。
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
    stack: Vec<Option<Rc<RefCell<TreeNode>>>>,
}

use std::cell::RefCell;
use std::rc::Rc;
/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl BSTIterator {
    fn dfs(
        mut root: Option<Rc<RefCell<TreeNode>>>,
        stack: &mut Vec<Option<Rc<RefCell<TreeNode>>>>,
    ) {
        if root.is_some() {
            // 通过 take() 取出左孩子所有权，沿左链递归压栈
            let left = root.as_mut().unwrap().borrow_mut().left.take();
            stack.push(root);
            Self::dfs(left, stack);
        }
    }

    fn new(root: Option<Rc<RefCell<TreeNode>>>) -> Self {
        let mut stack = vec![];
        Self::dfs(root, &mut stack);
        BSTIterator { stack }
    }

    fn next(&mut self) -> i32 {
        // 弹出栈顶元素作为当前最小节点
        let node = self.stack.pop().unwrap().unwrap();
        let mut node = node.borrow_mut();
        // 若存在右孩子，将其左链压栈以备下次 next() 弹出
        if node.right.is_some() {
            Self::dfs(node.right.take(), &mut self.stack);
        }
        node.val
    }

    fn has_next(&self) -> bool {
        self.stack.len() != 0
    }
}
