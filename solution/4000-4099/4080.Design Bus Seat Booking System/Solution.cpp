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
private:
    int tot;
    int min_tot;
    vector<array<int, 4>> cost_data;

public:
    BusBooking(int n) {
        tot = 0;
        min_tot = 0;
        cost_data = vector<array<int, 4>>(n, {0, 0, 0, 0});
    }

    void toggle(string seat) {
        int i = 0;
        // 解析座位字符串中的排号（转为 0-based 行下标）
        for (int k = 1; k < seat.size(); k++) {
            i = i * 10 + (seat[k] - '0');
        }
        i -= 1;
        int j = seat[0] - 'A';

        // 若座位已预订，则释放座位并减去其记录的开销
        if (cost_data[i][j] > 0) {
            min_tot -= 1;
            tot -= cost_data[i][j];
            cost_data[i][j] = 0;
            return;
        }

        int cost = 1;
        // 靠窗座位 A/D 若相邻中间座 B/C 已预订，则耗时为 3 秒
        if ((j == 0 && cost_data[i][1] > 0) || (j == 3 && cost_data[i][2] > 0)) {
            cost = 3;
        }
        min_tot += 1;
        tot += cost;
        cost_data[i][j] = cost;
    }

    int getTotalTime() {
        return tot;
    }

    int getMinTime() {
        return min_tot;
    }
};

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking* obj = new BusBooking(n);
 * obj->toggle(seat);
 * int param_2 = obj->getTotalTime();
 * int param_3 = obj->getMinTime();
 */