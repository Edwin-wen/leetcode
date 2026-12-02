// ============================================================================
// 636. 函数的独占时间 - 方法一：栈 + 模拟
//
// 【算法思路】
// 函数调用具有后进先出的嵌套特性，用栈 stk 维护当前正在执行的函数调用链（栈顶为当前活跃函数），用 pre 记录上一次时间戳结算点（左闭边界）。
// 遇到 start（在 cur 时刻起始执行）：若栈非空，先将 [pre, cur) 这段 cur - pre 时长记入原栈顶函数，再压入新函数并将 pre 置为 cur；遇到 end（在 cur 时刻末尾结束）：将闭区间 [pre, cur] 即 cur - pre + 1 记入栈顶函数并弹栈，同时将下一段起点 pre 更新为 cur + 1。
//
// 【图示推演】
// n = 2, logs = [「0:start:0」, 「1:start:2」, 「1:end:5」, 「0:end:6」]
//   0:start:0 -> 栈空, 压入 0, pre=0,           stk=[0],   ans=[0, 0]
//   1:start:2 -> ans[0] += 2-0=2, 压 1, pre=2, stk=[0,1], ans=[2, 0]
//   1:end:5   -> ans[1] += 5-2+1=4, 弹1,pre=6, stk=[0],   ans=[2, 4]
//   0:end:6   -> ans[0] += 6-6+1=1, 弹0,pre=7, stk=[],    ans=[3, 4]
//
// 【复杂度分析】
// 时间复杂度 O(m)，空间复杂度 O(m)，其中 m 为日志条数。
// ============================================================================

function exclusiveTime(n: number, logs: string[]): number[] {
    const ans: number[] = Array(n).fill(0);
    let pre = 0;
    const stk: number[] = [];
    for (const log of logs) {
        // 解析日志得到函数 id、起止操作以及当前时间戳
        const [i, op, cur] = log.split(':');
        if (op[0] === 's') {
            // 函数开始前先把已执行片段 cur - pre 累加给当前栈顶函数
            if (stk.length) {
                ans[stk.at(-1)!] += +cur - pre;
            }
            stk.push(+i);
            pre = +cur;
        } else {
            // 函数结束时结算闭区间时长 cur - pre + 1 并弹栈，pre 更新为 cur + 1
            ans[stk.pop()!] += +cur - pre + 1;
            pre = +cur + 1;
        }
    }
    return ans;
}
