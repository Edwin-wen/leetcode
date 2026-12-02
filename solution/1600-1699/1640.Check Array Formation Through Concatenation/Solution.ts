// ============================================================================
// 1640. 能否连接形成数组 - 方法一：暴力枚举
// 【算法思路】
// 由于 arr 和 pieces 中所有整数互不相同，且 pieces 内部顺序不可更改，因此 arr 当前待匹配位置的首元素唯一决定了必须使用的子数组。
// 用指针 i 扫描 arr，线性遍历 pieces 找到首元素等于 arr[i] 的子数组；若找不到直接返回 false，否则逐个比对并推进指针 i。
// 【图示推演】
// arr = [91, 4, 64, 78], pieces = [[78], [4, 64], [91]]
// i=0: 查找首元素 91 -> 命中 [91], 匹配后 i=1
// i=1: 查找首元素 4  -> 命中 [4, 64], 依次比对 4, 64, 匹配后 i=3
// i=3: 查找首元素 78 -> 命中 [78], 匹配后 i=4 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为 arr 的长度，最坏情况下每次需线性查找 pieces。
// 空间复杂度：O(1)。
// ============================================================================

function canFormArray(arr: number[], pieces: number[][]): boolean {
    const n = arr.length;
    let i = 0;
    while (i < n) {
        const target = arr[i];
        // 线性查找首元素等于 arr[i] 的子数组
        const items = pieces.find(v => v[0] === target);
        // 未找到匹配的子数组，返回 false
        if (items == null) {
            return false;
        }
        for (const item of items) {
            // 逐位比对子数组元素与 arr 是否一致
            if (item !== arr[i]) {
                return false;
            }
            i++;
        }
    }
    return true;
}
