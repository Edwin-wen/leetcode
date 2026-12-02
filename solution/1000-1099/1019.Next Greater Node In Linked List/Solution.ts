// ============================================================================
// 1019. 链表中的下一个更大节点 - 方法一：单调栈
//
// 【算法思路】
// 单向链表只能顺序向后访问，先遍历链表将所有节点值存入动态数组 nums，将问题转化为求数组中每个元素右侧第一个严格更大的元素。
// 从右向左遍历数组 nums，维护一个从栈底到栈顶严格单调递减的栈 stk。
// 对于当前元素 nums[i]，不断弹出栈顶所有小于等于 nums[i] 的元素；弹出后若栈非空，栈顶即为右侧第一个严格大于 nums[i] 的值，否则答案为 0，最后将 nums[i] 入栈。
//
// 【图示推演】
// 以 head = [2, 7, 4, 3, 5] 为例，nums = [2, 7, 4, 3, 5]：
// i=4 (5): 栈空 -> ans[4]=0, stk=[5]
// i=3 (3): 栈顶 5 > 3 -> ans[3]=5, stk=[5, 3]
// i=2 (4): 弹出 3 (<=4), 栈顶 5 > 4 -> ans[2]=5, stk=[5, 4]
// i=1 (7): 弹出 4, 5 (<=7), 栈空 -> ans[1]=0, stk=[7]
// i=0 (2): 栈顶 7 > 2 -> ans[0]=7, stk=[7, 2]
// 最终返回 [7, 0, 5, 5, 0]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈和出栈各一次。
// 空间复杂度：O(n)，用于存储链表节点值数组和单调栈。
// ============================================================================

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function nextLargerNodes(head: ListNode | null): number[] {
    const nums: number[] = [];
    // 把链表节点值依次写入数组 nums
    while (head) {
        nums.push(head.val);
        head = head.next;
    }
    const stk: number[] = [];
    const n = nums.length;
    const ans: number[] = Array(n).fill(0);
    // 从右往左扫描，用单调栈求解右侧第一个更大值
    for (let i = n - 1; ~i; --i) {
        // 弹出所有小于等于 nums[i] 的元素以维持单调递减
        while (stk.length && stk.at(-1)! <= nums[i]) {
            stk.pop();
        }
        // 栈顶即为答案，随后将当前值压入栈
        ans[i] = stk.length ? stk.at(-1)! : 0;
        stk.push(nums[i]);
    }
    return ans;
}
