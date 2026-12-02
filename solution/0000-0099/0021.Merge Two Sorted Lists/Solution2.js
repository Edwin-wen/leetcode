// ============================================================================
// 21. 合并两个有序链表 - 方法二：迭代
//
// 【算法思路】
// 使用虚拟头节点 dummy 钉住结果链表起点，并用尾指针 curr 维护当前已合并部分的末尾。
// 当两条链表均非空时，比较两链表当前头节点的值，将较小节点接到 curr 之后并前移对应链表指针与 curr。
// 循环结束后至多还有一条链表非空，直接将其整段接到 curr->next，返回 dummy->next 即可。
//
// 【图示推演】
// dummy -> null (curr = dummy) | l1: [1,2,4], l2: [1,3,4]
//   step1: 1 <= 1, 接 l1(1), dummy -> 1,          l1=[2,4], l2=[1,3,4]
//   step2: 2 >  1, 接 l2(1), dummy -> 1 -> 1,     l1=[2,4], l2=[3,4]
//   step3: 2 <= 3, 接 l1(2), dummy -> 1 -> 1 -> 2, l1=[4],  l2=[3,4]
//   ... 某条耗尽后拼接剩余尾部 -> 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两链表长度，每个节点恰好访问一次。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
/**
 * @param {ListNode} list1
 * @param {ListNode} list2
 * @return {ListNode}
 */
var mergeTwoLists = function (list1, list2) {
    // 建立虚拟头节点 dummy，用 curr 追踪合并链表尾端
    const dummy = new ListNode();
    let curr = dummy;
    // 循环比较两链表当前节点，直至其中一条为空
    while (list1 && list2) {
        // 把值较小的节点挂到 curr.next 并后移该链表指针
        if (list1.val <= list2.val) {
            curr.next = list1;
            list1 = list1.next;
        } else {
            curr.next = list2;
            list2 = list2.next;
        }
        curr = curr.next;
    }
    // 循环结束后直接拼接剩余非空链表
    curr.next = list1 || list2;
    return dummy.next;
};
