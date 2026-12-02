// ============================================================================
// 1095. 山脉数组中查找目标值 - 方法一：二分查找
//
// 【算法思路】
// 山脉数组先严格递增至唯一峰顶，随后严格递减，且要求调用 get 的次数不超过 100 次，必须使用二分查找。
// 第一步二分比较 get(mid) 与 get(mid + 1) 定位峰顶下标 l；第二步先在左半递增区间 [0, l] 二分查找 target，若未找到再在右半递减区间 [l + 1, n - 1] 二分查找，保证返回最小下标。
//
// 【图示推演】
// mountainArr = [1, 2, 3, 4, 5, 3, 1], target = 3
// 1) 找峰顶：l=0, r=6 -> mid=3(4 < 5) 峰在右 -> 最终收敛到 l=4 (值 5)
// 2) 左半递增段 [0, 4] 二分找 3：找到下标 2
// 因左侧已找到最小下标 2，直接返回 2（不再查右侧的下标 5）
//
// 【复杂度分析】
// 时间复杂度 O(log n)，空间复杂度 O(1)，其中 n 为山脉数组长度。
//
// 【语言实现说明】
// 右半段搜索范围从峰顶 l 开始（即 [l, n - 1]），由于左侧未命中已排除峰顶等于 target 的情况，因此与 [l + 1, n - 1] 等价。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn find_in_mountain_array(target: i32, mountain_arr: &MountainArray) -> i32 {
        let n = mountain_arr.length();

        // First find the maximum element in the array
        let mut l = 0;
        let mut r = n - 1;

        // 二分定位山脉数组的峰顶下标 l
        while l < r {
            let mid = (l + r) >> 1;
            if mountain_arr.get(mid) > mountain_arr.get(mid + 1) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        // 先在左半升序区间 [0, l] 二分查找 target，未果再搜右半降序区间
        let left = Self::binary_search(mountain_arr, 0, l, 1, target);

        if left == -1 {
            Self::binary_search(mountain_arr, l, n - 1, -1, target)
        } else {
            left
        }
    }

    #[allow(dead_code)]
    fn binary_search(m: &MountainArray, mut l: i32, mut r: i32, k: i32, target: i32) -> i32 {
        let n = m.length();

        // 通过符号系数 k (1 或 -1) 将升╱降序判断统一为同向单调二分
        while l < r {
            let mid = (l + r) >> 1;
            if k * m.get(mid) >= k * target {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        if m.get(l) == target {
            l
        } else {
            -1
        }
    }
}
