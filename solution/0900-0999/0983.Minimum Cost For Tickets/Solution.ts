// ============================================================================
// 983. 最低票价 - 方法一：记忆化搜索 + 二分查找
// 【算法思路】
// 定义 dfs(i) 表示覆盖从第 i 次出行到最后一次出行所需的最低花费，答案为 dfs(0)。
// 在第 i 次出行时，枚举购买 1 天、7 天、30 天通行证，利用二分查找定位第一个未被该通行证覆盖的出行下标 j（即满足 days[j] >= days[i] + valid[k] 的最小下标），转移为 dfs(i) = min(costs[k] + dfs(j))，配合记忆化避免重复计算。
// 【图示推演】
// 示例：days = [1, 4, 6, 7, 8, 20], costs = [2, 7, 15]
//   dfs(0) (day=1): 买1日票 -> 2+dfs(1)=2+9=11; 买7日票(覆至7) -> 7+dfs(4)=7+4=11; 买30日票 -> 15+dfs(6)=15
//   dfs(1) (day=4): 买7日票(覆至10) -> 7+dfs(5)=7+2=9
//   dfs(5) (day=20): 买1日票 -> 2+dfs(6)=2
//   最终最小花费 dfs(0) = 11
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为出行次数，每个状态计算一次并做常数次二分查找。空间复杂度：O(n)。
// ============================================================================

function mincostTickets(days: number[], costs: number[]): number {
    const n = days.length;
    const f: number[] = Array(n).fill(0);
    const valid: number[] = [1, 7, 30];
    // 自定义二分查找，返回第一个 >= x 的元素下标
    const search = (x: number): number => {
        let [l, r] = [0, n];
        while (l < r) {
            const mid = (l + r) >> 1;
            if (days[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };
    const dfs = (i: number): number => {
        if (i >= n) {
            return 0;
        }
        // 已计算过该状态，直接返回缓存值
        if (f[i]) {
            return f[i];
        }
        f[i] = Infinity;
        for (let k = 0; k < 3; ++k) {
            // 定位当前通行证失效后的下一次出行下标
            const j = search(days[i] + valid[k]);
            // 更新从第 i 次出行开始的最低花费
            f[i] = Math.min(f[i], dfs(j) + costs[k]);
        }
        return f[i];
    };
    return dfs(0);
}
