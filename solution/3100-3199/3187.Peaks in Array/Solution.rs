// ============================================================================
// 3187. 数组中的峰值 - 方法一：树状数组
//
// 【题目描述】
// 数组 arr 中 大于 前面和后面相邻元素的元素被称为 峰值 元素。
//
// 给你一个整数数组 nums 和一个二维整数数组 queries 。
//
// 你需要处理以下两种类型的操作：
//
// - queries[i] = [1, l_i, r_i] ，求出子数组 nums[l_i..r_i] 中 峰值 元素的数目。
//
// - queries[i] = [2, index_i, val_i] ，将 nums[index_i] 变为 val_i 。
//
// 请你返回一个数组 answer ，它依次包含每一个第一种操作的答案。
//
// 注意：
//
// - 子数组中 第一个 和 最后一个 元素都 不是 峰值元素。
//
// 示例 1：
//
// 输入：nums = [3,1,4,2,5], queries = [[2,3,4],[1,0,4]]
//
// 输出：[0]
//
// 解释：
//
// 第一个操作：我们将 nums[3] 变为 4 ，nums 变为 [3,1,4,4,5] 。
//
// 第二个操作：[3,1,4,4,5] 中峰值元素的数目为 0 。
//
// 示例 2：
//
// 输入：nums = [4,1,4,2,1,5], queries = [[2,2,4],[1,0,2],[1,0,4]]
//
// 输出：[0,1]
//
// 解释：
//
// 第一个操作：nums[2] 变为 4 ，它已经是 4 了，所以保持不变。
//
// 第二个操作：[4,1,4] 中峰值元素的数目为 0 。
//
// 第三个操作：第二个 4 是 [4,1,4,2,1] 中的峰值元素。
//
// 提示：
//
// - 3 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - queries[i][0] == 1 或者 queries[i][0] == 2
//
// - 对于所有的 i ，都有：
//
// - queries[i][0] == 1 ：0 <= queries[i][1] <= queries[i][2] <= nums.length - 1
//
// - queries[i][0] == 2 ：0 <= queries[i][1] <= nums.length - 1, 1 <= queries[i][2] <= 10^5
//
// 【算法思路】
// 将每个内部位置 i (0 < i < n - 1) 是否为峰值映射为 0/1 标记，使用树状数组维护前缀和，即可在 O(log n) 时间内完成单点修改与区间峰值计数。
// 对于查询 [1, l, r]：子数组首尾元素不能作为峰值，因此等价于查询树状数组区间 [l + 1, r - 1] 的和（若 l + 1 > r - 1 则为 0）。
// 对于修改 [2, idx, val]：修改 nums[idx] 只可能改变 idx - 1、idx、idx + 1 三个位置的峰值状态，因此先撤销这三处的旧峰值贡献，更新 nums[idx]，再重新加入这三处的新峰值贡献。
//
// 【图示推演】
// 以 nums = [4, 1, 4, 2, 1, 5] 为例：
//   初始峰值下标: i=2 (4 > 1 且 4 > 2) -> 树状数组 c 在位置 2 加 1
//   查询 [1, 0, 2]: 内部区间 [1, 1] -> query(1) - query(0) = 0
//   查询 [1, 0, 4]: 内部区间 [1, 3] -> query(3) - query(0) = 1
//   修改 nums[idx]: 先对 idx-1, idx, idx+1 撤销旧峰值，改值后再重算
//
// 【复杂度分析】
// 时间复杂度：O((n + q) log n)，空间复杂度：O(n)，其中 n 为数组长度，q 为查询次数。
// ============================================================================

impl Solution {
    pub fn count_of_peaks(mut nums: Vec<i32>, queries: Vec<Vec<i32>>) -> Vec<i32> {
        struct BinaryIndexedTree {
            n: usize,
            c: Vec<i32>,
        }

        impl BinaryIndexedTree {
            fn new(n: usize) -> Self {
                Self {
                    n,
                    c: vec![0; n + 1],
                }
            }

            fn update(&mut self, mut x: usize, delta: i32) {
                while x <= self.n {
                    self.c[x] += delta;
                    x += x & (!x + 1);
                }
            }

            fn query(&self, mut x: usize) -> i32 {
                let mut s = 0;
                while x > 0 {
                    s += self.c[x];
                    x &= x - 1;
                }
                s
            }
        }

        let n = nums.len();
        let mut tree = BinaryIndexedTree::new(n - 1);

        let mut update = |i: usize, val: i32, nums: &Vec<i32>, tree: &mut BinaryIndexedTree| {
            if i == 0 || i >= n - 1 {
                return;
            }
            // 若位置 i 为峰值则在树状数组中更新增量 val
            if nums[i - 1] < nums[i] && nums[i] > nums[i + 1] {
                tree.update(i, val);
            }
        };

        for i in 1..n - 1 {
            update(i, 1, &nums, &mut tree);
        }

        let mut ans = Vec::new();
        for q in queries {
            if q[0] == 1 {
                let l = (q[1] + 1).max(1) as usize;
                let r = (q[2] - 1).max(0) as usize;
                if l > r {
                    ans.push(0);
                } else {
                    // 查询子数组内部区间 [l, r] 的峰值数量
                    ans.push(tree.query(r) - tree.query(l - 1));
                }
            } else {
                let idx = q[1] as usize;
                let val = q[2];
                let left = if idx > 0 { idx - 1 } else { 0 };
                let right = usize::min(idx + 1, n - 1);
                for i in left..=right {
                    // 修改前先撤销受影响邻域的旧峰值贡献
                    update(i, -1, &nums, &mut tree);
                }
                nums[idx] = val;
                for i in left..=right {
                    // 修改后重新统计受影响邻域的新峰值贡献
                    update(i, 1, &nums, &mut tree);
                }
            }
        }

        ans
    }
}
