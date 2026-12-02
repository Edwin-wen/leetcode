// ============================================================================
// 1494. 并行课程 II - 方法一：状态压缩 + BFS + 子集枚举
// 【算法思路】
// 课程数 n <= 15，用二进制掩码 cur 表示已修课程集合（第 1..n 位），d[i] 表示课程 i 的先修课程掩码。每学期相当于图上一步，BFS 最短路径即为最少学期数。
// 在状态 cur 下，找出所有先修已满足且尚未修的课程集合 nxt：若 popcount(nxt) <= k 则本学期全部修完；否则用 (s - 1) & nxt 枚举恰好包含 k 门课的子集入队。
// 【图示推演】
// n = 4, relations = [[2,1],[3,1],[1,4]], k = 2
// t=0: cur=0, 可修 nxt={2,3} (数量<=2) -> 全部修完入队 cur={2,3}, t=1
// t=1: cur={2,3}, 可修 nxt={1} -> 入队 cur={1,2,3}, t=2
// t=2: cur={1,2,3}, 可修 nxt={4} -> 入队 cur={1,2,3,4}, t=3 -> 到达终点返回 3
// 【复杂度分析】
// 时间复杂度：O(3^n)，空间复杂度：O(2^n)，其中 n 为课程总数。
// ============================================================================

function minNumberOfSemesters(n: number, relations: number[][], k: number): number {
    const d: number[] = Array(n + 1).fill(0);
    for (const [x, y] of relations) {
        // 记录课程 y 的先修课程位掩码
        d[y] |= 1 << x;
    }
    const q: number[][] = [[0, 0]];
    const vis = new Set<number>([0]);
    while (q.length) {
        const [cur, t] = q.shift()!;
        if (cur === (1 << (n + 1)) - 2) {
            return t;
        }
        let nxt = 0;
        for (let i = 1; i <= n; ++i) {
            if ((cur & d[i]) === d[i]) {
                nxt |= 1 << i;
            }
        }
        nxt ^= cur;
        if (bitCount(nxt) <= k) {
            if (!vis.has(nxt | cur)) {
                vis.add(nxt | cur);
                q.push([nxt | cur, t + 1]);
            // 排除已修课程，得到本学期可修课程集合 nxt
            }
        } else {
            const x = nxt;
            while (nxt > 0) {
                if (bitCount(nxt) === k && !vis.has(nxt | cur)) {
                    vis.add(nxt | cur);
                    q.push([nxt | cur, t + 1]);
                }
                nxt = (nxt - 1) & x;
            }
        }
    }
    return 0;
// 子集枚举 (nxt - 1) & x，筛选恰好包含 k 门课的子集
}

function bitCount(i: number): number {
    i = i - ((i >>> 1) & 0x55555555);
    i = (i & 0x33333333) + ((i >>> 2) & 0x33333333);
    i = (i + (i >>> 4)) & 0x0f0f0f0f;
    i = i + (i >>> 8);
    i = i + (i >>> 16);
    return i & 0x3f;
}
