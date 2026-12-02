// ============================================================================
// 2471. 逐层排序二叉树所需的最少操作数目 - 方法一：BFS + 离散化 + 置换环交换
// 【算法思路】
// 使用 BFS 按层遍历二叉树，收集每一层的节点值数组 t，各层之间的排序操作相互独立。
// 对于单层数组，将其排序并离散化映射到目标下标 0..m-1；随后遍历每个位置 i，若 t[i] != i 则不断将 t[i] 交换到其目标位置 t[t[i]]，每交换一次使至少一个元素归位，总交换次数即为该层最少操作数。
// 将所有层的最少交换次数累加即为答案。
// 【图示推演】
// 示例某层: t = [7, 6, 8, 5]
// 排序后:   [5, 6, 7, 8] -> 离散化映射: 5->0, 6->1, 7->2, 8->3
// 映射后 t = [2, 1, 3, 0]
// i=0: t[0]=2 != 0 -> swap(t[0], t[2]) -> [3, 1, 2, 0] (+1)
//      t[0]=3 != 0 -> swap(t[0], t[3]) -> [0, 1, 2, 3] (+1)
// 所有元素已归位，该层最少操作数为 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为二叉树节点数，每层排序与离散化总耗时 O(n log n)，置换归位总耗时 O(n)。
// 空间复杂度：O(n)，BFS 队列与每层辅助数组及哈希表空间总计 O(n)。
//
// 【语言实现说明】
// 本实现在每层内采用选择排序直接寻找最小元素并交换，无需离散化哈希表，最坏单层时间复杂度为 O(m^2)。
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

function minimumOperations(root: TreeNode | null): number {
    const queue = [root];
    let ans = 0;
    while (queue.length !== 0) {
        const n = queue.length;
        const row: number[] = [];
        // BFS 提取当前层的所有节点值
        for (let i = 0; i < n; i++) {
            const { val, left, right } = queue.shift();
            row.push(val);
            left && queue.push(left);
            right && queue.push(right);
        }
        for (let i = 0; i < n - 1; i++) {
            let minIdx = i;
            for (let j = i + 1; j < n; j++) {
                // 扫描后缀找到最小元素的位置 minIdx
                if (row[j] < row[minIdx]) {
                    minIdx = j;
                }
            }
            if (i !== minIdx) {
                // 若最小值不在位置 i 则交换并计数加一
                [row[i], row[minIdx]] = [row[minIdx], row[i]];
                ans++;
            }
        }
    }
    return ans;
}
