// ============================================================================
// 2526. 找到数据流中的连续整数 - 方法一：连续计数器
// 【题目描述】
// 给你一个整数数据流，请你实现一个数据结构，检查数据流中最后 k 个整数是否 等于 给定值 value 。
//
// 请你实现 DataStream 类：
//
// - DataStream(int value, int k) 用两个整数 value 和 k 初始化一个空的整数数据流。
//
// - boolean consec(int num) 将 num 添加到整数数据流。如果后 k 个整数都等于 value ，返回 true ，否则返回 false 。如果少于 k 个整数，条件不满足，所以也返回 false 。
//
// 示例 1：
//
// 输入：
// ["DataStream", "consec", "consec", "consec", "consec"]
// [[4, 3], [4], [4], [4], [3]]
// 输出：
// [null, false, false, true, false]
//
// 解释：
// DataStream dataStream = new DataStream(4, 3); // value = 4, k = 3
// dataStream.consec(4); // 数据流中只有 1 个整数，所以返回 False 。
// dataStream.consec(4); // 数据流中只有 2 个整数
//  // 由于 2 小于 k ，返回 False 。
// dataStream.consec(4); // 数据流最后 3 个整数都等于 value， 所以返回 True 。
// dataStream.consec(3); // 最后 k 个整数分别是 [4,4,3] 。
//  // 由于 3 不等于 value ，返回 False 。
//
// 提示：
//
// - 1 <= value, num <= 10^9
//
// - 1 <= k <= 10^5
//
// - 至多调用 consec 次数为 10^5 次。
//
// 【算法思路】
// 无需保存整个数据流的历史元素，只需维护一个计数器 cnt，记录当前数据流末尾连续等于 value 的元素个数。
// 每次调用 consec(num) 时：若 num == value 则 cnt 加 1，否则将 cnt 清零；最后返回 cnt >= k 即可。
// 【图示推演】
// 以 DataStream(value=4, k=3) 为例：
//   consec(4) -> cnt=1 < 3  -> false
//   consec(4) -> cnt=2 < 3  -> false
//   consec(4) -> cnt=3 >= 3 -> true
//   consec(3) -> cnt=0 < 3  -> false。
// 【复杂度分析】
// 时间复杂度：每次操作 O(1)；空间复杂度：O(1)。
// ============================================================================

class DataStream {
    private val: number;
    private k: number;
    private cnt: number;

    constructor(value: number, k: number) {
        // 初始化目标值、阈值 k 与连续计数器 cnt
        this.val = value;
        this.k = k;
        this.cnt = 0;
    }

    consec(num: number): boolean {
        // 若当前值等于 val 则连续计数加 1，否则清零
        this.cnt = this.val === num ? this.cnt + 1 : 0;
        // 判断末尾连续等于 val 的个数是否达到 k
        return this.cnt >= this.k;
    }
}

/**
 * Your DataStream object will be instantiated and called as such:
 * var obj = new DataStream(value, k)
 * var param_1 = obj.consec(num)
 */
