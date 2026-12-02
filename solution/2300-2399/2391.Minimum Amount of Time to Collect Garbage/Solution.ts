// ============================================================================
// 2391. 收集垃圾的最少总时间 - 方法一：哈希表 + 前缀和
// 【算法思路】
// 每单位垃圾均需 1 分钟收集，因此总收集时间等于所有字符串长度之和；三辆车互不干扰，各自只需从房子 0 开到对应垃圾最后出现的房子下标。
// 第一遍遍历 garbage 累加收集时间，并用哈希表 last 记录 M/P/G 最后出现的下标；第二遍遍历 travel 维护行驶前缀和 ts，当位置 i 恰为某种垃圾的最后下标时将 ts 累加到答案中。
// 【图示推演】
// 以 garbage = [「G」, 「P」, 「GP」, 「GG」], travel = [2, 4, 3] 为例：
//   收集时间总和 = 1 + 1 + 2 + 2 = 6
//   最后出现下标：last[G] = 3, last[P] = 2
//   行驶前缀和：i=1 -> ts=2; i=2 -> ts=6 (匹配 P，ans+=6); i=3 -> ts=9 (匹配 G，ans+=9)
//   总时间 = 6 + 6 + 9 = 21
// 【复杂度分析】
// 时间复杂度：O(L + n)，其中 L 为所有 garbage 字符串总长度，n 为房子数量。
// 空间复杂度：O(k)，k = 3 为垃圾种类数，哈希表仅存储至多 3 个键值对。
// ============================================================================

function garbageCollection(garbage: string[], travel: number[]): number {
    const last: Map<string, number> = new Map();
    let ans = 0;
    for (let i = 0; i < garbage.length; ++i) {
        const s = garbage[i];
        // 累加当前房子的收集时间
        ans += s.length;
        for (const c of s) {
            // 记录每种垃圾最远出现的房子下标
            last.set(c, i);
        }
    }
    let ts = 0;
    for (let i = 1; i <= travel.length; ++i) {
        // 累加行驶前缀和，在终点位置计入对应车辆行驶耗时
        ts += travel[i - 1];
        for (const [_, j] of last) {
            if (i === j) {
                ans += ts;
            }
        }
    }
    return ans;
}
