// ============================================================================
// 222. 完全二叉树的节点个数 - 方法二：二分查找（利用完全二叉树高度性质）
//
// 【算法思路】
// 完全二叉树除最底层外每层全满，且最底层节点集中在左侧。分别沿最左路径统计当前根的左子树高度 left 与右子树高度 right：
// 若 left == right，说明左子树必为满二叉树（最后一层已填满且落入右子树），左子树加根节点共 2^left 个节点，只需递归右子树；
// 若 left > right，说明右子树已退到底层且为少一层的满二叉树，右子树加根节点共 2^right 个节点，只需递归左子树。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, 6] 为例：
//         1          left = depth(2) = 2 (路径 2->4)
//        ╱ ╲         right = depth(3) = 2 (路径 3->6)
//       2   3        left == right => 左子树满，贡献 1<<2 = 4，递归右子树(3)
//      ╱ ╲ ╱
//     4  5 6         对子树(3): left = depth(6) = 1, right = depth(null) = 0
//                    left > right => 右子树满(空)，贡献 1<<0 = 1，递归左子树(6)得 1
//   总节点数 = 4 + 1 + 1 = 6。
//
// 【复杂度分析】
// 时间复杂度：O((log n)^2)，每次递归沿最左链求高耗时 O(log n)，最多递归 O(log n) 层。
// 空间复杂度：O(log n)，递归调用栈的深度等于完全二叉树的高度。
//
// 【语言实现说明】
// Rust 版本实际采用方法二（利用左右子树最左高度判断哪侧为满二叉树），其中 depth 通过递归向左下探求解。
// ============================================================================

use std::cell::RefCell;
use std::rc::Rc;

impl Solution {
    pub fn count_nodes(root: Option<Rc<RefCell<TreeNode>>>) -> i32 {
        if let Some(node) = root {
            let node = node.borrow();
            // 分别计算当前节点左、右子树沿着最左路径的高度
            let left = Self::depth(&node.left);
            let right = Self::depth(&node.right);
            // 左右高度相等说明左子树已填满，直接用 1<<left 算出左子树与根的节点数，仅递归右子树
            if left == right {
                Self::count_nodes(node.right.clone()) + (1 << left)
            } else {
                // 左高大于右高说明右子树为少一层的满二叉树，贡献 1<<right，仅递归左子树
                Self::count_nodes(node.left.clone()) + (1 << right)
            }
        } else {
            0
        }
    }

    fn depth(root: &Option<Rc<RefCell<TreeNode>>>) -> i32 {
        if let Some(node) = root {
            // 不断沿 left 指针递归深入，统计完全二叉树子树的最大高度
            Self::depth(&node.borrow().left) + 1
        } else {
            0
        }
    }
}
