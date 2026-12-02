// ============================================================================
// 475. 供暖器 - 方法一：排序 + 二分答案 + 双指针验证
//
// 【算法思路】
// 供暖半径 r 越大能覆盖的房屋越多，可行性具有单调性，因此可对最小加热半径 r 进行二分查找（范围 [0, 10^9]）。
// 先对 houses 和 heaters 均升序排序。对于给定的测试半径 mid，用双指针 check(mid) 判断能否覆盖所有房屋：指针 i 指向当前房屋，指针 j 指向当前供暖器。
// 若当前房屋 houses[i] 小于当前供暖器覆盖左边界 heaters[j] - r，说明该房屋在所有剩余供暖器覆盖范围之左，必然无法被覆盖，返回 false；若 houses[i] > heaters[j] + r，说明当前供暖器太靠左，右移 j 尝试下一个供暖器；否则成功覆盖当前房屋，右移 i。
//
// 【图示推演】
// 以 houses = [1, 2, 3, 4], heaters = [1, 4] 为例：
// 二分区间 [0, 1e9]，检验 r = 1：
// j=0 (范围 [0, 2]): 覆盖 house 1, 2 -> house 3 > 2, 切换至 j=1
// j=1 (范围 [3, 5]): 覆盖 house 3, 4 -> 全部覆盖，check(1) = true。
// 检验 r = 0：house 2 在 [1,1] 右侧且在 [4,4] 左侧，check(0) = false，最终得最小半径 1。
//
// 【复杂度分析】
// 时间复杂度：O((m + n) log(m + n) + (m + n) log U)，排序耗时 O(m log m + n log n)，二分值域 U = 10^9 约 30 次，每次验证 O(m + n)。
// 空间复杂度：O(log m + log n)，排序所需的递归栈空间。
// ============================================================================

function findRadius(houses: number[], heaters: number[]): number {
    // 按坐标升序排序房屋与供暖器
    houses.sort((a, b) => a - b);
    heaters.sort((a, b) => a - b);
    const check = (r: number): boolean => {
        const m = houses.length;
        const n = heaters.length;
        let i = 0;
        let j = 0;
        while (i < m) {
            if (j >= n) {
                return false;
            }
            const mi = heaters[j] - r;
            const mx = heaters[j] + r;
            // 房屋位于当前供暖器左覆盖界左侧，直接判定该半径不可行
            if (houses[i] < mi) {
                return false;
            }
            // 房屋超过右覆盖界则切换下一个供暖器，否则已覆盖并检查下一房屋
            if (houses[i] > mx) {
                ++j;
            } else {
                ++i;
            }
        }
        return true;
    };
    let left = 0;
    let right = 1e9;
    // 二分答案定位最小加热半径
    while (left < right) {
        const mid = (left + right) >> 1;
        if (check(mid)) {
            right = mid;
        } else {
            left = mid + 1;
        }
    }
    return left;
}
