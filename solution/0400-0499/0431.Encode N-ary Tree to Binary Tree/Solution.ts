// ============================================================================
// 431. 将 N 叉树编码为二叉树 - 方法一：左孩子右兄弟表示法
//
// 【题目描述】
// 设计一个算法，可以将 N 叉树编码为二叉树，并能将该二叉树解码为原 N 叉树。一个 N 叉树是指每个节点都有不超过 N 个孩子节点的有根树。类似地，一个二叉树是指每个节点都有不超过 2 个孩子节点的有根树。你的编码 / 解码的算法的实现没有限制，你只需要保证一个 N 叉树可以编码为二叉树且该二叉树可以解码回原始 N 叉树即可。
//
// 例如，你可以将下面的 3-叉 树以该种方式编码：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
//
// 注意，上面的方法仅仅是一个例子，可能可行也可能不可行。你没有必要遵循这种形式转化，你可以自己创造和实现不同的方法。
//
// 示例 1：
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：[1,null,3,2,4,null,5,6]
//
// 示例 2：
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
//
// 示例 3：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - N 的范围在 [1, 10^4]
//
// - 0 <= Node.val <= 10^4
//
// - N 叉树的高度小于等于 1000。
//
// - 不要使用类成员 / 全局变量 / 静态变量来存储状态。你的编码和解码算法应是无状态的。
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
