// clang-format off
// ============================================================================
// 2807. 在链表中插入最大公约数 - 方法一：模拟
//
// 【题目描述】
// 给你一个链表的头 head ，每个结点包含一个整数值。
//
// 在相邻结点之间，请你插入一个新的结点，结点值为这两个相邻结点值的 最大公约数 。
//
// 请你返回插入之后的链表。
//
// 两个数的 最大公约数 是可以被两个数字整除的最大正整数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [18,6,10,3]
// 输出：[18,6,6,2,10,1,3]
// 解释：第一幅图是一开始的链表，第二幅图是插入新结点后的图（蓝色结点为新插入结点）。
// - 18 和 6 的最大公约数为 6 ，插入第一和第二个结点之间。
// - 6 和 10 的最大公约数为 2 ，插入第二和第三个结点之间。
// - 10 和 3 的最大公约数为 1 ，插入第三和第四个结点之间。
// 所有相邻结点之间都插入完毕，返回链表。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [7]
// 输出：[7]
// 解释：第一幅图是一开始的链表，第二幅图是插入新结点后的图（蓝色结点为新插入结点）。
// 没有相邻结点，所以返回初始链表。
//
// 提示：
//
// - 链表中结点数目在 [1, 5000] 之间。
//
// - 1 <= Node.val <= 1000
//
// 【算法思路】
// 使用双指针 pre 和 cur 分别指向当前相邻的两个节点（初始 pre = head, cur = head.next）。
// 循环当 cur 非空时，计算 gcd(pre.val, cur.val) 得到 x，创建新节点 ListNode(x, cur) 并令 pre.next 指向它。
// 随后将 pre 移动到原 cur，cur 移动到 cur.next，继续处理下一对相邻节点直到链表末尾。
//
// 【图示推演】
// head = 18 -> 6 -> 10 -> 3
// pre=18, cur=6 : gcd(18,6)=6 -> 18 -> [6] -> 6 -> 10 -> 3
// pre=6,  cur=10: gcd(6,10)=2 -> 18 -> 6 -> 6 -> [2] -> 10 -> 3
// pre=10, cur=3 : gcd(10,3)=1 -> 18 -> 6 -> 6 -> 2 -> 10 -> [1] -> 3
//
// 【复杂度分析】
// 时间复杂度 O(n log M)，空间复杂度 O(1)（不计新建节点与递归栈），其中 n 为链表长度，M 为节点最大值。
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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        for (ListNode pre = head, cur = head.next; cur != null; cur = cur.next) {
            // 计算相邻两节点值的最大公约数
            int x = gcd(pre.val, cur.val);
            // 在 pre 与 cur 之间插入新节点
            pre.next = new ListNode(x, cur);
            // 将 pre 推进至原 cur 节点，准备处理下一对
            pre = cur;
        }
        return head;
    }

    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}