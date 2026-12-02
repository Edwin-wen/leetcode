// ============================================================================
// 237. 删除链表中的节点 - 方法一：节点赋值
//
// 【算法思路】
// 常规删除单链表节点需要知道其前驱节点以修改前驱的 next 指针，但本题只给出待删节点 node 且无法访问头节点 head，同时保证 node 不是尾节点。
// 由于无法修改前驱指针，只能采用「替身覆盖」策略：将后继节点 node.next 的值复制到当前 node 中，然后修改 node.next 指向 node.next.next 从而跳过（摘除）原本的后继节点，等效地从值与结构上删除了原 node。
//
// 【图示推演】
// 以链表 [4 -> 5 -> 1 -> 9]，待删 node = 5 为例：
//   1. 拷贝后继值 node.val = node.next.val(1):  [4 -> (1) -> 1 -> 9]
//   2. 跳过后继 node.next = node.next.next:    [4 -> 1 --------> 9]
//   最终链表变为 [4 -> 1 -> 9]。
//
// 【复杂度分析】
// 时间复杂度：O(1)，仅修改一次值与一次指针。
// 空间复杂度：O(1)，原地操作未使用额外空间。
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
 Do not return anything, modify it in-place instead.
 */
// 由于没有头节点和前驱引用，通过拷贝后继并删除后继的方式等效移除 node
function deleteNode(node: ListNode | null): void {
    // 将后继节点的值写入当前节点
    node.val = node.next.val;
    // 断开原后继节点，直接连接至下下个节点
    node.next = node.next.next;
}
