// ============================================================================
// 2622. 有时间限制的缓存 - 方法一：哈希表
// 【算法思路】
// 使用私有 Map #cache 存储键值对，值为二元组 [value, expire]，其中 expire = Date.now() + duration 为绝对过期时间戳。
// set 时先检查该键是否已存在且未过期以决定返回值，再覆写新的值与过期时间；
// get 与 count 采用惰性过期检查：通过 #isExpired 比较过期时间戳与当前时刻 Date.now()，过滤掉已过期的条目。
// 【图示推演】
// t=0:   set(1, 42, 100) -> 键 1 不存在，写入 [42, 100]，返回 false
// t=50:  get(1)          -> 100 >= 50 未过期，返回 42
// t=50:  count()         -> 过滤未过期键，返回 1
// t=150: get(1)          -> 100 < 150 已过期，返回 -1
// 【复杂度分析】
// 时间复杂度：set 和 get 为 O(1)，count 为 O(n)，其中 n 为缓存中累计写入的键数量。
// 空间复杂度：O(n)，哈希表存储所有写入的键值对。
// ============================================================================

class TimeLimitedCache {
    // 用私有 Map 存储 key -> [value, 过期时间戳]
    #cache: Map<number, [value: number, expire: number]> = new Map();

    set(key: number, value: number, duration: number): boolean {
        // 记录写入前该键是否已存在且尚未过期
        const isExist = this.#cache.has(key) && !this.#isExpired(key);
        this.#cache.set(key, [value, Date.now() + duration]);
        return isExist;
    }

    get(key: number): number {
        if (this.#isExpired(key)) return -1;
        const res = this.#cache.get(key)?.[0] ?? -1;
        return res;
    }

    count(): number {
        // 过滤出所有未过期的键并统计数量
        const xs = Array.from(this.#cache).filter(([key]) => !this.#isExpired(key));
        return xs.length;
    }

    // 惰性判断指定键是否已超过过期时间戳
    #isExpired = (key: number) =>
        this.#cache.has(key) &&
        (this.#cache.get(key)?.[1] ?? Number.NEGATIVE_INFINITY) < Date.now();
}

/**
 * Your TimeLimitedCache object will be instantiated and called as such:
 * var obj = new TimeLimitedCache()
 * obj.set(1, 42, 1000); // false
 * obj.get(1) // 42
 * obj.count() // 1
 */
