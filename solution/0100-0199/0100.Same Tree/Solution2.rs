// ============================================================================
// 100. 相同的树 - 方法二：BFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 使用队列按层序同步遍历两棵二叉树。初始时校验根节点空与非空情况并将 p、q 入队。
// 每轮同步出队一对对应节点进行比较：首先检查节点值是否相等；其次检查左孩子和右孩子是否「同为空或同为非空」，若结构不对称直接返回 false；最后将成对存在的左右子节点同步入队，直至队列为空返回 true。
//
// 【图示推演】
// 示例：p = [1, 2, 3], q = [1, 2, 3]
// 1) 入队一对根 (1, 1) -> 值相等且均有左右孩子 -> 左右子成对入队
// 2) 出队 (2, 2) -> 值相等且均无孩子
// 3) 出队 (3, 3) -> 值相等且均无孩子
// 队列清空未发现差异，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))；空间复杂度：O(min(m, n))，队列至多保存一层节点。
//
// 【语言实现说明】
// Rust 版本将两棵树的对应节点交替压入同一个双端队列 VecDeque 中（每次连续 pop_front 两个节点配对比较），并通过 take() 夺取子节点所有权入队。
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
use std::collections::VecDeque;
use std::rc::Rc;
impl Solution {
    pub fn is_same_tree(
        mut p: Option<Rc<RefCell<TreeNode>>>,
        mut q: Option<Rc<RefCell<TreeNode>>>,
    ) -> bool {
        let mut queue = VecDeque::new();
        if p.is_some() {
            queue.push_back(p.take());
        }
        if q.is_some() {
            queue.push_back(q.take());
        }
        // 若仅有一棵树非空（队列长度为 1），结构不同直接返回 false
        if queue.len() == 1 {
            return false;
        }
        while queue.len() != 0 {
            if let (Some(mut node1), Some(mut node2)) = (queue.pop_front(), queue.pop_front()) {
                let mut node1 = node1.as_mut().unwrap().borrow_mut();
                let mut node2 = node2.as_mut().unwrap().borrow_mut();
                // 成对弹出两树对应节点并比对值是否相等
                if node1.val != node2.val {
                    return false;
                }
                // 模式匹配检查左右孩子存在性是否一致，一致且非空时成对入队
                match (node1.left.is_some(), node2.left.is_some()) {
                    (false, false) => {}
                    (true, true) => {
                        queue.push_back(node1.left.take());
                        queue.push_back(node2.left.take());
                    }
                    (_, _) => {
                        return false;
                    }
                }
                match (node1.right.is_some(), node2.right.is_some()) {
                    (false, false) => {}
                    (true, true) => {
                        queue.push_back(node1.right.take());
                        queue.push_back(node2.right.take());
                    }
                    (_, _) => {
                        return false;
                    }
                }
            }
        }
        true
    }
}
