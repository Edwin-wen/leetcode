// clang-format off
// ============================================================================
// 1265. 逆序打印不可变链表 - 方法一：递归
//
// 【算法思路】
// 链表不可修改且仅提供 getNext() 和 printValue() 接口，无法原地反转指针。
// 利用函数调用栈的后进先出特性：对非空节点 head，先递归处理后继节点 head.getNext()，待所有后续节点打印完毕返回后再调用 head.printValue() 打印当前节点。
// 链表长度不超过 1000，递归深度安全，自然实现从尾到头的逆序打印。
//
// 【图示推演】
// head = 1 -> 2 -> 3 -> 4 -> null
// 递归深入: f(1) -> f(2) -> f(3) -> f(4) -> f(null) 返回
// 回溯打印: print(4) -> print(3) -> print(2) -> print(1)
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点访问并打印一次。
// 空间复杂度：O(n)，为递归调用栈的深度。
// ============================================================================
// clang-format on

/**
 * // This is the ImmutableListNode's API interface.
 * // You should not implement it, or speculate about its implementation.
 * class ImmutableListNode {
 * public:
 *    void printValue(); // print the value of the node.
 *    ImmutableListNode* getNext(); // return the next node.
 * };
 */

class Solution {
public:
    void printLinkedListInReverse(ImmutableListNode* head) {
        // 递归终止条件：到达链表末尾空指针时返回
        if (head) {
            // 先递归打印后续子链表
            printLinkedListInReverse(head->getNext());
            // 回溯阶段打印当前节点值，实现逆序输出
            head->printValue();
        }
    }
};