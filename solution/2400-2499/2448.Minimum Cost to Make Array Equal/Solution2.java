// clang-format off
// ============================================================================
// 2448. 使数组相等的最小开销 - 方法二：排序 + 中位数
//
// 【算法思路】
// 将每个元素的单位开销 cost[i] 视作 nums[i] 出现的次数，问题转化为将所有数变为同一值使总绝对距离最小，由货仓选址结论可知最优目标值必为加权中位数。
// 按 nums[i] 升序排列后，累加权重直到前缀权重超过总权重的一半，对应的 nums[i] 即为加权中位数 x；最后遍历计算所有元素变为 x 的总开销即可。
//
// 【图示推演】
// 示例：排序后 [(1,2), (2,14), (3,3), (5,1)], 总权重 = 20, 一半 mid = 10
// 累加权重: (1,2) -> s=2 <= 10; (2,14) -> s=16 > 10 => 加权中位数 x = 2
// 计算总开销: |1-2|*2 + |2-2|*14 + |3-2|*3 + |5-2|*1 = 2 + 0 + 3 + 3 = 8
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，瓶颈在于排序，找中位数与算总开销均为 O(n)。
// - 空间复杂度：O(n)，用于存储排序后的 (nums[i], cost[i]) 数对。
// ============================================================================
// clang-format on

class Solution {
    public long minCost(int[] nums, int[] cost) {
        int n = nums.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {nums[i], cost[i]};
        }
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);
        // 求总权重的一半作为中位数阈值
        long mid = sum(cost) / 2;
        long s = 0, ans = 0;
        for (var e : arr) {
            int x = e[0], c = e[1];
            s += c;
            // 找到首个使前缀权重超过 mid 的加权中位数 x
            if (s > mid) {
                for (var t : arr) {
                    // 累加全部元素调整到 x 的总代价
                    ans += (long) Math.abs(t[0] - x) * t[1];
                }
                break;
            }
        }
        return ans;
    }

    private long sum(int[] arr) {
        long s = 0;
        for (int v : arr) {
            s += v;
        }
        return s;
    }
}