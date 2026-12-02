// ============================================================================
// 2009. 使数组连续的最少操作数 - 方法一：排序 + 去重 + 二分查找
//
// 【算法思路】
// 最终连续数组长度固定为 n，元素互不相同且极差为 n - 1，因此重复元素必须被替换；先对 nums 排序并去重，得到 m 个严格递增元素。
// 枚举去重后的 nums[i] 作为目标连续区间的左端点，则右端点上限为 nums[i] + n - 1。
// 通过二分查找定位第一个大于 nums[i] + n - 1 的下标 j，区间 [i, j) 内共有 j - i 个元素可原样保留，所需操作数为 n - (j - i)，取最小值即可。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 5, 6] (n = 5) 为例，去重排序后仍为 [1, 2, 3, 5, 6]：
//   i=0(1): 上限 1+4=5 -> j=4(值6), 保留 4 个 -> 操作数 5-4 = 1
//   i=1(2): 上限 2+4=6 -> j=5(越界), 保留 4 个 -> 操作数 5-4 = 1
//   最少操作数 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度。
// 空间复杂度：O(log n) 或 O(n)（取决于原地去重或集合去重）。
// ============================================================================

use std::collections::BTreeSet;

impl Solution {
    #[allow(dead_code)]
    pub fn min_operations(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        // 利用 BTreeSet 完成排序与去重
        let nums = nums.into_iter().collect::<BTreeSet<i32>>();

        let m = nums.len();
        let nums = nums.into_iter().collect::<Vec<i32>>();

        let mut ans = n;

        for i in 0..m {
            // 二分查找首个 >= nums[i] + n 的下标 j（等价于 > nums[i] + n - 1）
            let j = match nums.binary_search(&(nums[i] + (n as i32))) {
                Ok(idx) => idx,
                Err(idx) => idx,
            };
            // 保留窗口内 j - i 个元素，更新最少替换次数
            ans = std::cmp::min(ans, n - (j - i));
        }

        ans as i32
    }
}
