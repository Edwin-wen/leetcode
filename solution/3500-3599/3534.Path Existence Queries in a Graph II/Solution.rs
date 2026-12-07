// ============================================================================
// 3534. 针对图的路径存在性查询 II - 方法一：排序 + 二分倍增
// 【算法思路】
// 将节点按值 nums[i] 升序排序后，从值较小的节点出发，每一步贪心跳到差值不超过 maxDiff 且值最大的节点即可得到最短路径。
// 使用双指针从右向左扫描，求出每个节点 i 一步最远能跳到的节点 f[i][0] = j，再通过倍增递推 f[i][k] = f[f[i][k-1]][k-1] 预处理跳 2^k 步到达的节点。
// 查询 (i, j) 时先保证 nums[i] <= nums[j]：若 i == j 返回 0，若 nums[i] == nums[j] 返回 1；否则从高位到低位倍增跳跃，保持 nums[f[i][k]] < nums[j]，最后再跳一步检查是否到达 nums[j]。
// 【图示推演】
// 以 nums = [5, 3, 1, 9, 10], maxDiff = 2 为例，排序后值序列为 (1,2), (3,1), (5,0), (9,3), (10,4)：
// 1. 一步最远跳：f[2][0]=1 (1->3), f[1][0]=0 (3->5), f[0][0]=0 (5->5), f[3][0]=4 (9->10)
// 2. 查询 (0, 2) 交换为 (2, 0)：nums[2]=1 < nums[0]=5
//    倍增跳 2^0=1 步：i=2 -> f[2][0]=1 (nums[1]=3 < 5), d=1
//    再跳 1 步 f[1][0]=0 (nums[0]=5 >= 5) -> 答案为 d + 1 = 2
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，排序与倍增预处理 O(n log n)，单次查询 O(log n)。
// 空间复杂度：O(n log n)，用于存储倍增表 f。
// ============================================================================

impl Solution {
    pub fn path_existence_queries(
        n: i32,
        nums: Vec<i32>,
        max_diff: i32,
        queries: Vec<Vec<i32>>,
    ) -> Vec<i32> {
        let n = n as usize;
        let mut pairs = Vec::with_capacity(n);
        for (i, &x) in nums.iter().enumerate() {
            pairs.push((x, i));
        }
        pairs.sort_unstable();

        let m = 20;
        let mut f = vec![vec![0; m]; n];

        let mut r = n - 1;
        for l in (0..n).rev() {
            // 双指针回退 r 以满足差值不超过 max_diff
            while pairs[r].0 - pairs[l].0 > max_diff {
                r -= 1;
            }
            let (i, j) = (pairs[l].1, pairs[r].1);
            f[i][0] = j;
            for k in 1..m {
                // 倍增预处理 2^k 步跳跃目标
                f[i][k] = f[f[i][k - 1]][k - 1];
            }
        }

        let mut ans = Vec::with_capacity(queries.len());
        for q in queries {
            let (mut i, mut j) = (q[0] as usize, q[1] as usize);
            if nums[i] > nums[j] {
                std::mem::swap(&mut i, &mut j);
            }
            if i == j {
                ans.push(0);
                continue;
            }
            if nums[i] == nums[j] {
                ans.push(1);
                continue;
            }
            let mut d = 0;
            for k in (0..m).rev() {
                // 倍增逼近目标值 nums[j]，累加跳跃次数
                if nums[f[i][k]] < nums[j] {
                    d |= 1 << k;
                    i = f[i][k];
                }
            }
            // 验证最后一步能否到达或超过 nums[j]
            if nums[f[i][0]] < nums[j] {
                ans.push(-1);
            } else {
                ans.push(d + 1);
            }
        }
        ans
    }
}
