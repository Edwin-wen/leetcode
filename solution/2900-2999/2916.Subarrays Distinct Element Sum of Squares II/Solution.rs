// ============================================================================
// 2916. 子数组不同元素数目的平方和 II - 方法一：线段树 + 哈希表
//
// 【题目描述】
// 给你一个下标从 0 开始的整数数组 nums 。
//
// 定义 nums 一个子数组的 不同计数 值如下：
//
// - 令 nums[i..j] 表示 nums 中所有下标在 i 到 j 范围内的元素构成的子数组（满足 0 <= i <= j < nums.length ），那么我们称子数组 nums[i..j] 中不同值的数目为 nums[i..j] 的不同计数。
//
// 请你返回 nums 中所有子数组的 不同计数 的 平方 和。
//
// 由于答案可能会很大，请你将它对 10^9 + 7 取余 后返回。
//
// 子数组指的是一个数组里面一段连续 非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,2,1]
// 输出：15
// 解释：六个子数组分别为：
// [1]: 1 个互不相同的元素。
// [2]: 1 个互不相同的元素。
// [1]: 1 个互不相同的元素。
// [1,2]: 2 个互不相同的元素。
// [2,1]: 2 个互不相同的元素。
// [1,2,1]: 2 个互不相同的元素。
// 所有不同计数的平方和为 1^2 + 1^2 + 1^2 + 2^2 + 2^2 + 2^2 = 15 。
//
// 示例 2：
//
// 输入：nums = [2,2]
// 输出：3
// 解释：三个子数组分别为：
// [2]: 1 个互不相同的元素。
// [2]: 1 个互不相同的元素。
// [2,2]: 1 个互不相同的元素。
// 所有不同计数的平方和为 1^2 + 1^2 + 1^2 = 3 。
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^5
//
// 【算法思路】
// 从左到右扫描右端点 i，用哈希表 last 记录每个值上次出现的下标 p（首次出现为 -1）。对于所有左端点 l in [p + 1, i]，子数组 nums[l..i] 的不同元素个数 f(l) 均增加 1。
// 用带懒标记的线段树维护每个左端点的不同计数和 sum 及平方和 sumSq：当区间内所有值整体加 v 时，由 (x + v)^2 = x^2 + 2vx + v^2 可 O(1) 更新节点 sumSq 与 sum；每次更新区间 [p + 1, i] 后，根节点 tr[1].sumSq 即为以 i 结尾的所有子数组的贡献。
//
// 【图示推演】
// 以 nums = [1, 2, 1] 为例，f[l] 表示当前以 i 结尾的子数组 [l..i] 不同计数：
//   i=0 (x=1, p=-1): 区间 [0, 0] +1 -> f = [1, 0, 0], sumSq = 1, ans = 1
//   i=1 (x=2, p=-1): 区间 [0, 1] +1 -> f = [2, 1, 0], sumSq = 4+1 = 5, ans = 6
//   i=2 (x=1, p=0):  区间 [1, 2] +1 -> f = [2, 2, 1], sumSq = 4+4+1 = 9, ans = 15
//   最终返回 15
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组长度，每次右端点移动执行一次线段树区间加操作。
// 空间复杂度：O(n)，线段树数组占 4n 空间，哈希表占 O(n) 空间。
// ============================================================================

use std::collections::HashMap;

const MOD: i64 = 1_000_000_007;

#[derive(Clone, Copy)]
struct Node {
    l: i32,
    r: i32,
    sum: i64,
    sum_sq: i64,
    lazy: i32,
}

struct SegmentTree {
    tr: Vec<Node>,
}

impl SegmentTree {
    fn new(n: i32) -> Self {
        let mut st = Self {
            tr: vec![
                Node {
                    l: 0,
                    r: 0,
                    sum: 0,
                    sum_sq: 0,
                    lazy: 0,
                };
                (n as usize) << 2
            ],
        };
        st.build(1, 0, n - 1);
        st
    }

    fn build(&mut self, u: usize, l: i32, r: i32) {
        self.tr[u].l = l;
        self.tr[u].r = r;
        if l == r {
            return;
        }
        let mid = (l + r) >> 1;
        self.build(u << 1, l, mid);
        self.build(u << 1 | 1, mid + 1, r);
    }

    fn apply(&mut self, u: usize, v: i32) {
        let len = (self.tr[u].r - self.tr[u].l + 1) as i64;
        let add = v as i64;
        // 根据 (x+v)^2 = x^2 + 2vx + v^2 同步更新区间平方和
        self.tr[u].sum_sq += 2 * add * self.tr[u].sum + add * add * len;
        // 同步更新区间和并累加懒标记
        self.tr[u].sum += add * len;
        self.tr[u].lazy += v;
    }

    fn pushdown(&mut self, u: usize) {
        if self.tr[u].lazy != 0 {
            let lazy = self.tr[u].lazy;
            self.apply(u << 1, lazy);
            self.apply(u << 1 | 1, lazy);
            self.tr[u].lazy = 0;
        }
    }

    fn pushup(&mut self, u: usize) {
        self.tr[u].sum = self.tr[u << 1].sum + self.tr[u << 1 | 1].sum;
        self.tr[u].sum_sq = self.tr[u << 1].sum_sq + self.tr[u << 1 | 1].sum_sq;
    }

    fn modify(&mut self, u: usize, l: i32, r: i32, v: i32) {
        if self.tr[u].l >= l && self.tr[u].r <= r {
            self.apply(u, v);
            return;
        }
        self.pushdown(u);
        let mid = (self.tr[u].l + self.tr[u].r) >> 1;
        if l <= mid {
            self.modify(u << 1, l, r, v);
        }
        if r > mid {
            self.modify(u << 1 | 1, l, r, v);
        }
        self.pushup(u);
    }
}

impl Solution {
    pub fn sum_counts(nums: Vec<i32>) -> i32 {
        let n = nums.len() as i32;
        let mut st = SegmentTree::new(n);
        let mut last = HashMap::new();
        let mut ans = 0_i64;
        for (i, &x) in nums.iter().enumerate() {
            let p = *last.get(&x).unwrap_or(&-1);
            // 将左端点区间 [p+1, i] 的不同元素计数整体加 1
            st.modify(1, p + 1, i as i32, 1);
            last.insert(x, i as i32);
            // 累加当前以 i 结尾的所有子数组的平方和贡献并取模
            ans = (ans + st.tr[1].sum_sq) % MOD;
        }
        ans as i32
    }
}
