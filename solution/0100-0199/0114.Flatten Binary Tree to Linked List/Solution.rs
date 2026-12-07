// ============================================================================
// 114. 二叉树展开为链表 - 方法一（Rust 实现）：先序遍历收集 + 顺序重连
//
// 【题目描述】
// 给你二叉树的根结点 root ，请你将它展开为一个单链表：
//
// - 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。
//
// - 展开后的单链表应该与二叉树 先序遍历 顺序相同。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2,5,3,4,null,6]
// 输出：[1,null,2,null,3,null,4,null,5,null,6]
//
// 示例 2：
//
// 输入：root = []
// 输出：[]
//
// 示例 3：
//
// 输入：root = [0]
// 输出：[0]
//
// 提示：
//
// - 树中结点数在范围 [0, 2000] 内
//
// - -100
//
// 进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？
//
// 【算法思路】
// 不同于其他语言的 O(1) 原地前驱拼接，本 Rust 实现采用显式先序遍历收集节点再重连的方式：
// 1. 调用 pre_order_traverse 进行先序遍历，将所有节点智能指针 Rc<RefCell<TreeNode>> 按访问顺序存入向量 v；
// 2. 顺序遍历 v[0..n-2]，将每个节点的 left 设为 None，right 指向下一节点 v[i + 1]。
//
// 【图示推演】
// 以 root = [1, 2, 5, 3, 4, null, 6] 为例：
//   先序收集：v = [1, 2, 3, 4, 5, 6]
//   顺序重连：1.left=None, 1.right=2 -> 2.left=None, 2.right=3 -> ... -> 5.right=6
//   展开结果：1 -> 2 -> 3 -> 4 -> 5 -> 6
//
// 【复杂度分析】
// 时间复杂度：O(n)，先序遍历与顺序重连各遍历节点一次；空间复杂度：O(n)，向量 v 与递归栈均占用 O(n) 空间。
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
    #[allow(dead_code)]
    pub fn flatten(root: &mut Option<Rc<RefCell<TreeNode>>>) {
        // 空树无需展开直接返回
        if root.is_none() {
            return;
        }
        let mut v: Vec<Option<Rc<RefCell<TreeNode>>>> = Vec::new();
        // Initialize the vector
        // 先序遍历整棵树，将所有节点引用按先序顺序存入向量 v
        Self::pre_order_traverse(&mut v, root);
        // Traverse the vector
        let n = v.len();
        // 遍历相邻节点对，置空左指针并将右指针连向下一先序节点
        for i in 0..n - 1 {
            v[i].as_ref().unwrap().borrow_mut().left = None;
            v[i].as_ref().unwrap().borrow_mut().right = v[i + 1].clone();
        }
    }

    #[allow(dead_code)]
    fn pre_order_traverse(
        v: &mut Vec<Option<Rc<RefCell<TreeNode>>>>,
        root: &Option<Rc<RefCell<TreeNode>>>,
    ) {
        if root.is_none() {
            return;
        }
        // 先记录当前节点，再克隆左右子节点指针分别递归先序遍历
        v.push(root.clone());
        let left = root.as_ref().unwrap().borrow().left.clone();
        let right = root.as_ref().unwrap().borrow().right.clone();
        Self::pre_order_traverse(v, &left);
        Self::pre_order_traverse(v, &right);
    }
}
