// clang-format off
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
// clang-format on

class Solution {
    private final TreeMap<Integer, Integer> l = new TreeMap<>();
    private final TreeMap<Integer, Integer> r = new TreeMap<>();
    private long s;
    private int size;

    public long minimumCost(int[] nums, int k, int dist) {
        --k;
        s = nums[0];
        for (int i = 1; i < dist + 2; ++i) {
            s += nums[i];
            l.merge(nums[i], 1, Integer::sum);
        }
        size = dist + 1;
        // 将初始窗口中多余的较大元素移入 r，保持 l 中恰有 k 个最小元素
        while (size > k) {
            l2r();
        }
        long ans = s;
        for (int i = dist + 2; i < nums.length; ++i) {
            int x = nums[i - dist - 1];
            // 移除滑出窗口的左端元素并维护最小元素和 s
            if (l.containsKey(x)) {
                if (l.merge(x, -1, Integer::sum) == 0) {
                    l.remove(x);
                }
                s -= x;
                --size;
            } else if (r.merge(x, -1, Integer::sum) == 0) {
                r.remove(x);
            }
            int y = nums[i];
            // 按大小插入新入窗元素并平衡左右 TreeMap 的元素个数
            if (y < l.lastKey()) {
                l.merge(y, 1, Integer::sum);
                ++size;
                s += y;
            } else {
                r.merge(y, 1, Integer::sum);
            }
            while (size < k) {
                r2l();
            }
            while (size > k) {
                l2r();
            }
            ans = Math.min(ans, s);
        }
        return ans;
    }

    private void l2r() {
        int x = l.lastKey();
        s -= x;
        if (l.merge(x, -1, Integer::sum) == 0) {
            l.remove(x);
        }
        --size;
        r.merge(x, 1, Integer::sum);
    }

    private void r2l() {
        int x = r.firstKey();
        if (r.merge(x, -1, Integer::sum) == 0) {
            r.remove(x);
        }
        l.merge(x, 1, Integer::sum);
        s += x;
        ++size;
    }
}
