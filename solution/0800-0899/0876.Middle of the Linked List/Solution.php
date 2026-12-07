// ============================================================================
// 876. 链表的中间结点 - 方法一：快慢指针
//
// 【题目描述】
// 给你单链表的头结点 head ，请你找出并返回链表的中间结点。
//
// 如果有两个中间结点，则返回第二个中间结点。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[3,4,5]
// 解释：链表只有一个中间结点，值为 3 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5,6]
// 输出：[4,5,6]
// 解释：该链表有两个中间结点，值分别为 3 和 4 ，返回第二个结点。
//
// 提示：
//
// - 链表的结点数范围是 [1, 100]
//
// - 1 <= Node.val <= 100
//
// 【算法思路】
// 定义快慢指针 fast 和 slow，初始均指向链表头结点 head。
// 每轮循环中，快指针 fast 前进两步，慢指针 slow 前进一步；当 fast 为空或 fast.next 为空时循环终止。
// 由于快指针速度是慢指针的两倍，当快指针到达链表末尾时，慢指针恰好停在中间结点（偶数长度时恰好停在第二个中间结点）。
//
// 【图示推演】
// 示例（偶数长度）：1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
// 初始：slow=1, fast=1
// 第1步：slow=2, fast=3
// 第2步：slow=3, fast=5
// 第3步：slow=4, fast=null（循环结束）
// 返回 slow = 节点 4（第二个中间结点）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为链表长度，只需遍历一次链表。
// - 空间复杂度：O(1)，仅使用两个指针变量。
//
// 【语言实现说明】
// 本 PHP 实现采用两次遍历计数法：先遍历统计链表总长度 count，再从头结点前进 floor(count / 2) 步定位中间结点。
// ============================================================================

/**
 * Definition for a singly-linked list.
 * class ListNode {
 *     public $val = 0;
 *     public $next = null;
 *     function __construct($val = 0, $next = null) {
 *         $this->val = $val;
 *         $this->next = $next;
 *     }
 * }
 */
class Solution {
    /**
     * @param ListNode $head
     * @return ListNode
     */
    function middleNode($head) {
        $count = 0;
        $tmpHead = $head;
        // 第一遍遍历链表，统计节点总数 count
        while ($tmpHead != null) {
            $tmpHead = $tmpHead->next;
            $count++;
        }
        // 计算需要保留的后半段长度，使头指针前进 floor(count / 2) 步
        $len = $count - floor($count / 2);
        // 第二遍遍历将 head 移动到中间结点位置
        while ($count != $len) {
            $head = $head->next;
            $count--;
        }
        return $head;
    }
}
