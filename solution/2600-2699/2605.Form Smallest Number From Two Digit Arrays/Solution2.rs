// ============================================================================
// 2605. 从两个数字数组里生成最小数字 - 方法二：哈希表或数组 + 枚举
// 【算法思路】
// 分别用布尔数组、位集或哈希表记录 nums1 与 nums2 中出现过的数字。
// 从小到大枚举数字 i = 1..9：若 i 同时在两数组中出现，则它就是最小的公共一位数，直接返回；
// 同时顺便记录两数组各自首次出现的最小数字 a 和 b，若无公共数字则返回 min(10*a + b, 10*b + a)。
// 【图示推演】
// nums1 = [4, 1, 3] -> s1 = {1, 3, 4}；nums2 = [5, 7] -> s2 = {5, 7}
//   i=1: 仅在 s1，记录 a=1
//   i=5: 仅在 s2，记录 b=5
//   遍历 1..9 无交集 -> 拼接 min(15, 51) = 15
// 【复杂度分析】
// 时间复杂度：O(m + n + C)，其中 C = 10 为数字范围。
// 空间复杂度：O(C)。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_number(nums1: Vec<i32>, nums2: Vec<i32>) -> i32 {
        // 使用哈希表分别记录两数组出现的数字
        let mut h1: HashMap<i32, bool> = HashMap::new();

        for &n in &nums1 {
            h1.insert(n, true);
        }

        let mut h2: HashMap<i32, bool> = HashMap::new();
        for &n in &nums2 {
            h2.insert(n, true);
        }

        let mut a = 0;
        let mut b = 0;
        for i in 1..10 {
            // 从小到大枚举 1~9，首个公共数字即为最优一位数
            if h1.contains_key(&i) && h2.contains_key(&i) {
                return i;
            }

            if a == 0 && h1.contains_key(&i) {
                a = i;
            }

            if b == 0 && h2.contains_key(&i) {
                b = i;
            }
        }

        // 无公共数字时用两数组最小值拼接最小两位数
        std::cmp::min(a * 10 + b, b * 10 + a)
    }
}
