// ============================================================================
// 2819. 购买巧克力后的最小相对损失 - 方法一：排序 + 二分查找 + 前缀和
//
// 【算法思路】
// 对于单块价格为 p 的巧克力：若 p <= k，Bob 独自付款，相对损失为 p（越小越好）；若 p > k，Bob 付 k、Alice 付 p - k，相对损失为 2k - p（越大越好）。
// 因此将 prices 升序排序并预处理前缀和 s 后，最优方案一定是选最便宜的 l 块与最贵的 r = m - l 块。
// 对每次询问 [k, m]，先二分找到 <= k 的数量上限，再二分确定最优的左侧数量 l（比较左侧第 mid 块的损失 prices[mid] 与右侧边界块的损失 2k - prices[n - (m - mid)]），最后用前缀和 O(1) 算出总相对损失。
//
// 【图示推演】
// prices = [1, 9, 10, 19, 22] (已排序), query = [k=18, m=4]
// <= 18 的元素有 3 个 ([1, 9, 10])，二分范围 l in [0, 3]
// l=3, r=1: 选左侧 [1,9,10] (损失 20) + 右侧 [22] (损失 2*18-22=14) -> 总损失 34
// 相比 l=2, r=2: [1,9] + [19,22] 损失 10 + (36-19) + (36-22) = 41 > 34，故最优为 34
//
// 【复杂度分析】
// 时间复杂度 O((n + q) log n)，空间复杂度 O(n)，其中 n 为巧克力数量，q 为询问次数。
// ============================================================================

function minimumRelativeLosses(prices: number[], queries: number[][]): number[] {
    const n = prices.length;
    prices.sort((a, b) => a - b);
    const s: number[] = Array(n).fill(0);
    for (let i = 0; i < n; ++i) {
        s[i + 1] = s[i] + prices[i];
    }

    const search = (x: number): number => {
        let l = 0;
        let r = n;
        while (l < r) {
            const mid = (l + r) >> 1;
            if (prices[mid] > x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    };

    const f = (k: number, m: number): number => {
        let l = 0;
        // 确定左侧最多可选的数量（不超过 <= k 的元素个数与 m）
        let r = Math.min(search(k), m);
        while (l < r) {
            const mid = (l + r) >> 1;
            const right = m - mid;
            // 比较左侧第 mid 块与右侧边界块的相对损失，二分最优分界点 l
            if (prices[mid] < 2 * k - prices[n - right]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    };
    const ans: number[] = [];
    for (const [k, m] of queries) {
        const l = f(k, m);
        const r = m - l;
        // 利用前缀和 O(1) 计算选左 l 块、右 r 块的总相对损失
        ans.push(s[l] + 2 * k * r - (s[n] - s[n - r]));
    }
    return ans;
}
