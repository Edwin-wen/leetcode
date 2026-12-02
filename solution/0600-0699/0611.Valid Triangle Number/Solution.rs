// ============================================================================
// 611. 有效三角形的个数 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 将数组升序排列后，若选定三条边满足 a <= b <= c，则 a + c > b 与 b + c > a 必然成立，只需检验 a + b > c。
// 双重循环枚举前两条边 nums[i] 与 nums[j]，在区间 [j + 1, n - 1] 内二分查找首个大于等于 nums[i] + nums[j] 的位置，其左侧下标 k 均满足条件，累加合法第三边个数。
//
// 【图示推演】
// nums = [2, 2, 3, 4] (已排序)
//   i=0(2), j=1(2): sum=4, 在 [2,3] 中找 <4 的边界 -> 下标 2(3), 个数 1: (2,2,3)
//   i=0(2), j=2(3): sum=5, 在 [3,3] 中找 <5 的边界 -> 下标 3(4), 个数 1: (2,3,4)
//   i=1(2), j=2(3): sum=5, 在 [3,3] 中找 <5 的边界 -> 下标 3(4), 个数 1: (2,3,4)
// 累计总数 = 3
//
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为数组长度。
//
// 【语言实现说明】
// Rust 版本在固定 i、j 后使用手写二分查找定位首个 >= sum 的下标，并通过 saturating_sub 安全处理数组长度小于 2 的边界。
// ============================================================================

impl Solution {
    pub fn triangle_number(mut nums: Vec<i32>) -> i32 {
        // 原地升序排序以利用单调性进行二分
        nums.sort();
        let n = nums.len();
        let mut ans = 0;
        for i in 0..n.saturating_sub(2) {
            for j in i + 1..n.saturating_sub(1) {
                let sum = nums[i] + nums[j];
                let mut left = j + 1;
                let mut right = n;
                // 二分查找区间 [j + 1, n) 中首个大于等于 sum 的位置
                while left < right {
                    let mid = (left + right) / 2;
                    if nums[mid] < sum {
                        left = mid + 1;
                    } else {
                        right = mid;
                    }
                }
                // 存在合法第三边时累加区间长度 (left - 1 - j)
                if left > j + 1 {
                    ans += (left - 1 - j) as i32;
                }
            }
        }
        ans
    }
}
