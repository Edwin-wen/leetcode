// ============================================================================
// 3356. 零数组变换 II - 方法一：二分答案 + 差分数组
// 【算法思路】
// 处理的查询前缀越长，每个位置可减少的总量越大，能否变为零数组具有单调性，因此可对最小查询数 k 进行二分查找（范围 [0, m]）。
// 对于给定 k，用差分数组 d 累加前 k 个查询 [l, r, val] 的区间减量（d[l] += val, d[r+1] -= val）。
// 再求前缀和 s，检查是否所有下标均满足 nums[i] <= s；若二分结束 l > m 说明无解返回 -1，否则返回 l。
// 【图示推演】
// 示例：nums = [2, 0, 2], queries = [[0,2,1],[0,2,1],[1,1,3]]
// 二分 k = 1：差分前缀和 [1, 1, 1]，nums[0]=2 > 1 不可行 -> l = 2
// 二分 k = 2：差分前缀和 [2, 2, 2]，满足 2<=2, 0<=2, 2<=2 可行 -> r = 2
// 收敛 l = r = 2，返回 2
// 【复杂度分析】
// 时间复杂度：O((n + m) log m)，二分 O(log m) 次，每次差分检验耗时 O(n + m)。
// 空间复杂度：O(n)，差分数组 d 的空间开销。
// ============================================================================

impl Solution {
    pub fn min_zero_array(nums: Vec<i32>, queries: Vec<Vec<i32>>) -> i32 {
        let n = nums.len();
        let m = queries.len();
        let mut d: Vec<i64> = vec![0; n + 1];
        let (mut l, mut r) = (0_usize, m + 1);

        let check = |k: usize, d: &mut Vec<i64>| -> bool {
            d.fill(0);
            for i in 0..k {
                let (l, r, val) = (
                    queries[i][0] as usize,
                    queries[i][1] as usize,
                    queries[i][2] as i64,
                );
                // 差分数组累加前 k 个查询提供的区间最大减少量
                d[l] += val;
                d[r + 1] -= val;
            }
            let mut s: i64 = 0;
            for i in 0..n {
                s += d[i];
                // 检查前缀和 s 是否足以将 nums[i] 归零
                if nums[i] as i64 > s {
                    return false;
                }
            }
            true
        };

        while l < r {
            let mid = (l + r) >> 1;
            // 二分查找最小的合法查询数 k
            if check(mid, &mut d) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        if l > m {
            -1
        } else {
            l as i32
        }
    }
}
