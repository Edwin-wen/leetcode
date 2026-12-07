// clang-format off
// ============================================================================
// 539. 最小时间差 - 方法一：鸽巢原理剪枝 + 排序
//
// 【题目描述】
// 给定一个 24 小时制（小时:分钟 "HH:MM"）的时间列表，找出列表中任意两个时间的最小时间差并以分钟数表示。
//
// 示例 1：
//
// 输入：timePoints = ["23:59","00:00"]
// 输出：1
//
// 示例 2：
//
// 输入：timePoints = ["00:00","23:59","00:00"]
// 输出：0
//
// 提示：
//
// - 2 <= timePoints.length <= 2 * 10^4
//
// - timePoints[i] 格式为 "HH:MM"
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
public:
    int findMinDifference(vector<string>& timePoints) {
        // 鸽巢原理剪枝：一天只有 1440 个不同分钟，超过必有重复时间点，差值为 0
        if (timePoints.size() > 1440) {
            return 0;
        }
        int n = timePoints.size();
        vector<int> nums(n + 1);
        for (int i = 0; i < n; ++i) {
            int hours = stoi(timePoints[i].substr(0, 2));
            int minutes = stoi(timePoints[i].substr(3, 2));
            // 将 「HH:MM」 换算为 0..1439 的总分钟数
            nums[i] = hours * 60 + minutes;
        }
        sort(nums.begin(), nums.begin() + n);
        // 把最小时间加 1440 接到末尾，覆盖跨午夜的首尾时间差
        nums[n] = nums[0] + 1440;
        int ans = INT_MAX;
        for (int i = 1; i <= n; ++i) {
            ans = min(ans, nums[i] - nums[i - 1]);
        }
        return ans;
    }
};