// ============================================================================
// 1290. 二进制链表转整数 - 方法一：一次遍历 + 位运算
// 【算法思路】
// 链表从表头到表尾依次给出二进制数从高位到低位的每一位，且节点数不超过 30（不会超出 32 位有符号整数范围）。
// 初始化十进制结果 ans = 0，遍历链表时每经过一个节点，将 ans 左移一位（等价于乘 2）再按位或上当前节点值 val。
// 遍历完成后 ans 即为对应的十进制整数，无需额外空间存储各位。
// 【图示推演】
// 示例 1：head = [1, 0, 1]，初始 ans = 0
//   节点 1：ans = (0 << 1) | 1 = 1  (二进制 1)
//   节点 0：ans = (1 << 1) | 0 = 2  (二进制 10)
//   节点 1：ans = (2 << 1) | 1 = 5  (二进制 101)
//   遍历结束，返回 5
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度；空间复杂度：O(1)。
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
     * @return Integer
     */
    function getDecimalValue($head) {
        // 初始化十进制累加结果
        $ans = 0;
        while ($head !== null) {
            // 左移一位并按位或入当前节点二进制位
            $ans = ($ans << 1) | $head->val;
            // 指针后移至下一节点
            $head = $head->next;
        }
        return $ans;
    }
}