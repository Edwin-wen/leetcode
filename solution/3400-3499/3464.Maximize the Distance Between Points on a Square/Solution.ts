// ============================================================================
// 3464. 正方形上的点之间的最大距离 - 方法一：二分答案 + 坐标映射 + 贪心
// 【算法思路】
// 1. 将正方形边界上的二维点顺时针映射到一维区间 [0, 4*side) 并升序排序，使边界上的弧长距离转化为一维差值。
// 2. 二分最小距离 mid：验证时枚举每个点作为起点 start，限制终点不超过 start + 4*side - mid 以保证首尾闭环距离，贪心用二分查找连续跳 k-1 步。
// 【图示推演】
// 以 side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4 为例：
//   顺时针映射：[0,0]->0, [0,2]->2, [2,2]->4, [2,0]->6，排序得 nums = [0, 2, 4, 6]
//   验证 lo = 2：start = 0，end = 0 + 8 - 2 = 6
//   贪心跳 3 步：0 -> 2 -> 4 -> 6（均 <= end），可行！
//   二分收敛于最大最小距离 2
// 【复杂度分析】
// 时间复杂度：O(n * k * log n * log(side))，其中 n 为点数；空间复杂度：O(n)。
// ============================================================================

function maxDistance(side: number, points: number[][], k: number): number {
    const nums: number[] = [];
    for (const [x, y] of points) {
        // 按顺时针方向将正方形四条边上的点映射到 [0, 4*side)
        if (x === 0) {
            nums.push(y);
        } else if (y === side) {
            nums.push(side + x);
        } else if (x === side) {
            nums.push(side * 3 - y);
        } else {
            nums.push(side * 4 - x);
        }
    }
    nums.sort((a, b) => a - b);

    const check = (lo: number): boolean => {
        const total = side * 4;
        for (const start of nums) {
            // 限制终点不超过 start + 4*side - lo，保证末点绕回起点的距离 >= lo
            const end = start + total - lo;
            let cur = start;
            let ok = true;
            for (let i = 0; i < k - 1; i++) {
                // 贪心二分查找下一个距离当前位置至少为 lo 的点
                const j = _.sortedIndex(nums, cur + lo);
                if (j === nums.length || nums[j] > end) {
                    ok = false;
                    break;
                }
                cur = nums[j];
            }
            if (ok) {
                return true;
            }
        }
        return false;
    };

    let l = 1,
        r = side;
    while (l < r) {
        // 二分上界，寻找满足 check(mid) 的最大最小距离
        const mid = (l + r + 1) >> 1;
        if (check(mid)) {
            l = mid;
        } else {
            r = mid - 1;
        }
    }
    return l;
}
