// ============================================================================
// 206. 反转链表 - 方法一：迭代（头插法 / 双指针反转）
//
// 【算法思路】
// 顺序遍历原链表的每个节点，通过修改 next 指针方向实现原地反转。
// 头插法引入虚拟头节点 dummy，每次取出当前节点 curr（先暂存 next = curr.next 防断链），将 curr 插入 dummy 之后（curr.next = dummy.next; dummy.next = curr）。
// 等价地，也可省略 dummy 直接维护前驱指针 pre，将 curr.next 指向 pre 并整体右移。
//
// 【图示推演】
// 例：1 -> 2 -> 3 -> null（头插法）
//   初始：dummy -> null, curr = 1
//   处理 1：dummy -> 1 -> null, curr = 2
//   处理 2：dummy -> 2 -> 1 -> null, curr = 3
//   处理 3：dummy -> 3 -> 2 -> 1 -> null, curr = null
//   返回 dummy.next 即为 3 -> 2 -> 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问并改指针一次。
// 空间复杂度：O(1)，只使用常数个辅助指针。
// ============================================================================

/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
/**
 * @param {ListNode} head
 * @return {ListNode}
 */
var reverseList = function (head) {
    // 初始化哑结点用于依次头插原链表节点
    let dummy = new ListNode();
    let curr = head;
    while (curr) {
        // 暂存 next 后再改变 curr.next 的指向
        let next = curr.next;
        // 将当前节点插入 dummy 后面，实现逆序
        curr.next = dummy.next;
        dummy.next = curr;
        curr = next;
    }
    return dummy.next;
};
