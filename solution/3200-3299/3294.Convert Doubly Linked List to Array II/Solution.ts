// ============================================================================
// 3294. 将双链表转换为数组 II - 方法一：遍历链表
// 【算法思路】
// 题目给出的是双向链表中的任意一个节点，因此无法直接确定表头位置。
// 先沿着 prev 指针不断向前移动直到前驱为空（即到达链表头节点），再从头节点沿着 next 指针向后遍历，依次收集节点值到结果数组中。
// 【图示推演】
// 1 <-> 2 <-> 3 <-> 4 <-> 5, 给定 node = 5
// 步骤1 (沿 prev 回溯): 5 -> 4 -> 3 -> 2 -> 1 (到达头节点)
// 步骤2 (沿 next 收集): 1 -> 2 -> 3 -> 4 -> 5
// 输出数组: [1, 2, 3, 4, 5]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为双向链表的节点数，最多向前和向后各遍历一次。
// 空间复杂度：O(1)，除返回结果数组外仅使用常数额外空间。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     prev: _Node | null
 *     next: _Node | null
 *
 *     constructor(val?: number, prev? : _Node, next? : _Node) {
 *         this.val = (val===undefined ? 0 : val);
 *         this.prev = (prev===undefined ? null : prev);
 *         this.next = (next===undefined ? null : next);
 *     }
 * }
 */

function toArray(node: _Node | null): number[] {
    // 沿 prev 指针回溯至链表头节点
    while (node && node.prev) {
        node = node.prev;
    }
    const ans: number[] = [];
    // 从头节点沿 next 指针顺序遍历
    for (; node; node = node.next) {
        // 将节点值依次加入结果数组
        ans.push(node.val);
    }
    return ans;
}
