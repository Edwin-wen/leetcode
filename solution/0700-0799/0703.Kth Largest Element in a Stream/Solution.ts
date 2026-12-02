// ============================================================================
// 703. 数据流中的第 K 大元素 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 要动态追踪数据流中第 k 大的元素，只需实时保留迄今为止出现过的「最大的 k 个元素」，更小的历史元素绝不可能再次成为第 k 大，可以直接丢弃。
// 使用一个大小上限为 k 的小根堆 minQ 来保存这最大的 k 个数：堆顶恰好是这 k 个数中最小的一个，即全数据流的第 k 大元素。
// 初始化时依次将 nums 中所有元素调用 add 加入小根堆；每次 add(val) 时先将 val 入堆，若堆大小超过 k 则立即弹出堆顶最小值，随后直接返回堆顶即可。
//
// 【图示推演】
// 示例：k = 3, nums = [4, 5, 8, 2]
// 初始化依次 add：
//   +4 -> [4]; +5 -> [4,5]; +8 -> [4,5,8]; +2 -> [2,4,5,8] 超 3 弹 2 -> 堆 [4,5,8]
// 后续调用：
//   add(3)  -> [3,4,5,8] 弹 3 -> 堆 [4,5,8] -> 堆顶 4
//   add(5)  -> [4,5,5,8] 弹 4 -> 堆 [5,5,8] -> 堆顶 5
//   add(10) -> [5,5,8,10] 弹 5 -> 堆 [5,8,10] -> 堆顶 5
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n log k)，单次 add 操作 O(log k)，其中 n 为初始数组 nums 长度。
// - 空间复杂度：O(k)，小根堆中最多同时维护 k + 1 个元素。
// ============================================================================

class KthLargest {
    #k: number = 0;
    #minQ = new MinPriorityQueue<number>();

    constructor(k: number, nums: number[]) {
        this.#k = k;
        // 初始化时把 nums 中的数字逐个加入小根堆
        for (const x of nums) {
            this.add(x);
        }
    }

    add(val: number): number {
        // 将新元素放入小根堆
        this.#minQ.enqueue(val);
        // 若数量大于 k 则弹出最小元素，保证堆顶为第 k 大
        if (this.#minQ.size() > this.#k) {
            this.#minQ.dequeue();
        }
        // 返回当前小根堆堆顶
        return this.#minQ.front();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * var obj = new KthLargest(k, nums)
 * var param_1 = obj.add(val)
 */
