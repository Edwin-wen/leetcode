// ============================================================================
// 655. 输出二叉树 - 方法一：两次 DFS（先求树高再填表）
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你构造一个下标从 0 开始、大小为 m x n 的字符串矩阵 res ，用以表示树的 格式化布局 。构造此格式化布局矩阵需要遵循以下规则：
//
// - 树的 高度 为 height ，矩阵的行数 m 应该等于 height + 1 。
//
// - 矩阵的列数 n 应该等于 2^height+1 - 1 。
//
// - 根节点 需要放置在 顶行 的 正中间 ，对应位置为 res[0][(n-1)/2] 。
//
// - 对于放置在矩阵中的每个节点，设对应位置为 res[r][c] ，将其左子节点放置在 res[r+1][c-2^height-r-1] ，右子节点放置在 res[r+1][c+2^height-r-1] 。
//
// - 继续这一过程，直到树中的所有节点都妥善放置。
//
// - 任意空单元格都应该包含空字符串 "" 。
//
// 返回构造得到的矩阵 res 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2]
// 输出：
// [["","1",""],
// ["2","",""]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4]
// 输出：
// [["","","","1","","",""],
// ["","2","","","","3",""],
// ["","","4","","","",""]]
//
// 提示：
//
// - 树中节点数在范围 [1, 2^10] 内
//
// - -99 <= Node.val <= 99
//
// - 树的深度在范围 [1, 10] 内
//
// 【算法思路】
// 题目规定高度为 height（根节点高度为 0，单节点树 height = 0）的二叉树需要放在 m = height + 1 行、n = 2^(height + 1) - 1 列的矩阵中。
// 因此分两步完成：第一步通过 DFS 计算树的高度 h（空节点返回 -1，非空节点返回 1 + max(左高, 右高)）；据此初始化 m x n 的空字符串矩阵。
// 第二步从根节点放置在顶行正中 (0, (n - 1) / 2) 开始再次 DFS 填表：每到一个节点 (r, c)，写入节点值字符串，若存在左、右子节点，则分别放在下一行的 (r + 1, c - 2^(h - r - 1)) 与 (r + 1, c + 2^(h - r - 1))。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4]，求得高度 h = 2 -> m = 3, n = 7
// 第 0 行：根 1 放在 c = (7-1)/2 = 3
// 第 1 行：偏移 2^(2-0-1) = 2 -> 左子 2 在 (1, 1)，右子 3 在 (1, 5)
// 第 2 行：偏移 2^(2-1-1) = 1 -> 节点 2 的右子 4 在 (2, 1+1) = (2, 2)
// 结果矩阵：[['','','','1','','',''], ['','2','','','','3',''], ['','','4','','','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，其中 h 为树高，需要初始化并填充 (h + 1) x (2^(h + 1) - 1) 的矩阵。
// - 空间复杂度：O(h)，不计返回结果矩阵，两次递归调用栈深度均为 O(h)。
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

function printTree(root: TreeNode | null): string[][] {
    // 递归求取二叉树最大深度 height（根为第 0 层）
    const getHeight = (root: TreeNode | null, h: number) => {
        if (root == null) {
            return h - 1;
        }
        return Math.max(getHeight(root.left, h + 1), getHeight(root.right, h + 1));
    };

    const height = getHeight(root, 0);
    // 依据题目公式初始化全空字符串矩阵
    const m = height + 1;
    const n = 2 ** (height + 1) - 1;
    const res: string[][] = Array.from({ length: m }, () => new Array(n).fill(''));
    const dfs = (root: TreeNode | null, i: number, j: number) => {
        if (root === null) {
            return;
        }
        const { val, left, right } = root;
        // 填充当前位置并按列偏移 2^(height - i - 1) 递归左右分支
        res[i][j] = val + '';
        dfs(left, i + 1, j - 2 ** (height - i - 1));
        dfs(right, i + 1, j + 2 ** (height - i - 1));
    };
    dfs(root, 0, (n - 1) >>> 1);
    return res;
}
