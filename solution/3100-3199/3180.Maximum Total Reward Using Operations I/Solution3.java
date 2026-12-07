// clang-format off
// ============================================================================
// 3180. 执行操作可获得的最大总奖励 I - 方法三：动态规划 + 位运算
//
// 【算法思路】
// 将方法二中的布尔数组 f 压缩为一个二进制位图（大整数或 bitset），其中第 i 位为 1 表示总奖励 i 可达，初始 f = 1（仅第 0 位为 1）。
// 排序去重后遍历每个奖励值 v：转移 f[j] |= f[j - v] (0 <= j - v < v) 等价于取出 f 的低 v 位、左移 v 位后再与 f 按位或，即 f |= (f & ((1 << v) - 1)) << v。
// 最终答案即为位图 f 中最高位 1 所在的位置。
//
// 【图示推演】
// 以 rewardValues = [1, 1, 3, 3] 为例，去重排序得 [1, 3]：
//   初始: f = 0b00001 (可达 {0})
//   v=1 : 低 1 位为 0b1，左移 1 位得 0b10 -> f = 0b00011 (可达 {0, 1})
//   v=3 : 低 3 位为 0b011，左移 3 位得 0b11000 -> f = 0b11011 (可达 {0, 1, 3, 4})
//   最高位下标为 4，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n * M / w)，空间复杂度：O(n + M / w)，其中 M = 2 * max(rewardValues)，w 为机器字长。
// ============================================================================
// clang-format on

import java.math.BigInteger;

class Solution {
    public int maxTotalReward(int[] rewardValues) {
        int[] nums = Arrays.stream(rewardValues).distinct().sorted().toArray();
        BigInteger f = BigInteger.ONE;
        for (int v : nums) {
            // 构造低 v 位全为 1 的位掩码
            BigInteger mask = BigInteger.ONE.shiftLeft(v).subtract(BigInteger.ONE);
            // 提取 f 的低 v 位并左移 v 位，完成该奖励值的状态转移
            BigInteger shifted = f.and(mask).shiftLeft(v);
            f = f.or(shifted);
        }
        return f.bitLength() - 1;
    }
}
