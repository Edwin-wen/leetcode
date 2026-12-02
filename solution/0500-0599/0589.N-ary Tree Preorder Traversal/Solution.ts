// ============================================================================
// 589. N 叉树的前序遍历 - 方法一：递归
//
// 【算法思路】
// N 叉树的前序遍历顺序为：先访问当前根节点，再从左到右依次递归遍历每棵子树。
// 若当前节点为空则直接返回；否则将当前节点值写入答案，并按 children 顺序递归。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: 1 -> (3 -> 5 -> 6) -> 2 -> 4
//     ╱ ╲          结果: [1, 3, 5, 6, 2, 4]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（最坏树高为 n 的递归栈开销），其中 n 为节点数。
// ============================================================================

/**
 * Definition for node.
 * class Node {
 *     val: number
 *     children: Node[]
 *     constructor(val?: number) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.children = []
 *     }
 * }
 */

function preorder(root: Node | null): number[] {
    const ans: number[] = [];
    const dfs = (root: Node | null) => {
        // 空节点直接返回
        if (!root) {
            return;
        }
        // 前序加入当前节点值
        ans.push(root.val);
        // 依次递归所有孩子节点
        for (const child of root.children) {
            dfs(child);
        }
    };
    dfs(root);
    return ans;
}
