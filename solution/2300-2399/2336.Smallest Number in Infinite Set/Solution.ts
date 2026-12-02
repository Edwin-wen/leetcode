// ============================================================================
// 2336. 无限集中的最小数字 - 方法一：有序集合模拟
// 【算法思路】
// 题目中最多调用 1000 次 popSmallest 与 addBack，且 addBack 的数值不超过 1000，因此实际涉及的正整数仅在 [1, 1000] 范围内。
// 初始化时将 1..1000 全部插入有序集合 s（如 C++ set / Java TreeSet / Rust BTreeSet / Python SortedSet）。
// popSmallest 直接取出并删除有序集合的最小元素；addBack 直接将 num 插入集合（集合自带去重）。
// 【图示推演】
// 初始 s = {1, 2, 3, ..., 1000}
// addBack(2) -> 2 已在 s 中，无变化
// popSmallest() x3 -> 依次弹出 1, 2, 3 -> s = {4, 5, ..., 1000}
// addBack(1) -> s = {1, 4, 5, ..., 1000} -> popSmallest() 返回 1
// 【复杂度分析】
// 时间复杂度：初始化 O(M log M)，单次 popSmallest / addBack 为 O(log M)，M = 1000。
// 空间复杂度：O(M)，有序集合最多存储 M 个元素。
//
// 【语言实现说明】
// 使用小根堆 MinPriorityQueue 维护最小值，并辅以哈希集合 Set 实现 O(1) 判重。
// ============================================================================

class SmallestInfiniteSet {
    private pq = new MinPriorityQueue<number>();
    private s = new Set<number>();

    constructor() {
        // 初始化将 1..1000 同步加入小根堆与哈希集合
        for (let i = 1; i <= 1000; i++) {
            this.pq.enqueue(i);
            this.s.add(i);
        }
    }

    popSmallest(): number {
        // 从小根堆弹出最小值并同步从哈希集合删除
        const x = this.pq.dequeue();
        this.s.delete(x);
        return x;
    }

    addBack(num: number): void {
        // 仅当 num 不在集合中时才重新入堆并标记
        if (!this.s.has(num)) {
            this.pq.enqueue(num);
            this.s.add(num);
        }
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * var obj = new SmallestInfiniteSet()
 * var param_1 = obj.popSmallest()
 * obj.addBack(num)
 */
