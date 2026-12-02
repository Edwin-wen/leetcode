// ============================================================================
// 2079. 给植物浇水 - 方法一：模拟
// 【算法思路】
// 维护当前水罐剩余水量 water（初始为 capacity），从左到右依次遍历每株植物 i：
// 若 water >= plants[i]，说明水量足够，直接前进 1 步浇水，water 减去 plants[i]，总步数加 1；
// 否则需从位置 i - 1 返回河边 (x = -1) 装满水再走到位置 i，往返加前进共消耗 2 * i + 1 步，并将 water 重置为 capacity - plants[i]。
// 【图示推演】
// 示例: plants = [2, 2, 3, 3], capacity = 5
// i=0: water=5 >= 2 -> 走 1 步 (ans=1), water=3
// i=1: water=3 >= 2 -> 走 1 步 (ans=2), water=1
// i=2: water=1 < 3  -> 回河取水再走到 2: 2*2+1=5 步 (ans=7), water=5-3=2
// i=3: water=2 < 3  -> 回河取水再走到 3: 2*3+1=7 步 (ans=14), water=5-3=2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为植物数量，一次线性遍历完成模拟。
// 空间复杂度：O(1)，仅需常数额外空间。
// ============================================================================

impl Solution {
    pub fn watering_plants(plants: Vec<i32>, capacity: i32) -> i32 {
        let mut ans = 0;
        // 初始化水罐剩余水量为 capacity
        let mut water = capacity;
        for (i, &p) in plants.iter().enumerate() {
            // 水量足够时前进 1 步浇水
            if water >= p {
                water -= p;
                ans += 1;
            } else {
                // 水量不足时回河补水再走到第 i 株，累加 2 * i + 1 步
                water = capacity - p;
                ans += (i as i32) * 2 + 1;
            }
        }
        ans
    }
}
