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
    private Map<Integer, Integer> ts = new HashMap<>();
    private Map<Integer, String> names = new HashMap<>();
    private Map<String, int[]> d = new HashMap<>();

    public UndergroundSystem() {
    }

    public void checkIn(int id, String stationName, int t) {
        // 分别记录乘客进站时刻与进站站点
        ts.put(id, t);
        names.put(id, stationName);
    }

    public void checkOut(int id, String stationName, int t) {
        String key = names.get(id) + "-" + stationName;
        int[] v = d.getOrDefault(key, new int[2]);
        // 累加本次行程耗时与出行次数
        v[0] += t - ts.get(id);
        v[1]++;
        d.put(key, v);
    }

    public double getAverageTime(String startStation, String endStation) {
        String key = startStation + "-" + endStation;
        int[] v = d.get(key);
        // 返回累计总耗时除以出行次数
        return (double) v[0] / v[1];
    }
}

/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */