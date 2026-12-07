// clang-format off
// ============================================================================
// 3950. 恰好一对连续置位 - 方法一：模拟
//
// 【算法思路】
// 从低位到高位逐位检查 n 的二进制表示，用 pre 记录前一位的值，用布尔变量 vis 标记是否已经遇到过一对相邻的 1。
// 每当当前位 cur 与前一位 pre 均为 1 时：若 vis 已为真，说明存在至少两对连续置位，直接返回 false；否则将 vis 置为 true。遍历结束后返回 vis。
//
// 【图示推演】
// 示例：n = 6 (二进制 110)
// 第 1 位：cur=0, pre=0 -> pre=0, vis=false
// 第 2 位：cur=1, pre=0 -> pre=1, vis=false
// 第 3 位：cur=1, pre=1 -> 首次遇到相邻 1，vis=true, pre=1
// 循环结束，vis == true -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(log n)，遍历 n 的所有二进制位。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public boolean consecutiveSetBits(int n) {
        boolean vis = false;
        for (int pre = 0; n > 0; n >>= 1) {
            // 获取当前最低二进制位
            int cur = n & 1;
            // 若相邻两位均为 1 且已记录过，则超过一对返回 false
            if (pre == cur && cur == 1) {
                if (vis) {
                    return false;
                }
                vis = true;
            }
            pre = cur;
        }
        // 遍历结束返回是否恰好找到一对
        return vis;
    }
}