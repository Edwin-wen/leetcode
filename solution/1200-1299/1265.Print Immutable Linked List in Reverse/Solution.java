// clang-format off
// ============================================================================
// 1265. 逆序打印不可变链表 - 方法一：递归
//
// 【题目描述】
// 给您一个不可变的链表，使用下列接口逆序打印每个节点的值：
//
// - ImmutableListNode: 描述不可变链表的接口，链表的头节点已给出。
//
// 您需要使用以下函数来访问此链表（您 不能 直接访问 ImmutableListNode）：
//
// - ImmutableListNode.printValue()：打印当前节点的值。
//
// - ImmutableListNode.getNext()：返回下一个节点。
//
// 输入只用来内部初始化链表。您不可以通过修改链表解决问题。也就是说，您只能通过上述 API 来操作链表。
//
// 示例 1：
//
// 输入：head = [1,2,3,4]
// 输出：[4,3,2,1]
//
// 示例 2：
//
// 输入：head = [0,-4,-1,3,-5]
// 输出：[-5,3,-1,-4,0]
//
// 示例 3：
//
// 输入：head = [-2,0,6,4,4,-6]
// 输出：[-6,4,4,6,0,-2]
//
// 提示：
//
// - 链表的长度在 [1, 1000] 之间。
//
// - 每个节点的值在 [-1000, 1000] 之间。
//
// 进阶：
//
// 您是否可以：
//
// - 使用常数级空间复杂度解决问题？
//
// - 使用线性级时间复杂度和低于线性级空间复杂度解决问题？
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
 * interface ImmutableListNode {
 *     public void printValue(); // print the value of this node.
 *     public ImmutableListNode getNext(); // return the next node.
 * };
 */

class Solution {
    public void printLinkedListInReverse(ImmutableListNode head) {
        // 判空作为递归终止条件
        if (head != null) {
            // 先递归打印后继节点
            printLinkedListInReverse(head.getNext());
            // 回溯时打印当前节点，达成逆序打印
            head.printValue();
        }
    }
}