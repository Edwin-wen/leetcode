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

impl Solution {
    pub fn find_min_difference(time_points: Vec<String>) -> i32 {
        // 鸽巢原理剪枝：多于 1440 个时间点必定存在重复，返回 0
        if time_points.len() > 1440 {
            return 0;
        }

        let n = time_points.len();
        let mut nums: Vec<i32> = Vec::with_capacity(n + 1);

        for time in time_points.iter() {
            let parts: Vec<i32> = time.split(':').map(|s| s.parse().unwrap()).collect();
            // 解析 「HH:MM」 为总分钟数
            let minutes = parts[0] * 60 + parts[1];
            nums.push(minutes);
        }

        nums.sort();
        // 排序后追加 nums[0] + 1440 以计算跨午夜首尾差值
        nums.push(nums[0] + 1440);

        let mut ans = i32::MAX;
        for i in 1..=n {
            ans = ans.min(nums[i] - nums[i - 1]);
        }

        ans
    }
}
