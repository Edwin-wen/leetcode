// ============================================================================
// 2757. 生成循环数组的值 - 方法一：生成器 + 正向取模
// 【算法思路】
// 1. 使用生成器函数 cycleGenerator，在无限循环中通过 yield arr[startIndex] 产出当前元素并接收下一次 next(jump) 传入的步长。
// 2. 为兼容负数步长，采用 (((startIndex + jump) % n) + n) % n 将下标规范化到 [0, n - 1] 范围内。
// 【图示推演】
// 例: arr = [1, 2, 3, 4, 5] (n=5), startIndex = 0
// next()   -> yield arr[0] = 1
// next(1)  -> idx = (0 + 1) % 5 = 1 -> yield arr[1] = 2
// next(-3) -> idx = (((1 - 3) % 5) + 5) % 5 = 3 -> yield arr[3] = 4
// 【复杂度分析】
// 时间复杂度：单次 next() 为 O(1)；空间复杂度：O(1)。
// ============================================================================

function* cycleGenerator(arr: number[], startIndex: number): Generator<number, void, number> {
    const n = arr.length;
    while (true) {
        // 产出当前下标元素，并接收下一次 next(jump) 传入的跳转步长
        const jump = yield arr[startIndex];
        // 双层取模确保正负 jump 均能正确映射到 [0, n - 1] 环形下标
        startIndex = (((startIndex + jump) % n) + n) % n;
    }
}
/**
 *  const gen = cycleGenerator([1,2,3,4,5], 0);
 *  gen.next().value  // 1
 *  gen.next(1).value // 2
 *  gen.next(2).value // 4
 *  gen.next(6).value // 5
 */
