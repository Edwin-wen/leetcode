// clang-format off
// ============================================================================
// 206. 反转链表 - 方法一：迭代（头插法 / 双指针反转）
//
// 【题目描述】
// 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[5,4,3,2,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2]
// 输出：[2,1]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
//
// 提示：
//
// - 链表中节点的数目范围是 [0, 5000]
//
// - -5000
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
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
// clang-format on

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        // 哑结点 dummy 充当已反转链表的哨兵头
        ListNode dummy = new ListNode();
        ListNode curr = head;
        while (curr != null) {
            // 提前备份 curr.next 避免断链
            ListNode next = curr.next;
            // 头插操作：curr 接在 dummy 后面并指向此前已反转部分
            curr.next = dummy.next;
            dummy.next = curr;
            curr = next;
        }
        return dummy.next;
    }
}