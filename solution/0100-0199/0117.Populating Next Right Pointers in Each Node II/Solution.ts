// ============================================================================
// 117. 填充每个节点的下一个右侧节点指针 II - 方法一：层序遍历（BFS）
//
// 【算法思路】
// 与第 116 题不同，本题的二叉树不再保证是完美二叉树，任意节点的左右孩子都可能缺失。
// 但广度优先搜索按层出队的框架依然天然适用：
// 1. 根节点入队后，每轮外层循环快照当前队列长度，确保只处理同一层的节点；
// 2. 维护前驱节点 p，从第二个节点开始将 p.next 指向当前节点 node，再令 p = node；
// 3. 若 node.left 或 node.right 存在则依次入队，供下一层连接使用。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, null, 7] 为例：
//   第 1 层：[1]       -> 1.next=null，入队 [2, 3]
//   第 2 层：[2, 3]    -> 2.next=3，入队 [4, 5, 7]（跳过 3 的空左孩子）
//   第 3 层：[4, 5, 7] -> 4.next=5, 5.next=7, 7.next=null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列占用的额外空间与最大层宽成正比。
//
// 【语言实现说明】
// 使用辅助数组 nq 收集下一层节点，并在每层结束后通过 q.splice 原地替换队列。
// ============================================================================

/**
 * Definition for Node.
 * class Node {
 *     val: number
 *     left: Node | null
 *     right: Node | null
 *     next: Node | null
 *     constructor(val?: number, left?: Node, right?: Node, next?: Node) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function connect(root: Node | null): Node | null {
    if (!root) {
        return null;
    }
    const q: Node[] = [root];
    while (q.length) {
        // nq 暂存下一层的全部非空子节点
        const nq: Node[] = [];
        let p: Node | null = null;
        for (const node of q) {
            if (p) {
                // 串联同层上一个节点 p 与当前节点 node
                p.next = node;
            }
            p = node;
            const { left, right } = node;
            left && nq.push(left);
            right && nq.push(right);
        }
        // 用下一层节点数组 nq 替换当前队列 q
        q.splice(0, q.length, ...nq);
    }
    return root;
}
