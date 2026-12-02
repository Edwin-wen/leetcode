// ============================================================================
// 253. 会议室 II - 方法二：有序映射 / 离散化差分
//
// 【算法思路】
// 当会议时间跨度 m 很大而会议数量 n 较小时，直接开长度为 m + 1 的数组会浪费大量空间与遍历时间。
// 改用有序映射（如 C++ map / Java TreeMap）或哈希表收集所有出现过的起止时间点并按键排序：开始时间计数 +1，结束时间计数 -1。
// 按键从小到大依次累加各时间点的净变化量，前缀和的峰值即为所需的最小会议室数。
//
// 【图示推演】
// 以 intervals = [[0, 30], [5, 10], [15, 20]] 为例，仅记录有效时间点：
//   有序差分表 d：{0: +1, 5: +1, 10: -1, 15: +1, 20: -1, 30: -1}
//   按时间升序累加前缀和 s：
//     t=0: s=1 -> t=5: s=2 -> t=10: s=1 -> t=15: s=2 -> t=20: s=1 -> t=30: s=0
//   峰值 ans = 2
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，最多 2n 个端点插入有序表或按键排序，其中 n 为会议数量。
// 空间复杂度：O(n)，仅存储出现过的起止端点。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn min_meeting_rooms(intervals: Vec<Vec<i32>>) -> i32 {
        let mut d: HashMap<i32, i32> = HashMap::new();
        for interval in intervals {
            // 在哈希表中累加起止时刻的会议室增减量
            let (l, r) = (interval[0], interval[1]);
            *d.entry(l).or_insert(0) += 1;
            *d.entry(r).or_insert(0) -= 1;
        }

        let mut times: Vec<i32> = d.keys().cloned().collect();
        // 对离散时间点排序以按时间轴顺序扫描
        times.sort();

        let mut ans = 0;
        let mut s = 0;
        for time in times {
            // 计算排序后时间点的前缀和峰值
            s += d[&time];
            ans = ans.max(s);
        }

        ans
    }
}
