// clang-format off
// ============================================================================
// 2105. 给植物浇水 II - 方法一：双指针 + 模拟
//
// 【算法思路】
// 1. 维护 Alice 和 Bob 的当前水量 a = capacityA、b = capacityB，以及相向移动的双指针 i = 0、j = n - 1。
// 2. 当 i < j 时，两人分别检查当前水量是否足够浇灌 plants[i] 和 plants[j]：若不足则先灌满（ans++，水量重置为满容量），再扣除对应水量，指针同时向中间移动。
// 3. 若循环结束时 i == j（数组长度为奇数），最后中间一株由当前水量较多者（相等时由 Alice）浇灌，只需判断 max(a, b) < plants[i]，不足则再灌满一次。
//
// 【图示推演】
// plants = [2, 2, 3, 3], capacityA = 5, capacityB = 5
//   i=0, j=3: a=5>=2 -> a=3; b=5>=3 -> b=2  (ans=0)
//   i=1, j=2: a=3>=2 -> a=1; b=2<3 -> 灌满 b=5-3=2 (ans=1)
//   循环结束 i=2 > j=1 -> 返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，双指针共同遍历每株植物一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int a = capacityA, b = capacityB;
        int ans = 0;
        int i = 0, j = plants.length - 1;
        for (; i < j; ++i, --j) {
            // Alice 浇水前检查水量，不足则灌满
            if (a < plants[i]) {
                ++ans;
                a = capacityA;
            }
            a -= plants[i];
            // Bob 浇水前检查水量，不足则灌满
            if (b < plants[j]) {
                ++ans;
                b = capacityB;
            }
            b -= plants[j];
        }
        // 相遇于中间位置时，若两人最大水量仍不足则再灌满一次
        ans += i == j && Math.max(a, b) < plants[i] ? 1 : 0;
        return ans;
    }
}