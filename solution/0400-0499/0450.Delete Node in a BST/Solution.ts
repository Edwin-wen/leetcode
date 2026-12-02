// ============================================================================
// 450. 删除二叉搜索树中的节点 - 方法一：递归删除
//
// 【算法思路】
// 利用二叉搜索树性质定位目标节点：若 root.val > key 则递归进入左子树删除；若 root.val < key 则递归进入右子树删除。
// 当 root.val == key 时分情况处理：若缺失左子树或右子树，直接返回非空一侧顶替原节点（双空返回 null）。
// 若左右子树均存在，可找到右子树中最左节点（即中序后继），将原左子树整体挂到该最左节点的左指针下，再用右子树根节点顶替被删除节点（或用后继值覆盖当前节点后在右子树中递归删除该后继）。
//
// 【图示推演】
// 以 root = [5,3,6,2,4,null,7], key = 3 为例：
//     5              5
//    ╱ ╲    删3     ╱ ╲
//   3   6  =====>  4   6
//  ╱ ╲   ╲        ╱     ╲
// 2   4   7      2       7
// 定位到 3 时左右均非空，右子树 4 的最左节点为 4，将 3 的左子树 2 挂到 4 的左侧，返回 4 顶替 3。
//
// 【复杂度分析】
// 时间复杂度：O(H)，其中 H 为二叉搜索树的高度，每次沿着树高向下查找并调整指针。
// 空间复杂度：O(H)，递归调用栈深度不超过树的高度 H。
//
// 【语言实现说明】
// 当左右子树均存在且 right.left 非空时，TypeScript 版本采用「寻找后继节点值覆盖 root.val，再从右子树递归删除该后继」的写法。
// ============================================================================

/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function deleteNode(root: TreeNode | null, key: number): TreeNode | null {
    if (root == null) {
        return root;
    }
    const { val, left, right } = root;
    // 根据 val 与 key 的大小关系递归更新左子树或右子树
    if (val > key) {
        root.left = deleteNode(left, key);
    } else if (val < key) {
        root.right = deleteNode(right, key);
    } else {
        // 叶子或单子节点情况：直接置空或由唯一子节点顶替
        if (left == null && right == null) {
            root = null;
        } else if (left == null || right == null) {
            root = left || right;
        } else {
            if (right.left == null) {
                right.left = left;
                root = right;
            } else {
                // 寻找右子树最小节点（中序后继），将其值赋给当前节点并递归删除右子树中的该值
                let minPreNode = right;
                while (minPreNode.left.left != null) {
                    minPreNode = minPreNode.left;
                }
                const minVal = minPreNode.left.val;
                root.val = minVal;
                minPreNode.left = deleteNode(minPreNode.left, minVal);
            }
        }
    }
    return root;
}
