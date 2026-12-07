// clang-format off
// ============================================================================
// 2. 两数相加 - 方法一：模拟
//
// 【题目描述】
// 给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。
//
// 请你将两个数相加，并以相同形式返回一个表示和的链表。
//
// 你可以假设除了数字 0 之外，这两个数都不会以 0 开头。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：l1 = [2,4,3], l2 = [5,6,4]
// 输出：[7,0,8]
// 解释：342 + 465 = 807.
//
// 示例 2：
//
// 输入：l1 = [0], l2 = [0]
// 输出：[0]
//
// 示例 3：
//
// 输入：l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
// 输出：[8,9,9,9,0,0,0,1]
//
// 提示：
//
// - 每个链表中的节点数在范围 [1, 100] 内
//
// - 0 <= Node.val <= 9
//
// - 题目数据保证列表表示的数字不含前导零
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
// ============================================================================
// clang-format on


/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */

struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    // 建立哑节点 dummy，统一结果链表的拼接逻辑
    struct ListNode* dummy = (struct ListNode*) malloc(sizeof(struct ListNode));
    dummy->val = 0;
    dummy->next = NULL;
    struct ListNode* curr = dummy;
    int carry = 0;

    // 只要任一链表未走完或存在进位，就继续向高位相加
    while (l1 != NULL || l2 != NULL || carry != 0) {
        int sum = carry;
        if (l1 != NULL) {
            sum += l1->val;
            l1 = l1->next;
        }
        if (l2 != NULL) {
            sum += l2->val;
            l2 = l2->next;
        }

        // 拆分当前位之和：商为新进位，余数为当前位数字
        carry = sum / 10;
        int val = sum % 10;

        struct ListNode* newNode = (struct ListNode*) malloc(sizeof(struct ListNode));
        newNode->val = val;
        newNode->next = NULL;
        // 创建新节点并尾插到结果链表
        curr->next = newNode;
        curr = curr->next;
    }

    struct ListNode* result = dummy->next;
    free(dummy);
    return result;
}
