// ============================================================================
// 2251. 花期内花的数目 - 方法二：有序差分 + 离线查询
// 【算法思路】
// 每朵花的花期 [start, end] 对应区间加 1，可用有序映射（或排序后的差分事件）在 start 处加 1、在 end + 1 处减 1。
// 将所有查询按到达时刻 people[i] 升序排列（保留原下标以便回填答案）。
// 用双指针顺序扫描差分事件，将所有时刻 <= t 的增量累加到当前开放花数 s 中，即为该游客到达时看到的花数。
// 【图示推演】
// 以 flowers = [[1,6],[3,7]], people = [2,7] 为例：
// 差分事件 d: 1:+1, 3:+1, 7:-1, 8:-1
//   查询 t=2: 累加时刻 <=2 的事件 -> s = 1 -> ans = 1
//   查询 t=7: 继续累加时刻 3(+1), 7(-1) -> s = 1 -> ans = 1
// 按原下标回填返回。
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n + m)，用于存储差分表与查询下标数组。
// ============================================================================

function fullBloomFlowers(flowers: number[][], people: number[]): number[] {
    const d: Map<number, number> = new Map();
    for (const [st, ed] of flowers) {
        // 记录差分事件：在 st 处加 1，在 ed + 1 处减 1
        d.set(st, (d.get(st) || 0) + 1);
        d.set(ed + 1, (d.get(ed + 1) || 0) - 1);
    }
    const ts = [...d.keys()].sort((a, b) => a - b);
    let s = 0;
    let i = 0;
    const m = people.length;
    // 按游客到达时间对查询下标离线排序
    const idx: number[] = [...Array(m)].map((_, i) => i).sort((a, b) => people[a] - people[b]);
    const ans = Array(m).fill(0);
    for (const j of idx) {
        const t = people[j];
        // 双指针累加所有 <= t 的差分事件并回填答案
        while (i < ts.length && ts[i] <= t) {
            s += d.get(ts[i])!;
            ++i;
        }
        ans[j] = s;
    }
    return ans;
}
