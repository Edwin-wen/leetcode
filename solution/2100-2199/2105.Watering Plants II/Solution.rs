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

impl Solution {
    pub fn minimum_refill(plants: Vec<i32>, capacity_a: i32, capacity_b: i32) -> i32 {
        let mut a = capacity_a;
        let mut b = capacity_b;
        let mut ans = 0;
        let mut i = 0;
        let mut j = plants.len() - 1;

        while i < j {
            // Alice 水量不足时灌满水罐
            if a < plants[i] {
                ans += 1;
                a = capacity_a;
            }
            a -= plants[i];

            // Bob 水量不足时灌满水罐
            if b < plants[j] {
                ans += 1;
                b = capacity_b;
            }
            b -= plants[j];

            i += 1;
            j -= 1;
        }

        // 两指针相遇时检查水量较多者是否足以浇灌最后一株
        if i == j && a.max(b) < plants[i] {
            ans += 1;
        }

        ans
    }
}
