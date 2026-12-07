// ============================================================================
// 919. 完全二叉树插入器 - 方法一：BFS
//
// 【题目描述】
// 完全二叉树 是每一层（除最后一层外）都是完全填充（即，节点数达到最大）的，并且所有的节点都尽可能地集中在左侧。
//
// 设计一种算法，将一个新节点插入到一棵完全二叉树中，并在插入后保持其完整。
//
// 实现 CBTInserter 类:
//
// - CBTInserter(TreeNode root) 使用头节点为 root 的给定树初始化该数据结构；
//
// - CBTInserter.insert(int v) 向树中插入一个值为 Node.val == val的新节点 TreeNode。使树保持完全二叉树的状态，并返回插入节点 TreeNode 的父节点的值；
//
// - CBTInserter.get_root() 将返回树的头节点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入
// ["CBTInserter", "insert", "insert", "get_root"]
// [[[1, 2]], [3], [4], []]
// 输出
// [null, 1, 2, [1, 2, 3, 4]]
//
// 解释
// CBTInserter cBTInserter = new CBTInserter([1, 2]);
// cBTInserter.insert(3); // 返回 1
// cBTInserter.insert(4); // 返回 2
// cBTInserter.get_root(); // 返回 [1, 2, 3, 4]
//
// 提示：
//
// - 树中节点数量范围为 [1, 1000]
//
// - 0 <= Node.val <= 5000
//
// - root 是完全二叉树
//
// - 0 <= val <= 5000
//
// - 每个测试用例最多调用 insert 和 get_root 操作 10^4 次
//
// 【算法思路】
// 1. 完全二叉树按层序编号（0-based）存入数组 tree 后，满足堆的父子下标关系：下标为 k 的节点其父节点下标为 (k - 1) // 2。
// 2. 构造时使用 BFS 层序遍历整棵树，将所有节点依次加入数组 tree。
// 3. insert(val) 时，新节点将位于下标 tree.size()，其父节点必为 p = tree[(tree.size() - 1) / 2]；将新节点追加到 tree 并挂载到 p 的左或右空位，返回 p.val。
//
// 【图示推演】
// 初始树 [1, 2] -> BFS 存入数组 tree = [1, 2]：
//   insert(3): len=2 -> 父下标 (2-1)//2 = 0 (节点 1)，1.right = 3 -> tree=[1,2,3]，返回 1
//   insert(4): len=3 -> 父下标 (3-1)//2 = 1 (节点 2)，2.left  = 4 -> tree=[1,2,3,4]，返回 2
//   get_root(): 返回 tree[0] (节点 1)。
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n)，insert 与 get_root 均为 O(1)。
// - 空间复杂度：O(n)，数组 tree 存储所有节点引用。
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

class CBTInserter {
    private tree: TreeNode[] = [];

    constructor(root: TreeNode | null) {
        if (root === null) {
            return;
        }
        const q: TreeNode[] = [root];
        while (q.length) {
            const t: TreeNode[] = [];
            for (const node of q) {
                // BFS 层序遍历将所有节点按完全二叉树顺序存入数组
                this.tree.push(node);
                node.left !== null && t.push(node.left);
                node.right !== null && t.push(node.right);
            }
            q.splice(0, q.length, ...t);
        }
    }

    insert(val: number): number {
        // 利用完全二叉树性质 O(1) 定位新节点的父节点
        const p = this.tree[(this.tree.length - 1) >> 1];
        const node = new TreeNode(val);
        this.tree.push(node);
        // 优先挂在父节点左空位，否则挂在右空位
        if (p.left === null) {
            p.left = node;
        } else {
            p.right = node;
        }
        return p.val;
    }

    get_root(): TreeNode | null {
        return this.tree[0];
    }
}

/**
 * Your CBTInserter object will be instantiated and called as such:
 * var obj = new CBTInserter(root)
 * var param_1 = obj.insert(val)
 * var param_2 = obj.get_root()
 */
