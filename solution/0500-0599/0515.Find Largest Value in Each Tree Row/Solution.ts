// ============================================================================
// 515. 在每个树行中找最大值 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给定一棵二叉树的根节点 root ，请找出该二叉树中每一层的最大值。
//
// 示例1：
//
// [图示见题面]
//
// 输入: root = [1,3,2,5,3,null,9]
// 输出: [1,3,9]
//
// 示例2：
//
// 输入: root = [1,2,3]
// 输出: [1,3]
//
// 提示：
//
// - 二叉树的节点个数的范围是 [0,10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 利用队列执行层序遍历，若根节点为空则直接返回空列表。
// 每轮记录当前层节点个数，逐一弹出并维护本层最大值 x，同时将非空左右子节点压入队列供下一层处理；每层结束将 x 追加到结果数组中。
//
// 【图示推演】
// 以 root = [1, 3, 2, 5, 3, null, 9] 为例：
// 第 0 层：[1] -> max = 1, ans = [1]
// 第 1 层：[3, 2] -> max = 3, ans = [1, 3]
// 第 2 层：[5, 3, 9] -> max = 9, ans = [1, 3, 9] -> 返回
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
//
// 【语言实现说明】
// TypeScript 实现通过临时数组 nq 收集下一层节点并整体替换 q，避免频繁 shift() 带来的头部移动开销。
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

function largestValues(root: TreeNode | null): number[] {
    const ans: number[] = [];
    if (!root) {
        return ans;
    }
    const q: TreeNode[] = [root];
    while (q.length) {
        // 使用新数组 nq 收集下一层节点，避免队列头部 shift 退化
        const nq: TreeNode[] = [];
        let x = -Infinity;
        for (const { val, left, right } of q) {
            // 扫描当前层全部节点并维护最大值 x
            x = Math.max(x, val);
            if (left) {
                nq.push(left);
            }
            if (right) {
                nq.push(right);
            }
        }
        // 记录本层最大值并将 q 替换为下一层节点列表
        ans.push(x);
        q.length = 0;
        q.push(...nq);
    }
    return ans;
}
