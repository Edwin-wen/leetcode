// ============================================================================
// 2526. 找到数据流中的连续整数 - 方法一：连续计数器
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
