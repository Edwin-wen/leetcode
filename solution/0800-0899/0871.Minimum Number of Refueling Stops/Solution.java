// clang-format off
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
// clang-format on

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        // 构建大根堆，维护已路过但未使用的加油站油量
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        int n = stations.length;
        int ans = 0, pre = 0;
        for (int i = 0; i <= n; ++i) {
            // 最后一个迭代将目标位置 target 视为终点站
            int pos = i < n ? stations[i][0] : target;
            int dist = pos - pre;
            startFuel -= dist;
            // 油量不足时，贪心取出堆顶最大油量补油并累加次数
            while (startFuel < 0 && !pq.isEmpty()) {
                startFuel += pq.poll();
                ++ans;
            }
            if (startFuel < 0) {
                return -1;
            }
            if (i < n) {
                // 路过加油站后将其油量加入大根堆
                pq.offer(stations[i][1]);
                pre = stations[i][0];
            }
        }
        return ans;
    }
}
