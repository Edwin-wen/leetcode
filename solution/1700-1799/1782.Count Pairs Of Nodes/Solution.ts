// ============================================================================
// 1782. 统计点对的数目 - 方法一：哈希表 + 排序 + 二分查找
//
// 【算法思路】
// 与点对 (a, b) 相连的边数等于 deg[a] + deg[b] - shared(a, b)，其中 shared(a, b) 是连接 a 与 b 的重边数量。
// 先忽略重边扣减：将各点度数排序得到数组 s，对每个查询 t 枚举 j，在 s[j+1..] 中二分查找首个 > t - s[j] 的位置 k，累加 n - k。
// 再遍历哈希表 g 中实际存在边的点对 (a, b)（重边数 v）：若 cnt[a] + cnt[b] > t 但扣除重边后 <= t，说明该点对被多算了 1 次，将答案减 1。
//
// 【图示推演】
// 以 n=4, edges=[[1,2],[2,4],[1,3],[2,3],[2,1]], query t=3 为例：
//   度数 cnt = [3, 4, 2, 1]，排序 s = [1, 2, 3, 4]
//   不扣重边时满足 s[j]+s[k] > 3 的点对有 5 对 (除 (1,2) 外全部)
//   检查有边点对：如 (0,1) 重边 v=2，3+4=7>3 且 7-2=5>3，仍满足
//   最终 query=3 的答案为 5
//
// 【复杂度分析】
// 时间复杂度：O(q * (n log n + m))，其中 n 为点数，m 为边数，q 为查询次数。
// 空间复杂度：O(n + m)，用于存储度数数组和边频次哈希表。
// ============================================================================

function countPairs(n: number, edges: number[][], queries: number[]): number[] {
    const cnt: number[] = new Array(n).fill(0);
    const g: Map<number, number> = new Map();
    for (const [a, b] of edges) {
        ++cnt[a - 1];
        ++cnt[b - 1];
        // 将无序点对编码后统计重边频次
        const k = Math.min(a - 1, b - 1) * n + Math.max(a - 1, b - 1);
        g.set(k, (g.get(k) || 0) + 1);
    }
    const s = cnt.slice().sort((a, b) => a - b);
    const search = (nums: number[], x: number, l: number): number => {
        let r = nums.length;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (nums[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const ans: number[] = [];
    for (const t of queries) {
        let res = 0;
        for (let j = 0; j < s.length; ++j) {
            // 在有序度数数组中二分统计 s[j] + s[k] > t 的点对数量
            const k = search(s, t - s[j], j + 1);
            res += n - k;
        }
        for (const [k, v] of g) {
            const a = Math.floor(k / n);
            const b = k % n;
            // 扣除因重边导致实际边数 <= t 的点对
            if (cnt[a] + cnt[b] > t && cnt[a] + cnt[b] - v <= t) {
                --res;
            }
        }
        ans.push(res);
    }
    return ans;
}
