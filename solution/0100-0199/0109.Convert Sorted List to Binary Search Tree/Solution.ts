// ============================================================================
// 109. 有序链表转换二叉搜索树 - 方法一：链表转数组 + 二分分治
//
// 【题目描述】
// 给定一个单链表的头节点 head ，其中的元素 按升序排序 ，将其转换为 平衡 二叉搜索树。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: head = [-10,-3,0,5,9]
// 输出: [0,-3,9,-10,null,5]
// 解释: 一个可能的答案是[0，-3,9，-10,null,5]，它表示所示的高度平衡的二叉搜索树。
//
// 示例 2:
//
// 输入: head = []
// 输出: []
//
// 提示:
//
// - head 中的节点数在[0, 2 * 10^4] 范围内
//
// - -10^5 <= Node.val <= 10^5
//
// 【算法思路】
// 单链表无法按 O(1) 时间随机访问中点，若每层用快慢指针寻找中点时间复杂度将退化为 O(n log n)。
// 先线性遍历链表，将所有节点值顺序存入数组 nums（以 O(n) 空间换取 O(1) 随机访问）：
// 1. 随后转化为「有序数组转平衡 BST」问题，定义 dfs(i, j) 处理子区间 [i, j]；
// 2. 若 i > j 返回空，否则取中点 mid = (i + j) >> 1 作为根，递归构建 [i, mid - 1] 与 [mid + 1, j]。
//
// 【图示推演】
// 以 head = [-10, -3, 0, 5, 9] 为例：
// 步骤 1：收集链表值 -> nums = [-10, -3, 0, 5, 9]
// 步骤 2：二分递归建树：
//         [0, 4] mid=2 -> 根 0
//        ╱                 ╲
//   [0, 1] mid=0 -> -10   [3, 4] mid=3 -> 5
//       ╲                       ╲
//     [1, 1] -> -3            [4, 4] -> 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，链表转数组 O(n)，分治建树每个元素访问一次 O(n)；空间复杂度：O(n)，数组 nums 占用 O(n) 空间，递归栈 O(log n)。
// ============================================================================

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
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

function sortedListToBST(head: ListNode | null): TreeNode | null {
    const nums: number[] = [];
    // 遍历链表转存为数组以支持随机下标访问
    for (; head; head = head.next) {
        nums.push(head.val);
    }
    const dfs = (i: number, j: number): TreeNode | null => {
        // 递归终止条件：左界超过右界
        if (i > j) {
            return null;
        }
        // 取中点建根并递归构造左右子树
        const mid = (i + j) >> 1;
        const left = dfs(i, mid - 1);
        const right = dfs(mid + 1, j);
        return new TreeNode(nums[mid], left, right);
    };
    return dfs(0, nums.length - 1);
}
