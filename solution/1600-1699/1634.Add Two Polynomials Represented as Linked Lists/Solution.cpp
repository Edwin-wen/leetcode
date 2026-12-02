// clang-format off
// ============================================================================
// 1634. 求两个多项式链表的和 - 方法一：遍历链表
// 【算法思路】
// 两个多项式链表均按指数 power 严格降幂排列，可类比合并两个有序链表，用双指针同步扫描 poly1 和 poly2。
// 使用哑结点 dummy 和尾指针 curr 串接结果：若两项指数不同，将指数较大者直接接到 curr 后并前移对应指针；若指数相等，将系数相加，仅当和不为 0 时创建新节点接入结果。
// 循环结束后，将尚未耗尽的另一条链表剩余部分直接接到 curr 末尾即可。
// 【图示推演】
// poly1: [2,2] -> [4,1] -> [3,0]
// poly2: [3,2] -> [-4,1] -> [-1,0]
// step1: power 2==2, c=2+3=5!=0 -> 接 [5,2]
// step2: power 1==1, c=4-4=0    -> 抵消跳过
// step3: power 0==0, c=3-1=2!=0 -> 接 [2,0]
// 结果:  [5,2] -> [2,0]
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两个链表的节点数。
// 空间复杂度：O(1)（不计返回结果链表所占空间）。
// ============================================================================
// clang-format on

/**
 * Definition for polynomial singly-linked list->
 * struct PolyNode {
 *     int coefficient, power;
 *     PolyNode *next;
 *     PolyNode(): coefficient(0), power(0), next(nullptr) {};
 *     PolyNode(int x, int y): coefficient(x), power(y), next(nullptr) {};
 *     PolyNode(int x, int y, PolyNode* next): coefficient(x), power(y), next(next) {};
 * };
 */

class Solution {
public:
    PolyNode* addPoly(PolyNode* poly1, PolyNode* poly2) {
        // 哑结点统一处理头结点与中间结点的拼接
        PolyNode* dummy = new PolyNode();
        PolyNode* curr = dummy;
        while (poly1 && poly2) {
            // poly1 当前项指数更大，直接接入结果链表
            if (poly1->power > poly2->power) {
                curr->next = poly1;
                poly1 = poly1->next;
                curr = curr->next;
            // poly2 当前项指数更大，直接接入结果链表
            } else if (poly1->power < poly2->power) {
                curr->next = poly2;
                poly2 = poly2->next;
                curr = curr->next;
            } else {
                // 指数相同时合并系数，仅保留非零项
                int c = poly1->coefficient + poly2->coefficient;
                if (c != 0) {
                    curr->next = new PolyNode(c, poly1->power);
                    curr = curr->next;
                }
                poly1 = poly1->next;
                poly2 = poly2->next;
            }
        }
        // 拼接尚未遍历完的剩余多项式链表
        if (!poly1) {
            curr->next = poly2;
        }
        if (!poly2) {
            curr->next = poly1;
        }
        return dummy->next;
    }
};