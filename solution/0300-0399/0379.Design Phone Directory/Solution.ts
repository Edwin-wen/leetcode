// ============================================================================
// 379. 电话目录管理系统 - 方法一：哈希集合维护可用号码池
//
// 【算法思路】
// 电话目录共有 0 到 maxNumbers - 1 这 maxNumbers 个号码，需要支持 O(1) 的分配 get、查询 check 与回收 release。
// 使用哈希集合 available 维护当前所有尚未分配的空闲号码，初始化时将 0 .. maxNumbers - 1 全部放入集合：
//   - get()：若 available 为空则返回 -1；否则从集合中任取并移除一个元素返回；
//   - check(number)：直接判断 number 是否存在于 available 中；
//   - release(number)：将 number 重新插入 available（若本就空闲，集合自动去重无副作用）。
//
// 【图示推演】
// 示例 maxNumbers = 3，初始 available = {0, 1, 2}：
//   get() -> 取出 0，available = {1, 2}
//   get() -> 取出 1，available = {2}
//   check(2) -> 2 在集合中 -> true
//   get() -> 取出 2，available = {}；此时若再 get() 返回 -1
//   release(2) -> available = {2} -> check(2) 返回 true。
//
// 【复杂度分析】
// 时间复杂度：初始化 O(maxNumbers)，get、check、release 均为均摊 O(1)；空间复杂度：O(maxNumbers)。
// ============================================================================

class PhoneDirectory {
    private available: Set<number> = new Set();

    constructor(maxNumbers: number) {
        for (let i = 0; i < maxNumbers; ++i) {
            // 构造阶段将 0 到 maxNumbers-1 全部加入可用 Set
            this.available.add(i);
        }
    }

    get(): number {
        // 解构迭代器获取集合首个可用号码，空集合时返回 -1
        const [x] = this.available;
        if (x === undefined) {
            return -1;
        }
        this.available.delete(x);
        return x;
    }

    check(number: number): boolean {
        // 查询号码是否在可用集合中
        return this.available.has(number);
    }

    release(number: number): void {
        // 释放并回收号码到可用集合
        this.available.add(number);
    }
}

/**
 * Your PhoneDirectory object will be instantiated and called as such:
 * var obj = new PhoneDirectory(maxNumbers)
 * var param_1 = obj.get()
 * var param_2 = obj.check(number)
 * obj.release(number)
 */
