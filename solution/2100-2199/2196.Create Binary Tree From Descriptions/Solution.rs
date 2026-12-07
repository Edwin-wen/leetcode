// ============================================================================
// 2196. 根据描述创建二叉树 - 方法一：哈希表
// 【题目描述】
// 给你一个二维整数数组 descriptions ，其中 descriptions[i] = [parent_i, child_i, isLeft_i] 表示 parent_i 是 child_i 在 二叉树 中的 父节点，二叉树中各节点的值 互不相同 。此外：
//
// - 如果 isLeft_i == 1 ，那么 child_i 就是 parent_i 的左子节点。
//
// - 如果 isLeft_i == 0 ，那么 child_i 就是 parent_i 的右子节点。
//
// 请你根据 descriptions 的描述来构造二叉树并返回其 根节点 。
//
// 测试用例会保证可以构造出 有效 的二叉树。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]
// 输出：[50,20,80,15,17,19]
// 解释：根节点是值为 50 的节点，因为它没有父节点。
// 结果二叉树如上图所示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：descriptions = [[1,2,1],[2,3,0],[3,4,1]]
// 输出：[1,2,null,null,3,4]
// 解释：根节点是值为 1 的节点，因为它没有父节点。
// 结果二叉树如上图所示。
//
// 提示：
//
// - 1 <= descriptions.length <= 10^4
//
// - descriptions[i].length == 3
//
// - 1 <= parent_i, child_i <= 10^5
//
// - 0 <= isLeft_i <= 1
//
// - descriptions 所描述的二叉树是一棵有效二叉树
//
// 【算法思路】
// 二叉树中各节点值互不相同。用哈希表 nodes 建立「节点值 -> TreeNode」的映射，用集合 children 记录所有作为子节点出现过的节点值。
// 遍历 descriptions，按需创建父节点和子节点，根据 isLeft 将子节点挂载到父节点的左或右指针上，并将子节点值加入 children。最后遍历 nodes，唯一不在 children 集合中的节点即为根节点。
// 【图示推演】
// 以 descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0]] 为例：
// 建边后：50(左:20, 右:80)，20(左:15, 右:17)
// nodes 键集：{20, 15, 17, 50, 80}
// children 集合：{15, 17, 20, 80}
// 差集 nodes - children = {50} -> 返回节点 50
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为 descriptions 长度，建树与找根各遍历一次。
// 空间复杂度：O(n)，用于哈希表 nodes 和集合 children。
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
use std::collections::{HashMap, HashSet};
use std::rc::Rc;
impl Solution {
    pub fn create_binary_tree(descriptions: Vec<Vec<i32>>) -> Option<Rc<RefCell<TreeNode>>> {
        let mut nodes = HashMap::new();
        let mut children = HashSet::new();

        for d in descriptions {
            let parent = d[0];
            let child = d[1];
            let is_left = d[2];

            // 使用 entry API 按需创建父节点和子节点
            nodes
                .entry(parent)
                .or_insert_with(|| Rc::new(RefCell::new(TreeNode::new(parent))));
            nodes
                .entry(child)
                .or_insert_with(|| Rc::new(RefCell::new(TreeNode::new(child))));

            // 根据 is_left 将子节点克隆引用挂到父节点左右子树
            if is_left == 1 {
                nodes.get(&parent).unwrap().borrow_mut().left =
                    Some(Rc::clone(nodes.get(&child).unwrap()));
            } else {
                nodes.get(&parent).unwrap().borrow_mut().right =
                    Some(Rc::clone(nodes.get(&child).unwrap()));
            }

            children.insert(child);
        }

        for (key, node) in &nodes {
            // 不在 children 集合中的唯一节点即为根节点
            if !children.contains(key) {
                return Some(Rc::clone(node));
            }
        }

        None
    }
}
