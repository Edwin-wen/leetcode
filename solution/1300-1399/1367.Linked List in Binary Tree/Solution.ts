// ============================================================================
// 1367. 二叉树中的链表 - 方法一：递归
// 【题目描述】
// 给你一棵以 root 为根的二叉树和一个 head 为第一个节点的链表。
//
// 如果在二叉树中，存在一条一直向下的路径，且每个点的数值恰好一一对应以 head 为首的链表中每个节点的值，那么请你返回 True ，否则返回 False 。
//
// 一直向下的路径的意思是：从树中某个节点开始，一直连续向下的路径。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [4,2,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
// 输出：true
// 解释：树中蓝色的节点构成了与链表对应的子路径。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,4,2,6], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
// 输出：true
//
// 示例 3：
//
// 输入：head = [1,4,2,6,8], root = [1,4,4,null,2,2,null,1,null,6,8,null,null,null,null,1,3]
// 输出：false
// 解释：二叉树中不存在一一对应链表的路径。
//
// 提示：
//
// - 二叉树和链表中的每个节点的值都满足 1 <= node.val <= 100 。
//
// - 链表包含的节点数目在 1 到 100 之间。
//
// - 二叉树包含的节点数目在 1 到 2500 之间。
//
// 【算法思路】
// 设计辅助函数 dfs(head, root) 判断从树节点 root 出发是否存在一条向下路径与链表 head 逐节点匹配。
// 主函数 isSubPath 遍历二叉树的每个节点作为起点：若 dfs(head, root) 成立则返回 true，否则继续在左子树或右子树中寻找起点。
// 【图示推演】
// head = 4 -> 2 -> 8
// 树路径: 1 -> 4 -> 2 -> 8
// isSubPath(4, 1): dfs(4,1) 失败 -> 递归左子树 isSubPath(4, 4) -> dfs(4,4)->dfs(2,2)->dfs(8,8)->dfs(null) 返回 true
// 【复杂度分析】
// 时间复杂度：O(n * min(2^L, n))，空间复杂度：O(h)，其中 n 为树节点数，L 为链表长度，h 为树高。
// ============================================================================

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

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

const dfs = (head: ListNode | null, root: TreeNode | null) => {
    // 链表遍历结束说明匹配成功
    if (head == null) {
        return true;
    }
    if (root == null || head.val !== root.val) {
        return false;
    }
    // 当前值相等，继续向下匹配左右子节点
    return dfs(head.next, root.left) || dfs(head.next, root.right);
};

function isSubPath(head: ListNode | null, root: TreeNode | null): boolean {
    if (root == null) {
        return false;
    }
    // 枚举当前节点及左右子树中的节点作为起点
    return dfs(head, root) || isSubPath(head, root.left) || isSubPath(head, root.right);
}
