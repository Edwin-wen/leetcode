// clang-format off
// ============================================================================
// 475. 供暖器 - 方法一：排序 + 二分答案 + 双指针验证
//
// 【题目描述】
// 冬季已经来临。 你的任务是设计一个有固定加热半径的供暖器向所有房屋供暖。
//
// 在加热器的加热半径范围内的每个房屋都可以获得供暖。
//
// 现在，给出位于一条水平线上的房屋 houses 和供暖器 heaters 的位置，请你找出并返回可以覆盖所有房屋的最小加热半径。
//
// 注意：所有供暖器 heaters 都遵循你的半径标准，加热的半径也一样。
//
// 示例 1:
//
// 输入: houses = [1,2,3], heaters = [2]
// 输出: 1
// 解释: 仅在位置 2 上有一个供暖器。如果我们将加热半径设为 1，那么所有房屋就都能得到供暖。
//
// 示例 2:
//
// 输入: houses = [1,2,3,4], heaters = [1,4]
// 输出: 1
// 解释: 在位置 1, 4 上有两个供暖器。我们需要将加热半径设为 1，这样所有房屋就都能得到供暖。
//
// 示例 3：
//
// 输入：houses = [1,5], heaters = [2]
// 输出：3
//
// 提示：
//
// - 1 <= houses.length, heaters.length <= 3 * 10^4
//
// - 1 <= houses[i], heaters[i] <= 10^9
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
// clang-format on

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        // 排序房屋和供暖器位置数组
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int left = 0, right = (int) 1e9;
        while (left < right) {
            // 二分搜索最小可行加热半径
            int mid = (left + right) >> 1;
            if (check(houses, heaters, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean check(int[] houses, int[] heaters, int r) {
        int m = houses.length, n = heaters.length;
        int i = 0, j = 0;
        while (i < m) {
            if (j >= n) {
                return false;
            }
            int mi = heaters[j] - r;
            int mx = heaters[j] + r;
            // 当前房屋落在了当前供暖器覆盖范围左侧，不可能再被覆盖
            if (houses[i] < mi) {
                return false;
            }
            // 当前房屋在覆盖范围右侧，尝试右移使用下一个供暖器
            if (houses[i] > mx) {
                ++j;
            } else {
                ++i;
            }
        }
        return true;
    }
}
