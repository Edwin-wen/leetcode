// ============================================================================
// 1654. 到家的最少跳跃次数 - 方法一：BFS
//
// 【算法思路】
// 将跳蚤的状态表示为 (i, k)，其中 i 为当前位置，k 为方向标记（1 表示上一步往前跳，允许下一步往后跳；0 表示上一步往后跳，不能再连续往后跳）。
// 由于每步代价均为 1，使用 BFS 求从 (0, 1) 到位置 x 的最短路径；综合 a、b、x 及禁区上界，右边界取 6000 即可覆盖所有有效状态。
// 每次从队头扩展 (i + a, 1)，若 k == 1 则额外扩展 (i - b, 0)，过滤越界、禁区和已访问状态。
//
// 【图示推演】
// 示例：forbidden = [1,6,2,14,5,17,4], a = 16, b = 9, x = 7
//   步 0：队列 [(0, 1)]
//   步 1：0+16=16 合法 -> 队列 [(16, 1)]；0-9=-9 越界
//   步 2：16+16=32 -> (32, 1)；16-9=7 -> (7, 0)
//   出队 (7, 0) 命中 x = 7，返回最少步数 2
//
// 【复杂度分析】
// 时间复杂度：O(M)，其中 M = 6000 为状态位置上界，每个位置最多有 2 种方向状态。
// 空间复杂度：O(M)，队列、禁区集合与访问标记数组的空间。
// ============================================================================

function minimumJumps(forbidden: number[], a: number, b: number, x: number): number {
    // 禁区存入 Set 以便 O(1) 判定
    const s: Set<number> = new Set(forbidden);
    const q: [number, number][] = [[0, 1]];
    const n = 6000;
    const vis: boolean[][] = Array.from({ length: n }, () => [false, false]);
    vis[0][1] = true;
    for (let ans = 0; q.length; ++ans) {
        for (let t = q.length; t; --t) {
            const [i, k] = q.shift()!;
            if (i === x) {
                return ans;
            }
            // 前跳状态 (i + a, 1)
            const nxt: [number, number][] = [[i + a, 1]];
            if (k & 1) {
                // k 为 1 时允许后跳到 (i - b, 0)
                nxt.push([i - b, 0]);
            }
            for (const [j, k] of nxt) {
                // 过滤越界、禁区和已访问状态后入队
                if (j >= 0 && j < n && !s.has(j) && !vis[j][k]) {
                    vis[j][k] = true;
                    q.push([j, k]);
                }
            }
        }
    }
    return -1;
}
