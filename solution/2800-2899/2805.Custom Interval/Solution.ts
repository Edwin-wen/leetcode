// ============================================================================
// 2805. 自定义间隔 - 方法一：递归 setTimeout + 哈希表管理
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
