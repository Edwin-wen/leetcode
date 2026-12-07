// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法三：显式栈求 LCA + 显式栈 DFS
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
// 1. 当二叉树退化为长度为 n = 10^5 的单链时，递归实现可能触发栈溢出。本方法使用显式栈模拟后序遍历求 LCA 以及回溯式 DFS 求方向串。
// 2. 显式栈求 LCA：状态 0 表示首次访问节点，若为目标值则记录结果，否则按「当前节点(状态1)、右孩子(0)、左孩子(0)」入栈；状态 1 表示左右子树均已计算完毕，汇总左右返回值。
// 3. 显式栈 DFS 找路径：状态 0 尝试向左走并追加 'L'；状态 1 表示左子树未找到，改末尾为 'R' 并探索右子树；状态 2 表示左右均未找到，弹出末尾字符回溯。
//
// 【图示推演】
// 显式栈 DFS 找目标 x 的状态机:
//   state=0: 命中 x 返回 true; 否则 path+='L', 压入 (node,1), (node.left,0)
//   state=1: 左子树失败 -> path[-1]='R', 压入 (node,2), (node.right,0)
//   state=2: 右子树也失败 -> path.pop() 回溯
// 求得 LCA 后同理拼出 'U' * len(pathToStart) + pathToDest。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在显式栈中进出常数次。
// 空间复杂度：O(n)，显式栈、LCA 返回值哈希表与路径均占用 O(n) 空间。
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
    const lca = (root: TreeNode | null, p: number, q: number): TreeNode | null => {
        const ret = new Map<TreeNode, TreeNode | null>();
        const stk: [TreeNode | null, number][] = [[root, 0]];
        while (stk.length) {
            const [node, state] = stk.pop()!;
            if (state === 0) {
                if (node === null) {
                    continue;
                }
                if (node.val === p || node.val === q) {
                    ret.set(node, node);
                    continue;
                }
                // 显式栈压入完成标记 state=1 及左右孩子，避免递归爆栈
                stk.push([node, 1]);
                stk.push([node.right, 0]);
                stk.push([node.left, 0]);
            } else {
                const left = node!.left ? ret.get(node!.left) : null;
                const right = node!.right ? ret.get(node!.right) : null;
                // 在左右子树均返回后合并 LCA 结果
                ret.set(node!, left && right ? node : (left ?? right));
            }
        }
        return ret.get(root!) ?? null;
    };

    const dfs = (start: TreeNode | null, x: number, path: string[]): boolean => {
        const stk: [TreeNode | null, number][] = [[start, 0]];
        while (stk.length) {
            const [node, state] = stk.pop()!;
            if (state === 0) {
                if (node === null) {
                    continue;
                }
                if (node.val === x) {
                    return true;
                }
                path.push('L');
                stk.push([node, 1]);
                stk.push([node.left, 0]);
            } else if (state === 1) {
                // 左子树未找到目标时改末尾为 'R' 并压入右孩子
                path[path.length - 1] = 'R';
                stk.push([node, 2]);
                stk.push([node!.right, 0]);
            } else {
                path.pop();
            }
        }
        return false;
    };

    const node = lca(root, startValue, destValue);
    const pathToStart: string[] = [];
    const pathToDest: string[] = [];
    dfs(node, startValue, pathToStart);
    dfs(node, destValue, pathToDest);
    return 'U'.repeat(pathToStart.length) + pathToDest.join('');
}
