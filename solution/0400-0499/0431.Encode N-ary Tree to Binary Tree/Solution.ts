// ============================================================================
// 431. 将 N 叉树编码为二叉树 - 方法一：左孩子右兄弟表示法
//
// 【算法思路】
// 经典的「左孩子右兄弟（Left-Child Right-Sibling）」双指针映射可以实现 N 叉树与二叉树之间的无损可逆转换。
// 编码（encode）：N 叉树节点 root 对应二叉树节点 node；node.left 指向第一个孩子 encode(children[0])，而其余孩子 children[1..] 依次串在该左孩子的右指针链（right）上。
// 解码（decode）：二叉树节点 data 还原为 N 叉树节点 node；若 data.left 非空，则从 data.left 出发不断沿 right 指针游走，把沿途每个二叉树节点递归 decode 后加入 node.children。
//
// 【图示推演】
// N 叉树:   1          编码为二叉树:    1
//         ╱ | ╲                         ╱
//        3  2  4                       3
//       ╱ ╲                           ╱ ╲
//      5   6                         5   2
//                                     ╲   ╲
//                                      6   4
//
// 【复杂度分析】
// 时间复杂度：O(n)，编码和解码过程中每个节点恰好处理一次。
// 空间复杂度：O(n)，递归栈深度最坏可达 O(n)（例如树极深或单层兄弟极多导致右链很长）。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     children: _Node[]
 *
 *     constructor(v: number) {
 *         this.val = v;
 *         this.children = [];
 *     }
 * }
 */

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

class Codec {
    constructor() {}

    // Encodes an n-ary tree to a binary tree.
    serialize(root: _Node | null): TreeNode | null {
        if (root === null) {
            return null;
        }
        const node = new TreeNode(root.val);
        if (root.children.length === 0) {
            return node;
        }
        // 第一个孩子挂载到二叉树节点的 left
        let left: TreeNode | null = this.serialize(root.children[0]);
        node.left = left;
        // 其余兄弟节点依次串联到 left.right 链上
        for (let i = 1; i < root.children.length; i++) {
            if (left) {
                left.right = this.serialize(root.children[i]);
                left = left.right;
            }
        }
        return node;
    }

    // Decodes your binary tree back to an n-ary tree.
    deserialize(root: TreeNode | null): _Node | null {
        if (root === null) {
            return null;
        }
        const node = new _Node(root.val);
        if (root.left === null) {
            return node;
        }
        let left: TreeNode | null = root.left;
        // 解码时从 root.left 出发沿 right 指针还原全部孩子
        while (left !== null) {
            node.children.push(this.deserialize(left));
            left = left.right;
        }
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.deserialize(codec.serialize(root));
