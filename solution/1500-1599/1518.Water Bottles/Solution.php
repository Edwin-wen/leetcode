// ============================================================================
// 1518. 换水问题 - 方法一：模拟
// 【题目描述】
// 超市正在促销，你可以用 numExchange 个空水瓶从超市兑换一瓶水。最开始，你一共购入了 numBottles 瓶水。
//
// 如果喝掉了水瓶中的水，那么水瓶就会变成空的。
//
// 给你两个整数 numBottles 和 numExchange ，返回你 最多 可以喝到多少瓶水。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：numBottles = 9, numExchange = 3
// 输出：13
// 解释：你可以用 3 个空瓶兑换 1 瓶水。
// 所以最多能喝到 9 + 3 + 1 = 13 瓶水。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：numBottles = 15, numExchange = 4
// 输出：19
// 解释：你可以用 4 个空瓶兑换 1 瓶水。
// 所以最多能喝到 15 + 3 + 1 = 19 瓶水。
//
// 提示：
//
// - 1 <= numBottles <= 100
//
// - 2 <= numExchange <= 100
//
// 【算法思路】
// 初始喝掉 numBottles 瓶水，得到 numBottles 个空瓶，答案 ans 初始化为 numBottles。
// 只要剩余空瓶数不少于 numExchange，就用 numExchange 个空瓶换 1 瓶新水并喝掉，净消耗 numExchange - 1 个空瓶，同时 ans 加 1。
// 重复该过程直到空瓶不足以兑换为止，返回 ans。
// 【图示推演】
// 以 numBottles = 9, numExchange = 3 为例：
//   初始喝完: ans = 9, 空瓶 = 9
//   第 1 次换: 空瓶 9 - 2 = 7, ans = 10
//   第 2 次换: 空瓶 7 - 2 = 5, ans = 11
//   第 3 次换: 空瓶 5 - 2 = 3, ans = 12
//   第 4 次换: 空瓶 3 - 2 = 1 (< 3), ans = 13 -> 返回 13
// 【复杂度分析】
// 时间复杂度：O(numBottles / numExchange)，每次循环空瓶净减少 numExchange - 1。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================

class Solution {
    /**
     * @param Integer $numBottles
     * @param Integer $numExchange
     * @return Integer
     */
    function numWaterBottles($numBottles, $numExchange) {
        // 先喝掉初始购买的全部水，得到等量空瓶
        $ans = $numBottles;
        while ($numBottles >= $numExchange) {
            // 用 numExchange 个空瓶换 1 瓶水并喝完，更新剩余空瓶数
            $numBottles = $numBottles - $numExchange + 1;
            $ans++;
        }
        return $ans;
    }
}
