// ============================================================================
// 2. 两数相加 - 方法一：模拟
//
// 【算法思路】
// 链表按逆序存放各位数字（表头为最低位），正好与小学竖式加法从低位到高位的计算顺序一致。
// 使用哑节点 dummy 简化结果链表的头插处理，并维护进位变量 carry。只要 l1、l2 尚未走完或仍有进位 carry，就取出两链当前位（为空则按 0 处理）与 carry 相加。
// 和的个位 s % 10 写入新节点并挂到结果链表尾部，新进位 s / 10 传给下一位，直至两条链表与进位均处理完毕。
//
// 【图示推演】
// 示例：l1 = [2 -> 4 -> 3], l2 = [5 -> 6 -> 4] (表示 342 + 465)
// step 1: 2 + 5 + 0 = 7  -> 节点 7, carry = 0
// step 2: 4 + 6 + 0 = 10 -> 节点 0, carry = 1
// step 3: 3 + 4 + 1 = 8  -> 节点 8, carry = 0
// 结果：dummy -> 7 -> 0 -> 8 (即 807)
//
// 【复杂度分析】
// - 时间复杂度：O(max(m, n))，m 和 n 分别为两链表的长度，需遍历至多 max(m, n) + 1 步。
// - 空间复杂度：O(1)，除返回值链表外仅使用常数级额外变量。
//
// 【语言实现说明】
// 循环条件仅判断链表非空，最后若 carry > 0 再在循环外补接一个进位节点。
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
     * @param ListNode $l1
     * @param ListNode $l2
     * @return ListNode
     */
    function addTwoNumbers($l1, $l2) {
        // 创建哑节点简化结果链表拼接
        $dummy = new ListNode(0);
        $current = $dummy;
        $carry = 0;

        // 同步遍历两链表直至两者均为空
        while ($l1 !== null || $l2 !== null) {
            $x = $l1 !== null ? $l1->val : 0;
            $y = $l2 !== null ? $l2->val : 0;

            $sum = $x + $y + $carry;
            // 整数取整更新进位，余数写入新节点
            $carry = (int) ($sum / 10);
            $current->next = new ListNode($sum % 10);
            $current = $current->next;

            if ($l1 !== null) {
                $l1 = $l1->next;
            }

            if ($l2 !== null) {
                $l2 = $l2->next;
            }
        }

        // 两条链表都遍历完后若仍有进位，需追加最高位节点
        if ($carry > 0) {
            $current->next = new ListNode($carry);
        }

        return $dummy->next;
    }
}
