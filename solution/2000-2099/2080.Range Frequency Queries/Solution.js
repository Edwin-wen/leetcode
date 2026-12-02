// ============================================================================
// 2080. 区间内查询数字的频率 - 方法一：哈希表 + 二分查找
//
// 【算法思路】
// 1. 数组 arr 静态不变，但需要频繁查询区间 [left, right] 内某值 value 的出现次数。
// 2. 构造时遍历 arr，用哈希表 g 记录每个值出现的所有下标，由于按顺序遍历，每个下标列表天然升序。
// 3. 查询时若 value 不在哈希表中直接返回 0；否则在对应下标列表中两次二分查找：第一个 >= left 的位置 l 与第一个 > right（即 >= right + 1）的位置 r，二者之差 r - l 即为区间内频率。
//
// 【图示推演】
// arr = [12, 33, 4, 56, 22, 2, 34, 33, 22, 12, 34, 56]
// g[33] = [1, 7]   (升序下标列表)
// query(0, 11, 33):
//   l = lower_bound([1, 7], 0)  = 0  (指向下标 1)
//   r = lower_bound([1, 7], 12) = 2  (指向末尾)
//   频率 = r - l = 2 - 0 = 2
//
// 【复杂度分析】
// 时间复杂度：构造 O(n)，单次查询 O(log n)，其中 n 为数组长度。
// 空间复杂度：O(n)，哈希表共存储 n 个下标。
// ============================================================================

/**
 * @param {number[]} arr
 */
var RangeFreqQuery = function (arr) {
    this.g = new Map();

    for (let i = 0; i < arr.length; ++i) {
        if (!this.g.has(arr[i])) {
            this.g.set(arr[i], []);
        }
        // 按顺序记录每个值出现的下标列表
        this.g.get(arr[i]).push(i);
    }
};

/**
 * @param {number} left
 * @param {number} right
 * @param {number} value
 * @return {number}
 */
RangeFreqQuery.prototype.query = function (left, right, value) {
    const idx = this.g.get(value);
    if (!idx) {
        return 0;
    }
    // 二分查找第一个大于等于 left 的位置
    const l = _.sortedIndex(idx, left);
    // 二分查找第一个大于 right 的位置，差值即为频次
    const r = _.sortedIndex(idx, right + 1);
    return r - l;
};

/**
 * Your RangeFreqQuery object will be instantiated and called as such:
 * var obj = new RangeFreqQuery(arr)
 * var param_1 = obj.query(left,right,value)
 */
