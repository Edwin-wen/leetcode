// ============================================================================
// 871. 最低加油次数 - 方法一：贪心 + 优先队列（大根堆）
//
// 【算法思路】
// 把终点 [target, 0] 也视作最后一个加油站，从起点出发依次驶向每个位置。每到达一个位置，油箱消耗 dist = pos - pre 升汽油。
// 只要剩余油量 startFuel < 0，就贪心地从「已经路过但尚未加油」的加油站中挑选油量最大的一个补油（用大根堆维护），每补一次油答案 ans 加 1。
// 若堆已空但油量仍小于 0，说明无法到达该位置，返回 -1；否则将当前加油站的油量入堆并继续前进。
//
// 【图示推演】
// 示例：target = 100, startFuel = 10, stations = [[10,60],[20,30],[30,30],[60,40]]
// 追加终点 [100, 0]，初始 pre=0, fuel=10, pq=[]
// 到 pos=10:  fuel=0  >=0 -> 60入堆, pq=[60]
// 到 pos=20:  fuel=-10 <0 -> 弹60(ans=1), fuel=50 -> 30入堆, pq=[30]
// 到 pos=30:  fuel=40 >=0 -> 30入堆, pq=[30,30]
// 到 pos=60:  fuel=10 >=0 -> 40入堆, pq=[40,30,30]
// 到 pos=100: fuel=-30 <0 -> 弹40(ans=2), fuel=10 >=0
// 到达终点，返回 ans = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为加油站数量，每个加油站至多入堆和出堆各一次。
// - 空间复杂度：O(n)，优先队列最多存储 n 个加油站的油量。
// ============================================================================

use std::collections::BinaryHeap;

impl Solution {
    pub fn min_refuel_stops(target: i32, mut start_fuel: i32, mut stations: Vec<Vec<i32>>) -> i32 {
        let mut pq = BinaryHeap::new();
        let mut ans = 0;
        let mut pre = 0;

        // 将终点视为油量为 0 的最后一站
        stations.push(vec![target, 0]);

        for station in stations {
            let pos = station[0];
            let fuel = station[1];
            let dist = pos - pre;
            // 扣除从上一站到当前站消耗的油量
            start_fuel -= dist;

            // 油量不足时从大根堆弹出最大油量补油
            while start_fuel < 0 && !pq.is_empty() {
                start_fuel += pq.pop().unwrap();
                ans += 1;
            }

            if start_fuel < 0 {
                return -1;
            }

            // 将当前加油站的油量入堆备选
            pq.push(fuel);
            pre = pos;
        }

        ans
    }
}
