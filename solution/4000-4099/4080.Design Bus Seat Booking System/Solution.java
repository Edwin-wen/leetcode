// clang-format off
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
// clang-format on

class BusBooking {
    private int tot;
    private int minTot;
    private int[][] costData;

    public BusBooking(int n) {
        this.tot = 0;
        this.minTot = 0;
        this.costData = new int[n][4];
    }

    public void toggle(String seat) {
        // 解析座位对应的行号 i 与列号 j
        int i = Integer.parseInt(seat.substring(1)) - 1;
        int j = seat.charAt(0) - 'A';
        // 座位已预订时执行释放，并从总时间中减去原开销
        if (costData[i][j] > 0) {
            minTot -= 1;
            tot -= costData[i][j];
            costData[i][j] = 0;
            return;
        }
        int cost = 1;
        // 靠窗座位 A/D 相邻中间座已被预订时，耗时为 3 秒
        if ((j == 0 && costData[i][1] > 0) || (j == 3 && costData[i][2] > 0)) {
            cost = 3;
        }
        minTot += 1;
        tot += cost;
        costData[i][j] = cost;
    }

    public int getTotalTime() {
        return tot;
    }

    public int getMinTime() {
        return minTot;
    }
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking obj = new BusBooking(n);
 * obj.toggle(seat);
 * int param_2 = obj.getTotalTime();
 * int param_3 = obj.getMinTime();
 */