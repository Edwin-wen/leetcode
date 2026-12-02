// ============================================================================
// 1095. 山脉数组中查找目标值 - 方法一：二分查找
//
// 【算法思路】
// 山脉数组先严格递增至唯一峰顶，随后严格递减，且要求调用 get 的次数不超过 100 次，必须使用二分查找。
// 第一步二分比较 get(mid) 与 get(mid + 1) 定位峰顶下标 l；第二步先在左半递增区间 [0, l] 二分查找 target，若未找到再在右半递减区间 [l + 1, n - 1] 二分查找，保证返回最小下标。
//
// 【图示推演】
// mountainArr = [1, 2, 3, 4, 5, 3, 1], target = 3
// 1) 找峰顶：l=0, r=6 -> mid=3(4 < 5) 峰在右 -> 最终收敛到 l=4 (值 5)
// 2) 左半递增段 [0, 4] 二分找 3：找到下标 2
// 因左侧已找到最小下标 2，直接返回 2（不再查右侧的下标 5）
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)，其中 n 为山脉数组长度。
// ============================================================================

/**
 * // This is the MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * class Master {
 *      get(index: number): number {}
 *
 *      length(): number {}
 * }
 */

function findInMountainArray(target: number, mountainArr: MountainArray) {
    const n = mountainArr.length();
    let l = 0;
    let r = n - 1;
    // 比较 mid 与 mid+1 处高度，二分定位峰顶索引 l
    while (l < r) {
        const mid = (l + r) >> 1;
        if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
            r = mid;
        } else {
            l = mid + 1;
        }
    }
    // 通过符号系数 k 将单调增和单调减区间统一到同一二分模板
    const search = (l: number, r: number, k: number): number => {
        while (l < r) {
            const mid = (l + r) >> 1;
            if (k * mountainArr.get(mid) >= k * target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return mountainArr.get(l) === target ? l : -1;
    };
    // 先查左半升序区确保返回最小索引，未找到再查右半降序区
    const ans = search(0, l, 1);
    return ans === -1 ? search(l + 1, n - 1, -1) : ans;
}
