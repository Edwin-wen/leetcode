// clang-format off
// ============================================================================
// 445. 两数相加 II - 方法二：栈 + 头插法
//
// 【题目描述】
// 给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
//
// 你可以假设除了数字 0 之外，这两个数字都不会以零开头。
//
// 示例1：
//
// [图示见题面]
//
// 输入：l1 = [7,2,4,3], l2 = [5,6,4]
// 输出：[7,8,0,7]
//
// 示例2：
//
// 输入：l1 = [2,4,3], l2 = [5,6,4]
// 输出：[8,0,7]
//
// 示例3：
//
// 输入：l1 = [0], l2 = [0]
// 输出：[0]
//
// 提示：
//
// - 链表的长度范围为 [1, 100]
//
// - 0 <= node.val <= 9
//
// - 输入数据保证链表代表的数字无前导 0
//
// 进阶：如果输入链表不能翻转该如何解决？
//
// 【算法思路】
// 为避免修改原链表结构（题目进阶要求不翻转链表），使用两个栈 s1 与 s2 分别顺序压入链表 l1 与 l2 的所有节点值。
// 弹出栈顶即相当于从数字最低位开始读取，循环将两栈顶值与进位 carry 相加，取 s % 10 构造新节点并头插到虚拟头节点 dummy 之后。
// 由于低位先插、高位后插，头插法自然构造出高位在前的结果链表，循环直到两栈均空且 carry 为 0。
//
// 【图示推演】
// 以 l1 = [7, 2, 4, 3], l2 = [5, 6, 4] 为例：
// 压栈: s1 = [7, 2, 4, 3], s2 = [5, 6, 4]（栈顶为低位）
// 第1步: 3+4+0=7, 头插 7 -> dummy->7
// 第2步: 4+6+0=10, carry=1, 头插 0 -> dummy->0->7
// 第3步: 2+5+1=8, carry=0, 头插 8 -> dummy->8->0->7
// 第4步: 7+0+0=7, carry=0, 头插 7 -> dummy->7->8->0->7
//
// 【复杂度分析】
// 时间复杂度：O(max(m, n))，其中 m 和 n 分别为两链表长度。
// 空间复杂度：O(m + n)，两个栈共存储 m + n 个节点值。
// ============================================================================
// clang-format on

/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        stack<int> s1;
        stack<int> s2;
        // 顺序遍历 l1 和 l2 并压栈，使最低位位于栈顶
        for (; l1; l1 = l1->next) s1.push(l1->val);
        for (; l2; l2 = l2->next) s2.push(l2->val);
        ListNode* dummy = new ListNode();
        int carry = 0;
        // 只要任一栈非空或仍有进位，就继续计算当前位
        while (!s1.empty() || !s2.empty() || carry) {
            int s = carry;
            if (!s1.empty()) {
                s += s1.top();
                s1.pop();
            }
            if (!s2.empty()) {
                s += s2.top();
                s2.pop();
            }
            // ListNode* node = new ListNode(s % 10, dummy->next);
            // dummy->next = node;
            // 使用头插法将当前位新节点插入 dummy 之后，自动维持高位在前
            dummy->next = new ListNode(s % 10, dummy->next);
            carry = s / 10;
        }
        return dummy->next;
    }
};