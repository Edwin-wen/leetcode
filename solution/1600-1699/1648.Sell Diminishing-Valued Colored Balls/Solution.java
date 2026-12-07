// clang-format off
// ============================================================================
// 1648. 销售价值减少的颜色球 - 方法一：贪心 + 优化模拟
//
// 【题目描述】
// 你有一些球的库存 inventory ，里面包含着不同颜色的球。一个顾客想要 任意颜色 总数为 orders 的球。
//
// 这位顾客有一种特殊的方式衡量球的价值：每个球的价值是目前剩下的 同色球 的数目。比方说还剩下 6 个黄球，那么顾客买第一个黄球的时候该黄球的价值为 6 。这笔交易以后，只剩下 5 个黄球了，所以下一个黄球的价值为 5 （也就是球的价值随着顾客购买同色球是递减的）
//
// 给你整数数组 inventory ，其中 inventory[i] 表示第 i 种颜色球一开始的数目。同时给你整数 orders ，表示顾客总共想买的球数目。你可以按照 任意顺序 卖球。
//
// 请你返回卖了 orders 个球以后 最大 总价值之和。由于答案可能会很大，请你返回答案对 10^9 + 7 取余数 的结果。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：inventory = [2,5], orders = 4
// 输出：14
// 解释：卖 1 个第一种颜色的球（价值为 2 )，卖 3 个第二种颜色的球（价值为 5 + 4 + 3）。
// 最大总和为 2 + 5 + 4 + 3 = 14 。
//
// 示例 2：
//
// 输入：inventory = [3,5], orders = 6
// 输出：19
// 解释：卖 2 个第一种颜色的球（价值为 3 + 2），卖 4 个第二种颜色的球（价值为 5 + 4 + 3 + 2）。
// 最大总和为 3 + 2 + 5 + 4 + 3 + 2 = 19 。
//
// 示例 3：
//
// 输入：inventory = [2,8,4,10,6], orders = 20
// 输出：110
//
// 示例 4：
//
// 输入：inventory = [1000000000], orders = 1000000000
// 输出：21
// 解释：卖 1000000000 次第一种颜色的球，总价值为 500000000500000000 。 500000000500000000 对 10^9 + 7 取余为 21 。
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
// 【算法思路】
// 为使总价值最大，每次贪心卖出当前库存最高的颜色球。
// 将 inventory 降序排列后，维护当前并列最高库存的颜色数 cnt = i 与下一档库存 nxt。
// 每批最多可卖出 tot = cnt * (inventory[0] - nxt) 个球，用等差数列求和公式批量累加价值，
// 若 tot > orders 则拆分为整轮 decr = orders / cnt 与余数 orders % cnt，最后对 10^9 + 7 取模。
//
// 【图示推演】
// 示例：inventory = [2, 5], orders = 4 -> 降序为 [5, 2]
//   轮次 1：最高档 5（cnt=1），nxt=2，差值 x=3，tot=1*3=3 <= 4
//     卖出 5,4,3 -> 价值 (3+5)*3/2*1 = 12，inventory[0] 降至 2，剩余 orders = 1
//   轮次 2：最高档 2（cnt=2），nxt=0，差值 x=2，tot=2*2=4 > 1
//     decr = 1/2 = 0，余数 1%2 = 1 -> 卖出 1 个价值为 2 的球，总价值 12 + 2 = 14
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，双指针批量模拟耗时 O(n)。
// 空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int maxProfit(int[] inventory, int orders) {
        // 升序排序后反转，得到降序库存数组
        Arrays.sort(inventory);
        int n = inventory.length;
        for (int i = 0, j = n - 1; i < j; ++i, --j) {
            int t = inventory[i];
            inventory[i] = inventory[j];
            inventory[j] = t;
        }
        long ans = 0;
        int i = 0;
        while (orders > 0) {
            // 统计当前并列最高库存的颜色数
            while (i < n && inventory[i] >= inventory[0]) {
                ++i;
            }
            int nxt = i < n ? inventory[i] : 0;
            int cnt = i;
            long x = inventory[0] - nxt;
            // 计算当前批次将最高档降至 nxt 可卖出的总球数
            long tot = cnt * x;
            if (tot > orders) {
                int decr = orders / cnt;
                long a1 = inventory[0] - decr + 1, an = inventory[0];
                // 剩余订单不足整批，先累加整轮 decr 层的等差数列和
                ans += (a1 + an) * decr / 2 * cnt;
                // 再累加余数 orders % cnt 个球的价值
                ans += (a1 - 1) * (orders % cnt);
            } else {
                long a1 = nxt + 1, an = inventory[0];
                // 整批卖出，累加等差数列价值并更新最高库存
                ans += (a1 + an) * x / 2 * cnt;
                inventory[0] = nxt;
            }
            if (tot >= orders) {
                orders = 0;
            } else {
                orders -= (int) tot;
            }
            ans %= MOD;
        }
        return (int) ans;
    }
}