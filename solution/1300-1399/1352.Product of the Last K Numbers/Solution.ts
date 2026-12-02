// ============================================================================
// 1352. 最后 K 个数的乘积 - 方法一：前缀积
// 【算法思路】
// 维护非零段的前缀积数组 s，初始为 [1]，每次 add(num) 且 num != 0 时追加 s[-1] * num。
// 若 num == 0，则包含该 0 的所有后续窗口乘积均为 0，直接将 s 重置为 [1]；查询 getProduct(k) 时若 len(s) <= k 说明末尾 k 个数含 0 返回 0，否则返回 s[-1] / s[-k-1]。
// 【图示推演】
// add(3) -> s=[1, 3]
// add(0) -> 遇 0 重置 s=[1]
// add(2), add(5), add(4) -> s=[1, 2, 10, 40]
// getProduct(2): 40 / 2 = 20; getProduct(4): len(s)=4 <= 4 -> 0
// 【复杂度分析】
// 时间复杂度：add 和 getProduct 均为 O(1)；空间复杂度：O(n)，其中 n 为 add 调用次数。
// ============================================================================

class ProductOfNumbers {
    s = [1];

    add(num: number): void {
        // 遇到 0 重置前缀积数组
        if (num === 0) {
            this.s = [1];
        } else {
            const i = this.s.length;
            // 追加当前前缀积
            this.s[i] = this.s[i - 1] * num;
        }
    }

    getProduct(k: number): number {
        const i = this.s.length;
        // 窗口跨越了 0 时直接返回 0
        if (k > i - 1) return 0;
        return this.s[i - 1] / this.s[i - k - 1];
    }
}
