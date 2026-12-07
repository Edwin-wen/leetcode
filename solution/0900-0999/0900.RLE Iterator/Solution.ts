// ============================================================================
// 900. RLE 迭代器 - 方法一：维护两个指针
//
// 【题目描述】
// 我们可以使用游程编码(即 RLE )来编码一个整数序列。在偶数长度 encoding ( 从 0 开始 )的游程编码数组中，对于所有偶数 i ，encoding[i] 告诉我们非负整数 encoding[i + 1] 在序列中重复的次数。
//
// - 例如，序列 arr = [8,8,8,5,5] 可以被编码为 encoding =[3,8,2,5] 。encoding =[3,8,0,9,2,5] 和 encoding =[2,8,1,8,2,5] 也是 arr 有效的 RLE 。
//
// 给定一个游程长度的编码数组，设计一个迭代器来遍历它。
//
// 实现 RLEIterator 类:
//
// - RLEIterator(int[] encoded) 用编码后的数组初始化对象。
//
// - int next(int n) 以这种方式耗尽后 n 个元素并返回最后一个耗尽的元素。如果没有剩余的元素要耗尽，则返回 -1 。
//
// 示例 1：
//
// 输入：
// ["RLEIterator","next","next","next","next"]
// [[[3,8,0,9,2,5]],[2],[1],[1],[2]]
// 输出：
// [null,8,8,5,-1]
// 解释：
// RLEIterator rLEIterator = new RLEIterator([3, 8, 0, 9, 2, 5]); // 这映射到序列 [8,8,8,5,5]。
// rLEIterator.next(2); // 耗去序列的 2 个项，返回 8。现在剩下的序列是 [8, 5, 5]。
// rLEIterator.next(1); // 耗去序列的 1 个项，返回 8。现在剩下的序列是 [5, 5]。
// rLEIterator.next(1); // 耗去序列的 1 个项，返回 5。现在剩下的序列是 [5]。
// rLEIterator.next(2); // 耗去序列的 2 个项，返回 -1。 这是由于第一个被耗去的项是 5，
// 但第二个项并不存在。由于最后一个要耗去的项不存在，我们返回 -1。
//
// 提示：
//
// - 2 <= encoding.length <= 1000
//
// - encoding.length 为偶
//
// - 0 <= encoding[i] <= 10^9
//
// - 1 <= n <= 10^9
//
// - 每个测试用例调用next 不高于 1000 次
//
// 【算法思路】
// 游程次数和每次消耗个数 n 均可达 10^9，不能展开数组也不能逐个扣减，因此直接在压缩编码数组上维护双指针。
// 指针 i 指向当前正在读取的游程对起始下标（encoding[i] 为次数，encoding[i + 1] 为数值），指针 j 记录当前段内已消耗的元素数量。
// 调用 next(n) 时循环判断：若当前段剩余量 encoding[i] - j 小于 n，则耗尽当前段（n 减去剩余量、i 前进 2、j 归零）；否则本段足够消耗，将 j 加 n 并返回 encoding[i + 1]。若 i 越界则返回 -1。
//
// 【图示推演】
// encoding = [3, 8, 0, 9, 2, 5]，初始 i = 0, j = 0：
// next(2): 段[3,8] 剩余 3-0=3 >= 2 -> j=2, 返回 8
// next(1): 段[3,8] 剩余 3-2=1 >= 1 -> j=3, 返回 8
// next(1): 段[3,8] 剩余 0 < 1 -> n=1, i=2, j=0
//          段[0,9] 剩余 0 < 1 -> n=1, i=4, j=0
//          段[2,5] 剩余 2 >= 1 -> j=1, 返回 5
// next(2): 段[2,5] 剩余 1 < 2 -> n=1, i=6 越界 -> 返回 -1
//
// 【复杂度分析】
// 时间复杂度 O(m + q)（双指针 i 最多前进 m/2 次），空间复杂度 O(m)（或 O(1) 若直接引用原数组），其中 m 为 encoding 长度，q 为 next 调用次数。
// ============================================================================

class RLEIterator {
    private encoding: number[];
    private i: number;
    private j: number;

    constructor(encoding: number[]) {
        this.encoding = encoding;
        this.i = 0;
        this.j = 0;
    }

    next(n: number): number {
        while (this.i < this.encoding.length) {
            // 当前段剩余量不足 n，跳过本段并推进游程下标 i += 2、重置 j = 0
            if (this.encoding[this.i] - this.j < n) {
                n -= this.encoding[this.i] - this.j;
                this.i += 2;
                this.j = 0;
            } else {
                // 当前段满足剩余消耗需求，推进段内偏移 j 并返回对应数值
                this.j += n;
                return this.encoding[this.i + 1];
            }
        }
        // 所有编码段均已耗尽，返回 -1
        return -1;
    }
}

/**
 * Your RLEIterator object will be instantiated and called as such:
 * var obj = new RLEIterator(encoding)
 * var param_1 = obj.next(n)
 */
