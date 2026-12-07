// ============================================================================
// 1095. 山脉数组中查找目标值 - 方法一：二分查找
//
// 【题目描述】
// （这是一个 交互式问题 ）
//
// 你可以将一个数组 arr 称为 山脉数组 当且仅当：
//
// - arr.length >= 3
//
// - 存在一些 0 < i < arr.length - 1 的 i 使得：
//
// - arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
//
// - arr[i] > arr[i + 1] > ... > arr[arr.length - 1]
//
// 给定一个山脉数组 mountainArr ，返回 最小 的 index 使得 mountainArr.get(index) == target。如果不存在这样的 index，返回 -1 。
//
// 你无法直接访问山脉数组。你只能使用 MountainArray 接口来访问数组：
//
// - MountainArray.get(k) 返回数组中下标为 k 的元素（从 0 开始）。
//
// - MountainArray.length() 返回数组的长度。
//
// 调用 MountainArray.get 超过 100 次的提交会被判定为错误答案。此外，任何试图绕过在线评测的解决方案都将导致取消资格。
//
// 示例 1：
//
// 输入：mountainArr = [1,2,3,4,5,3,1], target = 3
// 输出：2
// 解释：3 在数组中出现了两次，下标分别为 2 和 5，我们返回最小的下标 2。
//
// 示例 2：
//
// 输入：mountainArr = [0,1,2,4,2,1], target = 3
// 输出：-1
// 解释：3 在数组中没有出现，返回 -1。
//
// 提示：
//
// - 3 <= mountainArr.length() <= 10^4
//
// - 0 <= target <= 10^9
//
// - 0 <= mountainArr.get(index) <= 10^9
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
