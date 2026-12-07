// ============================================================================
// 1094. 拼车 - 方法一：差分数组
//
// 【题目描述】
// 车上最初有 capacity 个空座位。车 只能 向一个方向行驶（也就是说，不允许掉头或改变方向）
//
// 给定整数 capacity 和一个数组 trips , trips[i] = [numPassengers_i, from_i, to_i] 表示第 i 次旅行有 numPassengers_i 乘客，接他们和放他们的位置分别是 from_i 和 to_i 。这些位置是从汽车的初始位置向东的公里数。
//
// 乘客在接上新乘客之前会被放下。在路线的每个点，车内乘客总数不得超过 capacity。
//
// 当且仅当你可以在所有给定的行程中接送所有乘客时，返回 true，否则请返回 false。
//
// 示例 1：
//
// 输入：trips = [[2,1,5],[3,3,7]], capacity = 4
// 输出：false
//
// 示例 2：
//
// 输入：trips = [[2,1,5],[3,3,7]], capacity = 5
// 输出：true
//
// 提示：
//
// - 1 <= trips.length <= 1000
//
// - trips[i].length == 3
//
// - 1 <= numPassengers_i <= 100
//
// - 0 <= from_i < to_i <= 1000
//
// - 1 <= capacity <= 10^5
//
// 【算法思路】
// 每段行程 [numPassengers, from, to] 相当于在区间 [from, to) 上将车内人数整体增加 numPassengers（to 站点先下车后上车，故不包含 to）。
// 利用差分数组记录各站点人数的净变化量：起点 d[from] += x，终点 d[to] -= x，最后对差分数组求前缀和并检查全程是否都不超过 capacity。
//
// 【图示推演】
// trips = [[2, 1, 5], [3, 3, 7]], capacity = 4
// 差分标记：d[1] += 2, d[5] -= 2, d[3] += 3, d[7] -= 3
// 站点 0..7 的差分 d：[0, +2, 0, +3, 0, -2, 0, -3]
// 前缀和（车上人数）：[0,  2, 2,  5, 5,  3, 3,  0]
// 在站点 3 处人数 5 > capacity(4)，返回 false
//
// 【复杂度分析】
// 时间复杂度 O(n + M)，空间复杂度 O(M)，其中 n 为行程数，M 为最大下车站点坐标（不超过 1000）。
// ============================================================================

impl Solution {
    pub fn car_pooling(trips: Vec<Vec<i32>>, capacity: i32) -> bool {
        let mx = trips.iter().map(|e| e[2]).max().unwrap_or(0) as usize;
        // 求最大终点坐标 mx 并构造相应大小的差分向量 d
        let mut d = vec![0; mx + 1];
        for trip in &trips {
            let (x, f, t) = (trip[0], trip[1] as usize, trip[2] as usize);
            // 对每个行程在 f 处加人数、t 处减人数
            d[f] += x;
            d[t] -= x;
        }
        // 用 scan 依次累加差分前缀和，校验所有站点的载客量均 <= capacity
        d.iter()
            .scan(0, |acc, &x| {
                *acc += x;
                Some(*acc)
            })
            .all(|s| s <= capacity)
    }
}
