// ============================================================================
// 590. N 叉树的后序遍历 - 方法一：递归
//
// 【算法思路】
// N 叉树的后序遍历顺序为：先按从左到右的顺序递归遍历所有子树，最后访问当前根节点。
// 递归遇到空指针直接返回；遍历完 children 后再把 root.val 加入结果列表。
//
// 【图示推演】
//         1
//       ╱ | ╲
//      3  2  4     访问顺序: (5 -> 6 -> 3) -> 2 -> 4 -> 1
//     ╱ ╲          结果: [5, 6, 3, 2, 4, 1]
//    5   6
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈空间），其中 n 为节点数。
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

function postorder(root: Node | null): number[] {
    const ans: number[] = [];
    const dfs = (root: Node | null) => {
        // 递归终止条件：空节点
        if (!root) {
            return;
        }
        // 先遍历所有孩子子树
        for (const child of root.children) {
            dfs(child);
        }
        // 最后记录当前根节点的值
        ans.push(root.val);
    };
    dfs(root);
    return ans;
}
