// ============================================================================
// 1865. 找出和为指定值的下标对 - 方法一：哈希表维护 nums2 频次
//
// 【题目描述】
// 给你两个整数数组 nums1 和 nums2 ，请你实现一个支持下述两类查询的数据结构：
//
// - 累加 ，将一个正整数加到 nums2 中指定下标对应元素上。
//
// - 计数 ，统计满足 nums1[i] + nums2[j] 等于指定值的下标对 (i, j) 数目（0 且 0 ）。
//
// 实现 FindSumPairs 类：
//
// - FindSumPairs(int[] nums1, int[] nums2) 使用整数数组 nums1 和 nums2 初始化 FindSumPairs 对象。
//
// - void add(int index, int val) 将 val 加到 nums2[index] 上，即，执行 nums2[index] += val 。
//
// - int count(int tot) 返回满足 nums1[i] + nums2[j] == tot 的下标对 (i, j) 数目。
//
// 示例：
//
// 输入：
// ["FindSumPairs", "count", "add", "count", "count", "add", "add", "count"]
// [[[1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]], [7], [3, 2], [8], [4], [0, 1], [1, 1], [7]]
// 输出：
// [null, 8, null, 2, 1, null, null, 11]
//
// 解释：
// FindSumPairs findSumPairs = new FindSumPairs([1, 1, 2, 2, 2, 3], [1, 4, 5, 2, 5, 4]);
// findSumPairs.count(7); // 返回 8 ; 下标对 (2,2), (3,2), (4,2), (2,4), (3,4), (4,4) 满足 2 + 5 = 7 ，下标对 (5,1), (5,5) 满足 3 + 4 = 7
// findSumPairs.add(3, 2); // 此时 nums2 = [1,4,5,4,5,4]
// findSumPairs.count(8); // 返回 2 ；下标对 (5,2), (5,4) 满足 3 + 5 = 8
// findSumPairs.count(4); // 返回 1 ；下标对 (5,0) 满足 3 + 1 = 4
// findSumPairs.add(0, 1); // 此时 nums2 = [2,4,5,4,5,4]
// findSumPairs.add(1, 1); // 此时 nums2 = [2,5,5,4,5,4]
// findSumPairs.count(7); // 返回 11 ；下标对 (2,1), (2,2), (2,4), (3,1), (3,2), (3,4), (4,1), (4,2), (4,4) 满足 2 + 5 = 7 ，下标对 (5,3), (5,5) 满足 3 + 4 = 7
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// - 1
//
// - 0
//
// - 1
//
// - 1
//
// - 最多调用 add 和 count 函数各 1000 次
//
// 【算法思路】
// 1. 注意到 nums1 长度 <= 1000 而 nums2 长度 <= 10^5，因此用哈希表 cnt 维护较长数组 nums2 中各元素的出现频次。
// 2. add(index, val)：先将原值 nums2[index] 在 cnt 中的频次减 1，再更新 nums2[index] += val，最后将新值的频次加 1。
// 3. count(tot)：遍历较短的 nums1，累加 cnt[tot - x] 即为所有满足 nums1[i] + nums2[j] == tot 的下标对数目。
//
// 【图示推演】
// 以 nums1 = [1, 1, 2, 2, 2, 3], nums2 = [1, 4, 5, 2, 5, 4] 为例：
//   初始化：cnt = {1:1, 2:1, 4:2, 5:2}
//   count(7): 枚举 nums1 -> 1(cnt[6]=0)*2 + 2(cnt[5]=2)*3 + 3(cnt[4]=2)*1 = 8
//   add(3, 2): nums2[3] 从 2 变为 4 -> cnt[2]--, cnt[4]++ -> cnt={1:1, 2:0, 4:3, 5:2}
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(m)，add O(1)，count O(n)，其中 n = |nums1| <= 1000，m = |nums2|。
// - 空间复杂度：O(m)，哈希表存储 nums2 的元素频次。
// ============================================================================

use std::collections::HashMap;

struct FindSumPairs {
    nums1: Vec<i32>,
    nums2: Vec<i32>,
    cnt: HashMap<i32, i32>,
}

impl FindSumPairs {
    fn new(nums1: Vec<i32>, nums2: Vec<i32>) -> Self {
        let mut cnt = HashMap::new();
        for &x in &nums2 {
            // 初始化统计 nums2 各元素频次
            *cnt.entry(x).or_insert(0) += 1;
        }
        Self { nums1, nums2, cnt }
    }

    fn add(&mut self, index: i32, val: i32) {
        let i = index as usize;
        let old_val = self.nums2[i];
        // 扣减旧值频次（归零则移除）并增加新值频次
        *self.cnt.entry(old_val).or_insert(0) -= 1;
        if self.cnt[&old_val] == 0 {
            self.cnt.remove(&old_val);
        }

        self.nums2[i] += val;
        let new_val = self.nums2[i];
        *self.cnt.entry(new_val).or_insert(0) += 1;
    }

    fn count(&self, tot: i32) -> i32 {
        let mut ans = 0;
        for &x in &self.nums1 {
            let target = tot - x;
            // 遍历 nums1 累加补数频次
            if let Some(&c) = self.cnt.get(&target) {
                ans += c;
            }
        }
        ans
    }
}
