// ============================================================================
// 2644. 找出可整除性得分最大的整数 - 方法一：枚举
// 【算法思路】
// 遍历 divisors 中的每个除数 div，扫描 nums 统计能被 div 整除的元素个数 cnt。
// 维护全局最大得分 mx 与对应除数 ans：若 cnt > mx 则同时更新 mx 和 ans；若 cnt == mx 则取较小的除数 ans = min(ans, div)。
// 【图示推演】
// nums = [2, 9, 15, 50], divisors = [5, 3, 7, 2]：
//   div=5 -> 15,50 可整除 -> cnt=2 -> mx=2, ans=5
//   div=3 -> 9,15  可整除 -> cnt=2 == mx -> ans=min(5,3)=3
//   div=7 -> 0 个  可整除 -> cnt=0 < mx  -> 不变
//   div=2 -> 2,50  可整除 -> cnt=2 == mx -> ans=min(3,2)=2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m、n 分别为 nums 和 divisors 的长度。
// 空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn max_div_score(nums: Vec<i32>, divisors: Vec<i32>) -> i32 {
        let mut ans = divisors[0];
        let mut mx = 0;

        for &div in &divisors {
            let mut cnt = 0;

            for &n in &nums {
                // 统计能被 div 整除的元素个数
                if n % div == 0 {
                    cnt += 1;
                }
            }

            // 得分更高，或得分相同且除数更小时更新答案
            if cnt > mx || (cnt >= mx && div < ans) {
                mx = cnt;
                // 记录当前最优除数
                ans = div;
            }
        }

        ans
    }
}
