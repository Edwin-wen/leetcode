// ============================================================================
// 1305. 两棵二叉搜索树中的所有元素 - 方法一：DFS + 归并
// 【题目描述】
// 给你 root1 和 root2 这两棵二叉搜索树。请你返回一个列表，其中包含 两棵树 中的所有整数并按 升序 排序。.
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [2,1,4], root2 = [1,0,3]
// 输出：[0,1,1,2,3,4]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [1,null,8], root2 = [8,1]
// 输出：[1,1,8,8]
//
// 提示：
//
// - 每棵树的节点数在 [0, 5000] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 二叉搜索树（BST）的中序遍历结果天然是有序（升序）序列。
// 分别对 root1 和 root2 进行中序遍历得到有序数组 a 与 b，再用双指针归并两个有序数组，即可在线性时间内得到全局升序结果。
// 【图示推演】
// 示例: root1 = [2,1,4], root2 = [1,0,3]
// 中序遍历 root1 -> a = [1, 2, 4]
// 中序遍历 root2 -> b = [0, 1, 3]
// 双指针归并: 0 < 1 -> [0]; 1 <= 1 -> [0,1]; 1 < 2 -> [0,1,1]; 2 < 3 -> [0,1,1,2]; 3 < 4 -> [0,1,1,2,3]; 余 4 -> [0,1,1,2,3,4]
// 【复杂度分析】
// 时间复杂度：O(n + m)，中序遍历与双指针归并均各访问每个节点一次。
// 空间复杂度：O(n + m)，用于存储两棵树的中序遍历结果及递归栈。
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

function getAllElements(root1: TreeNode | null, root2: TreeNode | null): number[] {
    const dfs = (root: TreeNode | null, nums: number[]) => {
        if (!root) {
            return;
        }
        // 中序遍历 BST 收集升序节点值
        dfs(root.left, nums);
        nums.push(root.val);
        dfs(root.right, nums);
    };
    const a: number[] = [];
    const b: number[] = [];
    dfs(root1, a);
    dfs(root2, b);
    const [m, n] = [a.length, b.length];
    const ans: number[] = [];
    let [i, j] = [0, 0];
    // 双指针归并有序数组 a 与 b
    while (i < m && j < n) {
        if (a[i] < b[j]) {
            ans.push(a[i++]);
        } else {
            ans.push(b[j++]);
        }
    }
    // 将剩余有序元素直接拼接到结果数组
    while (i < m) {
        ans.push(a[i++]);
    }
    while (j < n) {
        ans.push(b[j++]);
    }
    return ans;
}
