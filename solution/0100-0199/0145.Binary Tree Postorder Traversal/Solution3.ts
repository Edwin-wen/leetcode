// ============================================================================
// 145. 二叉树的后序遍历 - 方法三：Morris 实现后序遍历
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历 。
//
// 示例 1：
//
// 输入：root = [1,null,2,3]
//
// 输出：[3,2,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,5,null,8,null,null,6,7,9]
//
// 输出：[4,6,7,5,2,9,8,3,1]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = []
//
// 输出：[]
//
// 示例 4：
//
// 输入：root = [1]
//
// 输出：[1]
//
// 提示：
//
// - 树中节点的数目在范围 [0, 100] 内
//
// - -100 <= Node.val <= 100
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
//
// 【算法思路】
// 与方法二同理，利用对称性先以 Morris 方式执行「根 -> 右 -> 左」遍历，再将结果逆序即可得「左 -> 右 -> 根」。
// 1. 若 root 无右子树，记录 root->val 后向左子树 root->left 移动；
// 2. 若 root 有右子树，找右子树的最左节点 next（中序后继）：
//    - 若 next->left 为空：记录 root->val，建线索 next->left = root 后进入 root->right；
//    - 若 next->left == root：断线索 next->left = nullptr 后进入 root->left。
//
// 【图示推演】
// 以 root = [1, null, 2, 3] 为例：
// 1) root=1 有右子 2，最左节点 next=3，3.left=null -> 记 1，连 3.left=1，root=2
// 2) root=2 无右子 -> 记 2，root=2.left=3
// 3) root=3 无右子 -> 记 3，沿线索回到 root=3.left=1
// 4) root=1 发现 3.left==1 -> 断线，root=1.left=null，逆序 [1,2,3] 得 [3,2,1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点与边被访问常数次。
// 空间复杂度：O(1)，不计返回结果列表，仅使用常数级指针。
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

function postorderTraversal(root: TreeNode | null): number[] {
    const ans: number[] = [];
    while (root !== null) {
        const { val, left, right } = root;
        if (right === null) {
            // 无右子树时直接记录并向左（或沿线索）推进
            ans.push(val);
            root = left;
        } else {
            // 找右子树最左节点 next
            let next = right;
            while (next.left !== null && next.left !== root) {
                next = next.left;
            }
            if (next.left === null) {
                // 首次访问：记录值并设置 next.left = root 线索后向右走
                ans.push(val);
                next.left = root;
                root = right;
            } else {
                next.left = null;
                root = left;
            }
        }
    }
    // 反转「根-右-左」序列返回「左-右-根」
    return ans.reverse();
}
