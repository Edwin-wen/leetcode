// clang-format off
// ============================================================================
// 539. 最小时间差 - 方法一：鸽巢原理剪枝 + 排序
//
// 【算法思路】
// 一天共 24 * 60 = 1440 分钟；根据鸽巢原理，若 timePoints 长度大于 1440，必然存在两个完全相同的时间点，最小时间差直接返回 0。
// 否则将每个 「HH:MM」 字符串换算为距 00:00 的分钟数 h * 60 + m 存入数组 nums，并升序排列。
// 由于时间是首尾相连的环形（例如 「23:59」 与 「00:00」 相差 1 分钟），将最小分钟数 nums[0] + 1440 追加到数组末尾，然后依次计算相邻两项之差取最小值。
//
// 【图示推演】
// 示例：timePoints = [「23:59」, 「00:00」]，长度 2 <= 1440
// 转为分钟并排序：nums = [0, 1439]
// 尾部追加首元素 + 1440：nums = [0, 1439, 1440]
// 相邻差值：1439 - 0 = 1439, 1440 - 1439 = 1 -> 最小值为 1
//
// 【复杂度分析】
// - 时间复杂度：O(min(n, C) log min(n, C))，其中 C = 1440；超过 C 个元素直接 O(1) 返回 0，其余情况受 C 上限限制。
// - 空间复杂度：O(min(n, C))，存储转换后的分钟数数组。
// ============================================================================
// clang-format on

class Solution {
    public int findMinDifference(List<String> timePoints) {
        // 鸽巢原理剪枝：超过 1440 个时刻必然重复，直接返回 0
        if (timePoints.size() > 1440) {
            return 0;
        }
        int n = timePoints.size();
        int[] nums = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            String[] t = timePoints.get(i).split(":");
            // 解析小时与分钟并换算为总分钟数
            nums[i] = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);
        }
        Arrays.sort(nums, 0, n);
        // 在有序数组末尾补上 nums[0] + 1440 处理跨零点首尾差
        nums[n] = nums[0] + 1440;
        int ans = 1 << 30;
        for (int i = 1; i <= n; ++i) {
            ans = Math.min(ans, nums[i] - nums[i - 1]);
        }
        return ans;
    }
}