// ============================================================================
// 2805. 自定义间隔 - 方法一：递归 setTimeout + 哈希表管理
//
// 【题目描述】
// 函数 customInterval
//
// 给定一个函数 fn、一个数字 delay 和一个数字 period，返回一个数字 id。customInterval 是一个函数，它应该根据公式 delay + period * count 在间隔中执行提供的函数 fn，公式中的 count 表示从初始值 0 开始执行间隔的次数。
//
// 函数 customClearInterval
//
// 给定 id。id 是从函数 customInterval 返回的值。customClearInterval 应该停止在间隔中执行提供的函数 fn。
//
// 注意：在 Node.js 中，setTimeout 和 setInterval 函数返回一个对象，而不是一个数字。
//
// 示例 1：
//
// 输入：delay = 50, period = 20, stopTime = 225
// 输出：[50,120,210]
// 解释：
// const t = performance.now()
// const result = []
//
// const fn = () => {
// result.push(Math.floor(performance.now() - t))
// }
// const id = customInterval(fn, delay, period)
//
// setTimeout(() => {
// customClearInterval(id)
// }, 225)
//
// 50 + 20 * 0 = 50 // 50ms - 第一个函数调用
// 50 + 20 * 1 = 70 // 50ms + 70ms = 120ms - 第二个函数调用
// 50 + 20 * 2 = 90 // 50ms + 70ms + 90ms = 210ms - 第三个函数调用
//
// 示例 2：
//
// 输入：delay = 20, period = 20, stopTime = 150
// 输出：[20,60,120]
// 解释：
// 20 + 20 * 0 = 20 // 20ms - 第一个函数调用
// 20 + 20 * 1 = 40 // 20ms + 40ms = 60ms - 第二个函数调用
// 20 + 20 * 2 = 60 // 20ms + 40ms + 60ms = 120ms - 第三个函数调用
//
// 示例 3：
//
// 输入：delay = 100, period = 200, stopTime = 500
// 输出：[100,400]
// 解释：
// 100 + 200 * 0 = 100 // 100ms - 第一个函数调用
// 100 + 200 * 1 = 300 // 100ms + 300ms = 400ms - 第二个函数调用
//
// 提示：
//
// - 20 <= delay, period <= 250
//
// - 20 <= stopTime <= 1000
//
// 【算法思路】
// 由于每次触发的间隔 delay + period * count 随执行次数线性递增，无法直接使用固定周期的 setInterval。
// 在 customInterval 中使用递归函数 recursiveTimeout，每次通过 setTimeout 在 delay + period * count 毫秒后执行 fn()、递增 count 并预约下一次触发。
// 用全局 Map intervalMap 将自定义数字 id 映射到最新的定时器句柄，customClearInterval 通过 id 查找并 clearTimeout 即可随时中止。
//
// 【图示推演】
// delay = 50, period = 20, stopTime = 225
// count=0: 预约 50 + 20*0 = 50ms  -> t=50ms  触发 fn(), count=1
// count=1: 预约 50 + 20*1 = 70ms  -> t=120ms 触发 fn(), count=2
// count=2: 预约 50 + 20*2 = 90ms  -> t=210ms 触发 fn(), count=3
// count=3: 预约 50 + 20*3 = 110ms -> t=225ms 被 customClearInterval 取消
//
// 【复杂度分析】
// 时间复杂度 O(1)（单次调度与取消），空间复杂度 O(k)，其中 k 为同时活跃的自定义间隔数量。
// ============================================================================

// 记录自定义数字 id 到当前活跃 setTimeout 句柄的映射
const intervalMap = new Map<number, NodeJS.Timeout>();

function customInterval(fn: Function, delay: number, period: number): number {
    let count = 0;
    function recursiveTimeout() {
        intervalMap.set(
            id,
            setTimeout(
                () => {
                    fn();
                    count++;
                    recursiveTimeout();
                },
                // 按公式 delay + period * count 计算下一次触发延迟并递归预约
                delay + period * count,
            ),
        );
    }

    const id = Date.now();
    recursiveTimeout();
    return id;
}

function customClearInterval(id: number) {
    if (intervalMap.has(id)) {
        // 清除尚未触发的定时器并移除映射记录
        clearTimeout(intervalMap.get(id)!);
        intervalMap.delete(id);
    }
}
