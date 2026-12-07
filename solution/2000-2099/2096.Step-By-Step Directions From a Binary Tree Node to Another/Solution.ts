// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法一：最近公共祖先 + DFS
//
// 【题目描述】
// 给你一棵 二叉树 的根节点 root ，这棵二叉树总共有 n 个节点。每个节点的值为 1 到 n 中的一个整数，且互不相同。给你一个整数 startValue ，表示起点节点 s 的值，和另一个不同的整数 destValue ，表示终点节点 t 的值。
//
// 请找到从节点 s 到节点 t 的 最短路径 ，并以字符串的形式返回每一步的方向。每一步用 大写 字母 'L' ，'R' 和 'U' 分别表示一种方向：
//
// - 'L' 表示从一个节点前往它的 左孩子 节点。
//
// - 'R' 表示从一个节点前往它的 右孩子 节点。
//
// - 'U' 表示从一个节点前往它的 父 节点。
//
// 请你返回从 s 到 t 最短路径 每一步的方向。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
// 输出："UURL"
// 解释：最短路径为：3 → 1 → 5 → 2 → 6 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1], startValue = 2, destValue = 1
// 输出："L"
// 解释：最短路径为：2 → 1 。
//
// 提示：
//
// - 树中节点数目为 n 。
//
// - 2 <= n <= 10^5
//
// - 1 <= Node.val <= n
//
// - 树中所有节点的值 互不相同 。
//
// - 1 <= startValue, destValue <= n
//
// - startValue != destValue
//
// 【算法思路】
// 1. 树中任意两节点之间的最短路径唯一，且必然经过它们的最近公共祖先（LCA）：从起点 s 一路向上到 LCA（每步均为 'U'），再从 LCA 沿左右子树向下走到终点 t（每步为 'L' 或 'R'）。
// 2. 先通过递归 lca 找到 startValue 与 destValue 的最近公共祖先 node，再从 node 出发分别 DFS 求出到 startValue 的路径 pathToStart 和到 destValue 的路径 pathToDest。
// 3. 将 pathToStart 的长度转换为等长的 'U' 串，再拼接 pathToDest 即为最短路径方向。
//
// 【图示推演】
// root = [5, 1, 2, 3, null, 6, 4], start = 3, dest = 6
//   LCA(3, 6) = 5
//   从 5 到 3: pathToStart = 「LL」 (长度 2 -> 向上走 「UU」)
//   从 5 到 6: pathToDest  = 「RL」
//   拼接结果: 「UU」 + 「RL」 = 「UURL」
//
// 【复杂度分析】
// 时间复杂度：O(n)，求 LCA 与两次 DFS 均至多遍历所有节点一次。
// 空间复杂度：O(n)，递归栈与路径字符串最坏占用 O(n) 空间。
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

function getDirections(root: TreeNode | null, startValue: number, destValue: number): string {
    const lca = (node: TreeNode | null, p: number, q: number): TreeNode | null => {
        if (node === null || [p, q].includes(node.val)) {
            return node;
        }
        const left = lca(node.left, p, q);
        const right = lca(node.right, p, q);

        // 若左右子树各含一个目标则当前节点为 LCA
        return left && right ? node : (left ?? right);
    };

    const dfs = (node: TreeNode | null, x: number, path: string[]): boolean => {
        if (node === null) {
            return false;
        }
        if (node.val === x) {
            return true;
        }
        path.push('L');
        if (dfs(node.left, x, path)) {
            return true;
        }
        // 左分支未命中时改探右分支，均失败则弹出回溯
        path[path.length - 1] = 'R';
        if (dfs(node.right, x, path)) {
            return true;
        }
        path.pop();
        return false;
    };

    const node = lca(root, startValue, destValue);
    const pathToStart: string[] = [];
    const pathToDest: string[] = [];
    dfs(node, startValue, pathToStart);
    dfs(node, destValue, pathToDest);
    // 将 pathToStart 长度转为 'U' 串并拼接 pathToDest
    return 'U'.repeat(pathToStart.length) + pathToDest.join('');
}
