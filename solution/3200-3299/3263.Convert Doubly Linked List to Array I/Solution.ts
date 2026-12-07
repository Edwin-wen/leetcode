// ============================================================================
// 3263. 将双链表转换为数组 I - 方法一：直接遍历
// 【算法思路】
// 题目已给出双向链表的头节点 head，只需沿 next 指针从头到尾顺序遍历链表，无需使用 prev 指针。
// 每次将当前节点的值追加到结果数组 ans 中，直至指针为空后返回 ans。
// 【图示推演】
// 以 head = 1 <-> 2 <-> 3 <-> 4 为例：
// head=1 -> ans=[1] -> head=2 -> ans=[1,2]
// head=3 -> ans=[1,2,3] -> head=4 -> ans=[1,2,3,4]
// head=null -> 循环结束，返回 [1, 2, 3, 4]。
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计返回数组），其中 n 为链表长度。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     prev: _Node | null
 *     next: _Node | null
 *
 *     constructor(val?: number, prev? : _Node, next? : _Node) {
 *         this.val = (val===undefined ? 0 : val);
 *         this.prev = (prev===undefined ? null : prev);
 *         this.next = (next===undefined ? null : next);
 *     }
 * }
 */

function toArray(head: _Node | null): number[] {
    // 创建结果数组保存节点值
    const ans: number[] = [];
    // 沿 next 指针从头到尾遍历链表
    for (; head; head = head.next) {
        // 追加当前节点值到结果数组
        ans.push(head.val);
    }
    return ans;
}
