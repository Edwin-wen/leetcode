// ============================================================================
// 100. 相同的树 - 方法二：BFS
//
// 【题目描述】
// 给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
//
// 如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：p = [1,2,3], q = [1,2,3]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：p = [1,2], q = [1,null,2]
// 输出：false
//
// 示例 3：
//
// [图示见题面]
//
// 输入：p = [1,2,1], q = [1,1,2]
// 输出：false
//
// 提示：
//
// - 两棵树上的节点数目都在范围 [0, 100] 内
//
// - -10^4
//
// 【算法思路】
// 使用队列按层序同步遍历两棵二叉树。初始时校验根节点空与非空情况并将 p、q 入队。
// 每轮同步出队一对对应节点进行比较：首先检查节点值是否相等；其次检查左孩子和右孩子是否「同为空或同为非空」，若结构不对称直接返回 false；最后将成对存在的左右子节点同步入队，直至队列为空返回 true。
//
// 【图示推演】
// 示例：p = [1, 2, 3], q = [1, 2, 3]
// 1) 入队一对根 (1, 1) -> 值相等且均有左右孩子 -> 左右子成对入队
// 2) 出队 (2, 2) -> 值相等且均无孩子
// 3) 出队 (3, 3) -> 值相等且均无孩子
// 队列清空未发现差异，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(min(m, n))；空间复杂度：O(min(m, n))，队列至多保存一层节点。
//
// 【语言实现说明】
// TypeScript 版本采用单个队列交替存放两棵树的对应节点（连续入队 p、q，每轮 shift 出一对节点进行比较），而非分别维护两个队列。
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

function isSameTree(p: TreeNode | null, q: TreeNode | null): boolean {
    const queue = [];
    p && queue.push(p);
    q && queue.push(q);
    // 队列长度若为 1 说明一棵为空一棵非空，直接返回 false
    if (queue.length === 1) {
        return false;
    }
    while (queue.length !== 0) {
        const node1 = queue.shift();
        const node2 = queue.shift();
        // 成对取出队首节点比较其值
        if (node1.val !== node2.val) {
            return false;
        }
        // 校验左、右孩子是否同时为空或同时非空，防止结构不匹配
        if (
            (node1.left == null && node2.left != null) ||
            (node1.left != null && node2.left == null)
        ) {
            return false;
        }
        if (
            (node1.right == null && node2.right != null) ||
            (node1.right != null && node2.right == null)
        ) {
            return false;
        }

        if (node1.left != null) {
            queue.push(node1.left);
            queue.push(node2.left);
        }
        if (node1.right != null) {
            queue.push(node1.right);
            queue.push(node2.right);
        }
    }
    return true;
}
