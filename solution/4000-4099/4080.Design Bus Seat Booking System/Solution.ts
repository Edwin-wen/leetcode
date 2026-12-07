// ============================================================================
// 4080. 设计公交车座位预订系统 - 方法一：记录预订开销
// 【算法思路】
// 每个座位的预订时间开销在 toggle 预订的那一刻就固定下来，后续其他座位的变动不会影响它。因此用 n×4 的数组记录每个座位的当前开销（0 表示空闲，1 或 3 表示已预订的开销）。
// 同时维护总开销 tot 和已预订座位数 minTot。由于重排顺序时总可以先订靠窗再订中间座位，避免额外 2 秒延迟，因此 getMinTime 恒等于当前已预订座位数。
// 【图示推演】
// 第 1 排初始 [0, 0, 0, 0]，tot=0, minTot=0：
// toggle(「B1」): 中间座开销=1 -> [0, 1, 0, 0], tot=1, minTot=1
// toggle(「A1」): 靠窗且相邻 B1 已占，开销=3 -> [3, 1, 0, 0], tot=4, minTot=2
// toggle(「B1」): 释放 B1，减去原开销 1 -> [3, 0, 0, 0], tot=3, minTot=1
// 【复杂度分析】
// 时间复杂度：toggle、getTotalTime、getMinTime 均为 O(1)（解析座位号长度不超过常数）。
// 空间复杂度：O(n)，用于记录 n 排座位的预订开销。
// ============================================================================

class BusBooking {
    private tot: number;
    private minTot: number;
    private costData: number[][];

    constructor(n: number) {
        this.tot = 0;
        this.minTot = 0;
        this.costData = Array.from({ length: n }, () => new Array<number>(4).fill(0));
    }

    toggle(seat: string): void {
        let i = 0;
        // 解析座位字符串中的排号并转为 0-based 下标
        for (let k = 1; k < seat.length; k++) {
            i = i * 10 + (seat.charCodeAt(k) - '0'.charCodeAt(0));
        }
        i -= 1;
        const j = seat.charCodeAt(0) - 'A'.charCodeAt(0);

        // 座位已预订则释放，减去其记录的耗时和计数
        if (this.costData[i][j] > 0) {
            this.minTot -= 1;
            this.tot -= this.costData[i][j];
            this.costData[i][j] = 0;
            return;
        }

        let cost = 1;
        // 靠窗座位 A/D 相邻中间座已被预订时，耗时为 3 秒
        if ((j === 0 && this.costData[i][1] > 0) || (j === 3 && this.costData[i][2] > 0)) {
            cost = 3;
        }
        this.minTot += 1;
        this.tot += cost;
        this.costData[i][j] = cost;
    }

    getTotalTime(): number {
        return this.tot;
    }

    getMinTime(): number {
        return this.minTot;
    }
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * var obj = new BusBooking(n)
 * obj.toggle(seat)
 * var param_2 = obj.getTotalTime()
 * var param_3 = obj.getMinTime()
 */
