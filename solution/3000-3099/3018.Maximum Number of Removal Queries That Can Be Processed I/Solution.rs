// ============================================================================
// 3018. 可处理的最大删除操作数 I - 方法一：区间动态规划
// 【算法思路】
// 由于每次操作只能删除当前数组的首元素或尾元素，任意时刻尚未被删除的元素必然构成原数组的一个连续区间 [i, j]。
// 定义 f[i][j] 表示当剩余区间为 [i, j] 时最多已处理的查询数：它可由删去左端 nums[i - 1]（从 f[i - 1][j] 转移）或删去右端 nums[j + 1]（从 f[i][j + 1] 转移）得到；若已达 m 则直接返回 m，否则最终尝试用单元素区间 [i, i] 再匹配一次查询。
// 【图示推演】
// 以 nums = [1, 2, 3], queries = [1, 2, 3] 为例：
//   初始 f[0][2] = 0
//   删左端 nums[0]=1 >= queries[0]=1 -> f[1][2] = 1
//   删左端 nums[1]=2 >= queries[1]=2 -> f[2][2] = 2
//   收尾单元素 nums[2]=3 >= queries[2]=3 -> ans = 2 + 1 = 3。
// 【复杂度分析】
// 时间复杂度 O(n^2)，枚举所有区间 [i, j]；空间复杂度 O(n^2)。
// ============================================================================

impl Solution {
    pub fn maximum_processable_queries(nums: Vec<i32>, queries: Vec<i32>) -> i32 {
        let n = nums.len();
        let m = queries.len();
        let mut f = vec![vec![0; n]; n];

        for i in 0..n {
            for j in (i..n).rev() {
                if i > 0 {
                    let idx = f[i - 1][j] as usize;
                    // 尝试由删除左端元素 nums[i - 1] 从 f[i - 1][j] 转移
                    if idx < m {
                        f[i][j] = f[i][j]
                            .max(f[i - 1][j] + if nums[i - 1] >= queries[idx] { 1 } else { 0 });
                    }
                }
                if j + 1 < n {
                    let idx = f[i][j + 1] as usize;
                    // 尝试由删除右端元素 nums[j + 1] 从 f[i][j + 1] 转移
                    if idx < m {
                        f[i][j] = f[i][j]
                            .max(f[i][j + 1] + if nums[j + 1] >= queries[idx] { 1 } else { 0 });
                    }
                }
                if f[i][j] as usize == m {
                    return m as i32;
                }
            }
        }

        let mut ans = 0;
        for i in 0..n {
            let idx = f[i][i] as usize;
            // 枚举最后剩余的单元素区间 [i, i]，尝试再处理一个查询
            if idx < m {
                ans = ans.max(f[i][i] + if nums[i] >= queries[idx] { 1 } else { 0 });
            } else {
                ans = ans.max(f[i][i]);
            }
        }

        ans
    }
}
