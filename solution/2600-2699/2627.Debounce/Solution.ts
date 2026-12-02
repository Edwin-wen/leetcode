// ============================================================================
// 2627. 函数防抖 - 方法一：闭包 + 定时器重置
// 【算法思路】
// 利用闭包维护最近一次调度的定时器句柄 timeout，保证在连续触发时只保留最后一次有效调用。
// 每次调用防抖函数时，若已存在未触发的旧定时器则通过 clearTimeout 取消，随后重新设置延迟 t 毫秒的定时器，到期后用 fn.apply(this, args) 保留上下文与最新参数执行原函数。
// 【图示推演】
// 设 t = 50ms，分别在 50ms 调用 dlog(1)、75ms 调用 dlog(2)：
//   t=50ms : 触发 dlog(1) → 启动定时器 T1（计划于 100ms 执行）
//   t=75ms : 触发 dlog(2) → 清除 T1，启动新定时器 T2（计划于 125ms 执行）
//   t=125ms: T2 到期且期间无新调用 → 执行 log(2)
// 【复杂度分析】
// 时间复杂度：O(1)，每次触发仅执行常数时间的定时器清理与创建。
// 空间复杂度：O(1)，闭包中仅维护单个定时器句柄。
// ============================================================================

type F = (...p: any[]) => any;

function debounce(fn: F, t: number): F {
    // 通过闭包保存当前待执行的定时器句柄
    let timeout: ReturnType<typeof setTimeout> | undefined;

    return function (...args) {
        // 若存在尚未触发的旧定时器，则先取消以重置防抖窗口
        if (timeout !== undefined) {
            clearTimeout(timeout);
        }
        // 重新计时 t 毫秒，到期后绑定原 this 与最新参数执行 fn
        timeout = setTimeout(() => {
            fn.apply(this, args);
        }, t);
    };
}

/**
 * const log = debounce(console.log, 100);
 * log('Hello'); // cancelled
 * log('Hello'); // cancelled
 * log('Hello'); // Logged at t=100ms
 */
