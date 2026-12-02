// clang-format off
// ============================================================================
// 2162. 设置时间的最少代价 - 方法一：分类讨论 + 模拟
//
// 【算法思路】
// 由于秒数支持 00 到 99，目标秒数 targetSeconds 至多有两种合法的 (分钟, 秒) 表示方式：常规表示 (m, s) = (targetSeconds / 60, targetSeconds % 60)，以及借位表示 (m - 1, s + 60)。
// 设计辅助函数 f(m, s)：先检查 0 <= m <= 99 且 0 <= s <= 99，再拆出 4 个数位并跳过前导零，从手指初始位置 startAt 出发模拟每次移动（不同数字加 moveCost）与按键（加 pushCost），取两种方案的较小值即可。
//
// 【图示推演】
// 以 startAt=1, moveCost=2, pushCost=1, targetSeconds=600 为例：
//   方案1 (m=10, s=0) -> 序列 [1,0,0,0]：
//     按1(1) -> 移至0(2)+按0(1) -> 按0(1) -> 按0(1) => 总代价 6
//   方案2 (m=9, s=60) -> 序列 [0,9,6,0] 去前导零为 [9,6,0]：
//     移至9(2)+按9(1) -> 移至6(2)+按6(1) -> 移至0(2)+按0(1) => 总代价 9
//   取 min(6, 9) = 6
//
// 【复杂度分析】
// - 时间复杂度：O(1)，至多模拟两种方案、每种方案至多 4 位数字。
// - 空间复杂度：O(1)，仅使用固定大小数组与常数变量。
// ============================================================================
// clang-format on

class Solution {
    public int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) {
        int m = targetSeconds / 60;
        int s = targetSeconds % 60;
        return Math.min(
            // 取 (m, s) 与 (m-1, s+60) 两种时间表示的较小代价
            f(m, s, startAt, moveCost, pushCost), f(m - 1, s + 60, startAt, moveCost, pushCost));
    }

    private int f(int m, int s, int prev, int moveCost, int pushCost) {
        // 超出微波炉 00..99 显示范围时返回极大值
        if (m < 0 || m > 99 || s < 0 || s > 99) {
            return Integer.MAX_VALUE;
        }
        int[] arr = new int[] {m / 10, m % 10, s / 10, s % 10};
        int i = 0;
        for (; i < 4 && arr[i] == 0; ++i)
            ;
        int t = 0;
        for (; i < 4; ++i) {
            // 手指位置变化时累加 moveCost，每次输入均累加 pushCost
            if (arr[i] != prev) {
                t += moveCost;
            }
            t += pushCost;
            prev = arr[i];
        }
        return t;
    }
}