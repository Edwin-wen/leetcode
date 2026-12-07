// clang-format off
// ============================================================================
// 2763. 所有子数组中不平衡数字之和 - 方法一：枚举 + 有序集合
// 【算法思路】
// 1. 固定子数组左端点 i，向右枚举右端点 j，用有序集合维护 nums[i..j] 中的元素，并增量维护当前不平衡数 cnt。
// 2. 插入 x = nums[j] 前，在有序集合中查找其后继 k（首个 >= x）与前驱 h（最大 < x）：
//    - 若 k 存在且 k - x > 1，新增 1 个间隔；若 h 存在且 x - h > 1，新增 1 个间隔；
//    - 若 h 与 k 同时存在且 k - h > 1，说明原间隔被 x 拆开，需减去 1。
// 3. 将 x 插入集合并把 cnt 累加到答案 ans。
// 【图示推演】
// 例: nums = [2, 3, 1, 4], 固定 i=1 (从 3 开始)
// j=1 (3): s={3}, cnt=0 -> ans+=0
// j=2 (1): 后继 k=3, 3-1>1 -> cnt=1, s={1,3} -> ans+=1
// j=3 (4): 前驱 h=3, 4-3=1 -> cnt=1, s={1,3,4} -> ans+=1
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int sumImbalanceNumbers(int[] nums) {
        int n = nums.length;
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            TreeMap<Integer, Integer> tm = new TreeMap<>();
            int cnt = 0;
            for (int j = i; j < n; ++j) {
                // 查找首个大于等于 nums[j] 的后继元素 k
                Integer k = tm.ceilingKey(nums[j]);
                if (k != null && k - nums[j] > 1) {
                    ++cnt;
                }
                // 查找最大的小于等于 nums[j] 的前驱元素 h
                Integer h = tm.floorKey(nums[j]);
                if (h != null && nums[j] - h > 1) {
                    ++cnt;
                }
                // 若原前驱 h 与后继 k 差值大于 1，插入新元素后该旧间隔被拆开，减 1
                if (h != null && k != null && k - h > 1) {
                    --cnt;
                }
                tm.merge(nums[j], 1, Integer::sum);
                ans += cnt;
            }
        }
        return ans;
    }
}