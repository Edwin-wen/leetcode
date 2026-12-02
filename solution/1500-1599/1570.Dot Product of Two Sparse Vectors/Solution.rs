// ============================================================================
// 1570. 两个稀疏向量的点积 - 方法一：哈希表
// 【算法思路】
// 1. 稀疏向量中绝大多数元素为 0，构造时仅将非零元素以「下标 -> 值」存入哈希表 d。
// 2. 计算点积时，比较两个哈希表的大小，总是遍历非零项更少的表 a，查询表 b 中是否存在相同下标。
// 3. 若存在则将两值乘积累加到结果中，跳过所有至少一侧为 0 的位置。
// 【图示推演】
// 以 nums1 = [1, 0, 0, 2, 3], nums2 = [0, 3, 0, 4, 0] 为例：
//   v1.d = {0:1, 3:2, 4:3} (len=3), v2.d = {1:3, 3:4} (len=2)
//   遍历较短的 v2.d：下标 1 不在 v1.d；下标 3 命中 -> ans += 4 * 2 = 8
//   返回点积 8
// 【复杂度分析】
// 时间复杂度：构造 O(n)，点积 O(min(L1, L2))；空间复杂度：O(L)，其中 L 为非零元素个数。
// ============================================================================

use std::collections::HashMap;

#[derive(Clone)]
struct SparseVector {
    d: HashMap<usize, i32>,
}

impl SparseVector {
    fn new(nums: Vec<i32>) -> Self {
        let mut d = HashMap::new();
        for (i, &x) in nums.iter().enumerate() {
            // 仅将非零项插入哈希表
            if x != 0 {
                d.insert(i, x);
            }
        }
        SparseVector { d }
    }

    fn dot_product(&self, vec: SparseVector) -> i32 {
        let (a, b) = (&self.d, &vec.d);
        let mut ans = 0;

        // 保证遍历长度更小的哈希表
        if a.len() > b.len() {
            return vec.dot_product(self.clone());
        }

        for (&i, &x) in a.iter() {
            // 若另一向量同下标存在非零值则累加乘积
            if let Some(&y) = b.get(&i) {
                ans += x * y;
            }
        }

        ans
    }
}
