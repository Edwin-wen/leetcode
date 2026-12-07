// ============================================================================
// 3013. 将数组分成最小总代价的子数组 II - 方法一：滑动窗口 + 双有序集合
// 【题目描述】
// 给你一个下标从 0 开始长度为 n 的整数数组 nums 和两个 正 整数 k 和 dist 。
//
// 一个数组的 代价 是数组中的 第一个 元素。比方说，[1,2,3] 的代价为 1 ，[3,4,1] 的代价为 3 。
//
// 你需要将 nums 分割成 k 个 连续且互不相交 的子数组，满足 第二 个子数组与第 k 个子数组中第一个元素的下标距离 不超过 dist 。换句话说，如果你将 nums 分割成子数组 nums[0..(i_1 - 1)], nums[i_1..(i_2 - 1)], ..., nums[i_k-1..(n - 1)] ，那么它需要满足 i_k-1 - i_1 <= dist 。
//
// 请你返回这些子数组的 最小 总代价。
//
// 示例 1：
//
// 输入：nums = [1,3,2,6,4,2], k = 3, dist = 3
// 输出：5
// 解释：将数组分割成 3 个子数组的最优方案是：[1,3] ，[2,6,4] 和 [2] 。这是一个合法分割，因为 i_k-1 - i_1 等于 5 - 2 = 3 ，等于 dist 。总代价为 nums[0] + nums[2] + nums[5] ，也就是 1 + 2 + 2 = 5 。
// 5 是分割成 3 个子数组的最小总代价。
//
// 示例 2：
//
// 输入：nums = [10,1,2,2,2,1], k = 4, dist = 3
// 输出：15
// 解释：将数组分割成 4 个子数组的最优方案是：[10] ，[1] ，[2] 和 [2,2,1] 。这是一个合法分割，因为 i_k-1 - i_1 等于 3 - 1 = 2 ，小于 dist 。总代价为 nums[0] + nums[1] + nums[2] + nums[3] ，也就是 10 + 1 + 2 + 2 = 15 。
// 分割 [10] ，[1] ，[2,2,2] 和 [1] 不是一个合法分割，因为 i_k-1 和 i_1 的差为 5 - 1 = 4 ，大于 dist 。
// 15 是分割成 4 个子数组的最小总代价。
//
// 示例 3：
//
// 输入：nums = [10,8,18,9], k = 3, dist = 1
// 输出：36
// 解释：将数组分割成 3 个子数组的最优方案是：[10] ，[8] 和 [18,9] 。这是一个合法分割，因为 i_k-1 - i_1 等于 2 - 1 = 1 ，等于 dist 。总代价为 nums[0] + nums[1] + nums[2] ，也就是 10 + 8 + 18 = 36 。
// 分割 [10] ，[8,18] 和 [9] 不是一个合法分割，因为 i_k-1 和 i_1 的差为 3 - 1 = 2 ，大于 dist 。
// 36 是分割成 3 个子数组的最小总代价。
//
// 提示：
//
// - 3 <= n <= 10^5
//
// - 1 <= nums[i] <= 10^9
//
// - 3 <= k <= n
//
// - k - 2 <= dist <= n - 2
//
// 【算法思路】
// 第一个子数组的首元素固定为 nums[0]，其余 k - 1 个子数组的首元素必须全部落在长度为 dist + 1 的连续滑动窗口内，问题转化为求所有长度为 dist + 1 的窗口中最小的 k - 1 个元素之和的最小值。
// 维护两个有序集合 l 与 r：l 保存当前窗口中最小的 k - 1 个元素及其总和 s（含 nums[0]），r 保存窗口内其余元素；窗口右移时删除滑出元素、插入新元素，再通过 l2r / r2l 平衡 l 的大小恰为 k - 1。
// 【图示推演】
// 以 nums = [1, 3, 2, 6, 4, 2], k = 3 (需再选 2 个), dist = 3 (窗口大小 4) 为例：
//   初始窗口 [3, 2, 6, 4]：l = {2, 3}, r = {4, 6}, s = 1 + 2 + 3 = 6
//   右移加入 2、移除 3 -> 窗口 [2, 6, 4, 2]：l = {2, 2}, r = {4, 6}, s = 1 + 2 + 2 = 5
// 所有窗口最小代价 ans = 5。
// 【复杂度分析】
// 时间复杂度 O(n log(dist))，每个元素进出有序集合常数次；空间复杂度 O(dist)。
// ============================================================================

use std::collections::BTreeMap;

impl Solution {
    pub fn minimum_cost(nums: Vec<i32>, k: i32, dist: i32) -> i64 {
        let n = nums.len();
        let k = (k - 1) as usize;
        let dist = dist as usize;

        let mut l: BTreeMap<i32, i32> = BTreeMap::new();
        let mut r: BTreeMap<i32, i32> = BTreeMap::new();

        let mut s: i64 = nums[0] as i64;
        let mut size: usize = 0;

        for i in 1..=dist + 1 {
            s += nums[i] as i64;
            *l.entry(nums[i]).or_insert(0) += 1;
        }
        size = dist + 1;

        // 将初始窗口中多余的较大元素移至 r，保持 l 大小为 k
        while size > k {
            l2r(&mut l, &mut r, &mut s, &mut size);
        }

        let mut ans = s;

        for i in dist + 2..n {
            let x = nums[i - dist - 1];
            // 移除滑出窗口的左端元素并更新总和 s
            if let Some(v) = l.get_mut(&x) {
                *v -= 1;
                if *v == 0 {
                    l.remove(&x);
                }
                s -= x as i64;
                size -= 1;
            } else {
                let v = r.get_mut(&x).unwrap();
                *v -= 1;
                if *v == 0 {
                    r.remove(&x);
                }
            }

            let y = nums[i];
            let l_max = *l.iter().next_back().unwrap().0;
            // 按与 l 最大值的比较插入新元素并重新平衡两棵 BTreeMap
            if y < l_max {
                *l.entry(y).or_insert(0) += 1;
                size += 1;
                s += y as i64;
            } else {
                *r.entry(y).or_insert(0) += 1;
            }

            while size < k {
                r2l(&mut l, &mut r, &mut s, &mut size);
            }
            while size > k {
                l2r(&mut l, &mut r, &mut s, &mut size);
            }

            ans = ans.min(s);
        }

        ans
    }
}

fn l2r(l: &mut BTreeMap<i32, i32>, r: &mut BTreeMap<i32, i32>, s: &mut i64, size: &mut usize) {
    let x = *l.iter().next_back().unwrap().0;
    *s -= x as i64;

    if let Some(v) = l.get_mut(&x) {
        *v -= 1;
        if *v == 0 {
            l.remove(&x);
        }
    }

    *size -= 1;
    *r.entry(x).or_insert(0) += 1;
}

fn r2l(l: &mut BTreeMap<i32, i32>, r: &mut BTreeMap<i32, i32>, s: &mut i64, size: &mut usize) {
    let x = *r.iter().next().unwrap().0;

    if let Some(v) = r.get_mut(&x) {
        *v -= 1;
        if *v == 0 {
            r.remove(&x);
        }
    }

    *l.entry(x).or_insert(0) += 1;
    *s += x as i64;
    *size += 1;
}
