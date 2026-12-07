// ============================================================================
// 21. 合并两个有序链表 - 方法二：迭代
//
// 【题目描述】
// 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：l1 = [1,2,4], l2 = [1,3,4]
// 输出：[1,1,2,3,4,4]
//
// 示例 2：
//
// 输入：l1 = [], l2 = []
// 输出：[]
//
// 示例 3：
//
// 输入：l1 = [], l2 = [0]
// 输出：[0]
//
// 提示：
//
// - 两个链表的节点数目范围是 [0, 50]
//
// - -100
//
// - l1 和 l2 均按 非递减顺序 排列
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
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function mergeTwoLists(list1: ListNode | null, list2: ListNode | null): ListNode | null {
    // 设立虚拟头节点，cur 指针维护已合并部分的末尾
    const dummy = new ListNode(0);
    let cur = dummy;
    // 双指针同步扫描两条有序链表
    while (list1 != null && list2 != null) {
        // 比较当前头节点，将较小节点连入结果链表
        if (list1.val < list2.val) {
            cur.next = list1;
            list1 = list1.next;
        } else {
            cur.next = list2;
            list2 = list2.next;
        }
        cur = cur.next;
    }
    // 将剩余的有序尾部整体直接拼接
    cur.next = list1 || list2;
    return dummy.next;
}
