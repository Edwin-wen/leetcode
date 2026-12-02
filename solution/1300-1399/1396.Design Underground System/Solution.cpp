// clang-format off
// ============================================================================
// 1396. 设计地铁系统 - 方法一：哈希表
// 【算法思路】
// 维护两张哈希表：ts 记录每位乘客 id 最近一次进站的 (站名, 进站时间)；d 以 (起点站, 终点站) 为键，记录该路线累计总耗时与出行次数。
// 进站时写入 ts[id]；出站时根据 ts[id] 计算本次耗时 t - t0，并累加到 d[(start, end)] 中；查询平均时间时直接用总耗时除以次数，三项操作均为 O(1)。
// 【图示推演】
// checkIn(45, 「Leyton」, 3)  -> ts[45] = (「Leyton」, 3)
// checkOut(45, 「Waterloo」, 15) -> 耗时 15-3=12，d[「Leyton-Waterloo」] = (12, 1)
// checkIn(32, 「Leyton」, 10) -> checkOut(32, 「Waterloo」, 22) -> d 更新为 (24, 2)
// getAverageTime(「Leyton」, 「Waterloo」) -> 24 / 2 = 12.0
// 【复杂度分析】
// 时间复杂度：单次操作均为 O(1)；空间复杂度：O(P + S^2)，P 为乘客数，S 为站点数。
// ============================================================================
// clang-format on

class UndergroundSystem {
public:
    UndergroundSystem() {
    }

    void checkIn(int id, string stationName, int t) {
        // 记录乘客进站站点与进站时刻
        ts[id] = {stationName, t};
    }

    void checkOut(int id, string stationName, int t) {
        auto [station, t0] = ts[id];
        // 拼接起终点站名作为路线键
        auto key = station + "-" + stationName;
        auto [tot, cnt] = d[key];
        // 累加该路线的总耗时与出行次数
        d[key] = {tot + t - t0, cnt + 1};
    }

    double getAverageTime(string startStation, string endStation) {
        auto [tot, cnt] = d[startStation + "-" + endStation];
        // 返回累计总耗时除以出行次数
        return (double) tot / cnt;
    }

private:
    unordered_map<int, pair<string, int>> ts;
    unordered_map<string, pair<int, int>> d;
};

/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem* obj = new UndergroundSystem();
 * obj->checkIn(id,stationName,t);
 * obj->checkOut(id,stationName,t);
 * double param_3 = obj->getAverageTime(startStation,endStation);
 */