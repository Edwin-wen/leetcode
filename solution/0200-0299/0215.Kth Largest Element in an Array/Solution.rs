// ============================================================================
// 215. 数组中的第K个最大元素 - 方法一：快速选择（Hoare 划分）
//
// 【算法思路】
// 数组中第 k 个最大元素等价于升序排列后的第 n - k 个元素（0-based 下标）。
// 采用快速选择算法：每次选取区间中点元素 x 作为枢轴，用 Hoare 双指针将区间划分为「左半部分 <= x」和「右半部分 >= x」两段（边界在 j）。
// 若目标下标 k <= j，则仅递归左侧区间 [l, j]；否则递归右侧区间 [j + 1, r]，直到区间收缩为单元素。
//
// 【图示推演】
// 例：nums = [3, 2, 1, 5, 6, 4], k = 2 -> 目标升序下标 target = 6 - 2 = 4
//   初始 [0..5]: 枢轴 x = nums[2] = 1 -> 划分得 [1 | 2, 3, 5, 6, 4], j = 0 < 4 -> 搜右侧 [1..5]
//   区间 [1..5]: 枢轴 x = nums[3] = 5 -> 划分得 [2, 3, 4 | 6, 5], j = 3 < 4 -> 搜右侧 [4..5]
//   区间 [4..5]: 枢轴 x = 6 -> 划分得 [5 | 6], j = 4 == target -> 搜左侧 [4..4] 返回 5
//
// 【复杂度分析】
// 时间复杂度：期望 O(n)，每次划分平均排除约一半元素；最坏 O(n^2)。
// 空间复杂度：O(log n)，期望递归调用栈深度。
// ============================================================================

impl Solution {
    pub fn find_kth_largest(mut nums: Vec<i32>, k: i32) -> i32 {
        let len = nums.len();
        // 将第 k 大换算成升序 0-based 目标索引
        let k = len - k as usize;
        Self::quick_sort(&mut nums, 0, len - 1, k)
    }

    fn quick_sort(nums: &mut Vec<i32>, l: usize, r: usize, k: usize) -> i32 {
        if l == r {
            return nums[l];
        }

        let (mut i, mut j) = (l as isize - 1, r as isize + 1);
        // 取中点元素作枢轴进行 Hoare 双向扫描划分
        let x = nums[(l + r) / 2];

        while i < j {
            i += 1;
            while nums[i as usize] < x {
                i += 1;
            }

            j -= 1;
            while nums[j as usize] > x {
                j -= 1;
            }

            if i < j {
                nums.swap(i as usize, j as usize);
            }
        }

        let j = j as usize;
        // 依据分割点 j 与 k 的大小关系，仅递归包含目标的那一侧
        if j < k {
            Self::quick_sort(nums, j + 1, r, k)
        } else {
            Self::quick_sort(nums, l, j, k)
        }
    }
}
