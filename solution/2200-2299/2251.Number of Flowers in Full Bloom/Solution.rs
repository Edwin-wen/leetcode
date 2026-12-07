// ============================================================================
// 2251. 花期内花的数目 - 方法二：有序差分 + 离线查询
// 【题目描述】
// 给你一个下标从 0 开始的二维整数数组 flowers ，其中 flowers[i] = [start_i, end_i] 表示第 i 朵花的 花期 从 start_i 到 end_i （都 包含）。同时给你一个下标从 0 开始大小为 n 的整数数组 people ，people[i] 是第 i 个人来看花的时间。
//
// 请你返回一个大小为 n 的整数数组 answer ，其中 answer[i]是第 i 个人到达时在花期内花的 数目 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
// 输出：[1,2,2,2]
// 解释：上图展示了每朵花的花期时间，和每个人的到达时间。
// 对每个人，我们返回他们到达时在花期内花的数目。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：flowers = [[1,10],[3,3]], people = [3,3,2]
// 输出：[2,2,1]
// 解释：上图展示了每朵花的花期时间，和每个人的到达时间。
// 对每个人，我们返回他们到达时在花期内花的数目。
//
// 提示：
//
// - 1 <= flowers.length <= 5 * 10^4
//
// - flowers[i].length == 2
//
// - 1 <= start_i <= end_i <= 10^9
//
// - 1 <= people.length <= 5 * 10^4
//
// - 1 <= people[i] <= 10^9
//
// 【算法思路】
// 每朵花的花期 [start, end] 对应区间加 1，可用有序映射（或排序后的差分事件）在 start 处加 1、在 end + 1 处减 1。
// 将所有查询按到达时刻 people[i] 升序排列（保留原下标以便回填答案）。
// 用双指针顺序扫描差分事件，将所有时刻 <= t 的增量累加到当前开放花数 s 中，即为该游客到达时看到的花数。
// 【图示推演】
// 以 flowers = [[1,6],[3,7]], people = [2,7] 为例：
// 差分事件 d: 1:+1, 3:+1, 7:-1, 8:-1
//   查询 t=2: 累加时刻 <=2 的事件 -> s = 1 -> ans = 1
//   查询 t=7: 继续累加时刻 3(+1), 7(-1) -> s = 1 -> ans = 1
// 按原下标回填返回。
// 【复杂度分析】
// 时间复杂度：O(n log n + m log m)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n + m)，用于存储差分表与查询下标数组。
// ============================================================================

use std::collections::BTreeMap;

impl Solution {
    #[allow(dead_code)]
    pub fn full_bloom_flowers(flowers: Vec<Vec<i32>>, people: Vec<i32>) -> Vec<i32> {
        let n = people.len();

        // First sort the people vector based on the first item
        let mut people: Vec<(usize, i32)> = people.into_iter().enumerate().map(|x| x).collect();

        // 将游客按到达时间升序排列并保留原下标
        people.sort_by(|lhs, rhs| lhs.1.cmp(&rhs.1));

        // Initialize the difference vector
        let mut diff = BTreeMap::new();
        let mut ret = vec![0; n];

        for f in flowers {
            let (left, right) = (f[0], f[1]);
            // 用 BTreeMap 维护有序差分：在 left 处加 1，在 right + 1 处减 1
            diff.entry(left)
                .and_modify(|x| {
                    *x += 1;
                })
                .or_insert(1);

            diff.entry(right + 1)
                .and_modify(|x| {
                    *x -= 1;
                })
                .or_insert(-1);
        }

        let mut sum = 0;
        let mut i = 0;
        for (k, v) in diff {
            // 在累加当前差分点 k 之前，先结算所有到达时间 < k 的游客
            while i < n && people[i].1 < k {
                ret[people[i].0] += sum;
                i += 1;
            }
            sum += v;
        }

        ret
    }
}
