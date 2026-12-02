// clang-format off
// ============================================================================
// 1999. 最小的仅由两个数组成的倍数 - 方法一：BFS
// 【算法思路】
// 若 digit1 与 digit2 均为 0，则无法构造任何正整数，直接返回 -1；否则令 digit1 <= digit2。
// 从 0 出发进行广度优先搜索（BFS），每次从队首取出当前数 x，依次在末尾拼接 digit1 和 digit2（若两者不同）并入队。
// 由于 BFS 按位数从短到长、同位数按字典序从小到大扩展，第一个满足 x > k 且 x % k == 0 的数即为最小合法答案；若 x 超过 2^31 - 1 则无解。
// 【图示推演】
// 以 k = 3, digit1 = 2, digit2 = 4 为例：
//   第 0 层：0
//   第 1 层：2, 4  (均不满足 >3 且整除 3)
//   第 2 层：22, 24(24>3 且 24%3==0 ==> 返回 24), 42, 44
// 【复杂度分析】
// 时间复杂度：O(2^D)，其中 D <= 10 为 32 位整数的十进制位数上限（最坏扩展约 2^10 个状态）。
// 空间复杂度：O(2^D)。
// ============================================================================
// clang-format on

class Solution {
    public int findInteger(int k, int digit1, int digit2) {
        // 两数字均为 0 时不存在合法正整数
        if (digit1 == 0 && digit2 == 0) {
            return -1;
        }
        if (digit1 > digit2) {
            // 交换参数确保 digit1 <= digit2，保证生成顺序递增
            return findInteger(k, digit2, digit1);
        }
        Deque<Long> q = new ArrayDeque<>();
        q.offer(0L);
        while (true) {
            long x = q.poll();
            // 超出 32 位整型范围，无合法解
            if (x > Integer.MAX_VALUE) {
                return -1;
            }
            // 首次满足大于 k 且整除 k 即为最小答案
            if (x > k && x % k == 0) {
                return (int) x;
            }
            // 末尾拼接 digit1 生成新候选数入队
            q.offer(x * 10 + digit1);
            if (digit1 != digit2) {
                q.offer(x * 10 + digit2);
            }
        }
    }
}