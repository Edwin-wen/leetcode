// ============================================================================
// 4013. 按奇偶比统计子数组 II - 方法一：前缀和 + 树状数组
// 【算法思路】
// 条件 y > 0 且 x/y <= a/b 等价于 a*y - b*x >= 0（全偶数子数组 y=0 时该式为 -b*x < 0 自动排除）。将奇数映射为 +a、偶数映射为 -b，问题转化为统计前缀和满足 s[L] <= s[R] (L < R) 的下标对数。
// 对前缀和数组 s 离散化后，从左到右遍历 s，用树状数组查询已出现且不超过当前离散排名 x 的个数并累加，再将 x 插入树状数组。
// 【图示推演】
// nums = [1, 2, 1, 2], a = 3, b = 2 -> 映射 arr = [+3, -2, +3, -2]
// 前缀和 s = [0, 3, 1, 4, 2] -> 离散化排名: 0->1, 1->2, 2->3, 3->4, 4->5
// 遍历 s: 0(查<=1得0), 3(查<=4得1), 1(查<=2得1), 4(查<=5得3), 2(查<=3得2)
// 累计答案 = 0 + 1 + 1 + 3 + 2 = 7
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================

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

impl Solution {
    pub fn count_ratio_subarrays(nums: Vec<i32>, a: i32, b: i32) -> i64 {
        let n = nums.len();

        let mut s = vec![0i64; n + 1];

        for i in 0..n {
            // 奇数记为 +a、偶数记为 -b，构建前缀和数组
            s[i + 1] = s[i]
                + if nums[i] % 2 == 1 {
                    a as i64
                } else {
                    -(b as i64)
                };
        }

        let mut st = s.clone();
        st.sort_unstable();
        st.dedup();

        let mut bit = BinaryIndexedTree::new(st.len() + 1);

        let mut ans = 0i64;

        for v in s {
            // 二分定位前缀和 v 的离散化排名（1-based）
            let x = match st.binary_search(&v) {
                Ok(i) => i,
                Err(i) => i,
            } + 1;

            // 查询左侧满足 s[L] <= s[R] 的前缀数量并插入当前值
            ans += bit.query(x) as i64;
            bit.update(x, 1);
        }

        ans
    }
}
