// ============================================================================
// 2774. 数组的上界 - 方法二：线性扫描
// 【算法思路】
// 1. 直接调用内置方法 Array.prototype.lastIndexOf(target) 从右向左线性查找 target。
// 2. 找到即返回其最后一次出现的索引，未找到时 lastIndexOf 自动返回 -1。
// 【图示推演】
// 例: nums = [3, 4, 6, 6, 6, 6, 7], target = 6
// 从末尾向左扫描: idx=6(7) -> idx=5(6) 命中
// 直接返回 5
// 【复杂度分析】
// 时间复杂度：O(n)；空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================

declare global {
    interface Array<T> {
        upperBound(target: number): number;
    }
}

// 在数组原型上挂载 upperBound 方法
Array.prototype.upperBound = function (target: number) {
    // 利用内置 lastIndexOf 从右向左查找目标值的最后出现下标
    return this.lastIndexOf(target);
};

// [3,4,5].upperBound(5); // 2
// [1,4,5].upperBound(2); // -1
// [3,4,6,6,6,6,7].upperBound(6) // 5
