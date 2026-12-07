// ============================================================================
// 3100. 换水问题 II - 方法一：模拟
//
// 【算法思路】
// 1. 初始先把所有 numBottles 瓶满水全部喝掉，累计喝水数 ans = numBottles，同时得到 numBottles 个空瓶。
// 2. 只要当前空瓶数 numBottles >= 兑换阈值 numExchange，就消耗 numExchange 个空瓶换取 1 瓶满水并立刻喝掉：空瓶数净变为 numBottles - numExchange + 1，答案 ans 加 1，兑换阈值 numExchange 加 1。
// 3. 重复兑换直到空瓶数不足 numExchange，返回累计喝水总数 ans。
//
// 【图示推演】
// 以 numBottles = 13, numExchange = 6 为例：
// 初始喝完 13 瓶：ans = 13, 空瓶 = 13, 阈值 = 6
// 第 1 次兑换：13 >= 6 -> 空瓶 13-6+1 = 8, 阈值 = 7, ans = 14
// 第 2 次兑换：8 >= 7 -> 空瓶 8-7+1 = 2, 阈值 = 8, ans = 15
// 此时 2 < 8 无法再换，返回 15。
//
// 【复杂度分析】
// 时间复杂度：O(sqrt(n))，其中 n 为初始水瓶数，阈值每次递增 1，总兑换次数为 O(sqrt(n))。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================

impl Solution {
    pub fn max_bottles_drunk(mut num_bottles: i32, mut num_exchange: i32) -> i32 {
        let mut ans = num_bottles;

        // 空瓶数满足兑换条件时持续换水并喝掉
        while num_bottles >= num_exchange {
            num_bottles -= num_exchange;
            // 兑换阈值递增 1，喝水数与空瓶数同步加 1
            num_exchange += 1;
            ans += 1;
            num_bottles += 1;
        }

        ans
    }
}
