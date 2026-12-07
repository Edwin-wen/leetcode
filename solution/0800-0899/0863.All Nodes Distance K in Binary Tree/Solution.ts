// ============================================================================
// 863. 二叉树中所有距离为 K 的结点 - 方法一：两次 DFS + 父指针映射
// 【题目描述】
// 给定一个二叉树（具有根结点 root）， 一个目标结点 target ，和一个整数值 k ，返回到目标结点 target 距离为 k 的所有结点的值的数组。
//
// 答案可以以 任何顺序 返回。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// 输出：[7,4,1]
// 解释：所求结点为与目标结点（值为 5）距离为 2 的结点，值分别为 7，4，以及 1
//
// 示例 2:
//
// 输入: root = [1], target = 1, k = 3
// 输出: []
//
// 提示:
//
// - 节点数在 [1, 500] 范围内
//
// - 0 <= Node.val <= 500
//
// - Node.val 中所有值 不同
//
// - 目标结点 target 是树上的结点。
//
// - 0 <= k <= 1000
//
// 【算法思路】
// 二叉树只有指向左右孩子的指针，无法直接向上回溯祖先。先用第一次 DFS 遍历整棵树，用哈希表 g 记录每个节点的父节点。
// 随后从 target 节点出发做第二次 DFS，向「左孩子、右孩子、父节点」三个方向各进一步，同时传入来源节点 fa 防止走回头路。
// 当剩余距离 k 递减为 0 时，将当前节点值加入答案数组并停止继续深入。
//
// 【图示推演】
// root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// 1) 建父表 g: g[5]=3, g[1]=3, g[6]=5, g[2]=5, g[7]=2, g[4]=2
// 2) 从 5(k=2) 三向扩展 (避开来路):
//    ├─ 向下 ─> 6(k=1) ─> 空
//    ├─ 向下 ─> 2(k=1) ─> 7(k=0) 收录 7, 4(k=0) 收录 4
//    └─ 向上 ─> 3(k=1) ─> 1(k=0) 收录 1  │ 结果: [7, 4, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历均只访问每个节点一次。
// 空间复杂度：O(n)，哈希表存储 n 个节点的父指针及递归调用栈。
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

function distanceK(root: TreeNode | null, target: TreeNode | null, k: number): number[] {
    const g = new Map<TreeNode, TreeNode | null>();
    const ans: number[] = [];

    const dfs = (node: TreeNode | null, fa: TreeNode | null) => {
        if (!node) {
            return;
        }
        // 记录每个节点对应的父节点到 Map 中
        g.set(node, fa);
        dfs(node.left, node);
        dfs(node.right, node);
    };

    const dfs2 = (node: TreeNode | null, fa: TreeNode | null, k: number) => {
        if (!node) {
            return;
        }
        // 恰好移动 k 步到达当前节点，收集其 val
        if (k === 0) {
            ans.push(node.val);
            return;
        }
        // 向左右子树及父节点三路扩展，通过 nxt !== fa 防走回头路
        for (const nxt of [node.left, node.right, g.get(node) || null]) {
            if (nxt !== fa) {
                dfs2(nxt, node, k - 1);
            }
        }
    };

    dfs(root, null);
    dfs2(target, null, k);
    return ans;
}
