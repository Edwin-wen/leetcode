// ============================================================================
// 2074. 反转偶数长度组的节点 - 方法一：模拟 + 链表局部反转
// 【算法思路】
// 先遍历一遍链表统计总结点数 n，随后使用哑结点 dummy 和前驱指针 prev 按自然数序列 l = 1, 2, 3, ... 依次处理完整组。
// 当 (1 + l) * l / 2 <= n 时当前组长度为 l，若 l 为偶数则调用 reverse(prev.next, l) 原地反转该组并接回后续节点；
// 然后 prev 向后移动 l 步指向下一组的前驱。最后计算剩余不足一组的节点数 left = n - l*(l-1)/2，若 left 为正偶数则再反转最后一组。
// 【图示推演】
// 示例: head = [5, 2, 6, 3, 9, 1, 7, 3, 8, 4], n = 10
// l=1 (奇): [5] 保持不变 -> prev 移至 5
// l=2 (偶): [2, 6] 反转为 [6, 2] -> 链表 [5, 6, 2, ...], prev 移至 2
// l=3 (奇): [3, 9, 1] 保持不变 -> prev 移至 1
// l=4 (偶): [7, 3, 8, 4] 反转为 [4, 8, 3, 7] -> 最终 [5, 6, 2, 3, 9, 1, 4, 8, 3, 7]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表节点数，每个节点至多被访问常数次。
// 空间复杂度：O(1)，仅使用常数额外指针变量。
//
// 【语言实现说明】
// 将链表节点值提取到数组 nums 中按组反转偶数长度子数组，再写回原链表节点，空间复杂度为 O(n)。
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

function reverseEvenLengthGroups(head: ListNode | null): ListNode | null {
    let nums = [];
    let cur = head;
    // 遍历链表将所有节点值提取到数组 nums 中
    while (cur) {
        nums.push(cur.val);
        cur = cur.next;
    }

    const n = nums.length;
    for (let i = 0, k = 1; i < n; i += k, k++) {
        // 取当前组实际长度 k = min(n - i, k)，若为偶数则反转该段子数组
        k = Math.min(n - i, k);
        if (!(k & 1)) {
            let tmp = nums.splice(i, k);
            tmp.reverse();
            nums.splice(i, 0, ...tmp);
        }
    }

    cur = head;
    // 将反转后的数组值按顺序写回原链表各节点
    for (let num of nums) {
        cur.val = num;
        cur = cur.next;
    }
    return head;
}
