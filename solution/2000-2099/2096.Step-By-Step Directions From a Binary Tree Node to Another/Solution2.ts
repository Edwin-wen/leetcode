// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法二：根路径去除最长公共前缀
//
// 【算法思路】
// 1. 无需单独求 LCA：直接从根节点 root 出发，通过两次 DFS 分别得到 root 到 startValue 的方向串 pathToStart 和到 destValue 的方向串 pathToDest。
// 2. 两条路径从根出发共享一段最长公共前缀，公共前缀的终点恰好就是二者的最近公共祖先（LCA）。
// 3. 找到首个分叉位置 i 后，起点回到 LCA 需要 len(pathToStart) - i 个 'U'，再拼接 pathToDest 从下标 i 开始的后缀即可。
//
// 【图示推演】
// root = [5, 1, 2, 3, null, 6, 4], start = 3, dest = 6
//   root -> 3: pathToStart = 「LL」
//   root -> 6: pathToDest  = 「RL」
//   最长公共前缀长度 i = 0 (首字符 'L' != 'R')
//   结果 = 'U' * (2 - 0) + 「RL」[0:] = 「UURL」
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历二叉树，线性扫描公共前缀。
// 空间复杂度：O(n)，递归栈与路径存储最坏 O(n)。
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
        // 左子树失败后将方向改为 'R' 继续搜索右子树
        path[path.length - 1] = 'R';
        if (dfs(node.right, x, path)) {
            return true;
        }
        path.pop();
        return false;
    };
    const pathToStart: string[] = [];
    const pathToDest: string[] = [];
    dfs(root, startValue, pathToStart);
    dfs(root, destValue, pathToDest);
    let i = 0;
    // 计算两条根路径的最长公共前缀长度 i
    while (pathToStart[i] === pathToDest[i]) {
        ++i;
    }
    // 将起点后缀转为等长 'U' 并拼接终点后缀
    return 'U'.repeat(pathToStart.length - i) + pathToDest.slice(i).join('');
}
