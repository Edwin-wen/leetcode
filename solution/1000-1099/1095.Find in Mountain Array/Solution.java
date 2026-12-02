// clang-format off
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
// ============================================================================
// clang-format on

/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    private MountainArray mountainArr;
    private int target;

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        int l = 0, r = n - 1;
        // 通过 get(mid) 与 get(mid+1) 的大小关系二分定位峰顶 l
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (mountainArr.get(mid) > mountainArr.get(mid + 1)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        this.mountainArr = mountainArr;
        this.target = target;
        // 优先搜索峰顶左侧区间，若不存在再搜索右侧区间
        int ans = search(0, l, 1);
        return ans == -1 ? search(l + 1, n - 1, -1) : ans;
    }

    // 借助方向参数 k 统一度量升序段与降序段的单调性进行二分
    private int search(int l, int r, int k) {
        while (l < r) {
            int mid = (l + r) >>> 1;
            if (k * mountainArr.get(mid) >= k * target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return mountainArr.get(l) == target ? l : -1;
    }
}