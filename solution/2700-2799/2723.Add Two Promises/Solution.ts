// ============================================================================
// 2723. 两个 Promise 对象相加 - 方法一：async / await
//
// 【题目描述】
// 给定两个 promise 对象 promise1 和 promise2，返回一个新的 promise。promise1 和 promise2 都会被解析为一个数字。返回的 Promise 应该解析为这两个数字的和。
//
// 示例 1：
//
// 输入：
// promise1 = new Promise(resolve => setTimeout(() => resolve(2), 20)),
// promise2 = new Promise(resolve => setTimeout(() => resolve(5), 60))
// 输出：7
// 解释：两个输入的 Promise 分别解析为值 2 和 5。返回的 Promise 应该解析为 2 + 5 = 7。返回的 Promise 解析的时间不作为判断条件。
//
// 示例 2：
//
// 输入：
// promise1 = new Promise(resolve => setTimeout(() => resolve(10), 50)),
// promise2 = new Promise(resolve => setTimeout(() => resolve(-12), 30))
// 输出：-2
// 解释：两个输入的 Promise 分别解析为值 10 和 -12。返回的 Promise 应该解析为 10 + -12 = -2。
//
// 提示：
//
// - promise1 和 promise2 都是被解析为一个数字的 promise 对象
//
// 【算法思路】
// 传入的 promise1 和 promise2 在调用前已经开始执行，使用 async 函数配合 await 分别等待两者解析为数值后相加即可。
// async 函数会自动将相加后的数值包装为已解析的 Promise 返回。
//
// 【图示推演】
// 以 promise1(20ms -> 2), promise2(60ms -> 5) 为例：
//   0ms:  promise1 与 promise2 均已在后台并行执行
//   20ms: await promise1 得到 2
//   60ms: await promise2 得到 5 -> 返回 2 + 5 = 7
//
// 【复杂度分析】
// 时间复杂度：O(1)，等待两个 Promise 完成并相加。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

// 使用 async 函数自动将返回值包装为 Promise
async function addTwoPromises(
    promise1: Promise<number>,
    promise2: Promise<number>,
): Promise<number> {
    // 分别等待两个 Promise 解析为数值并返回其和
    return (await promise1) + (await promise2);
}

/**
 * addTwoPromises(Promise.resolve(2), Promise.resolve(2))
 *   .then(console.log); // 4
 */
