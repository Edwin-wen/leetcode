// clang-format off
// ============================================================================
// 2833. 距离原点最远的点 - 方法一：贪心
//
// 【算法思路】
// 字符 'L' 和 'R' 的移动方向固定，两者相互抵消后净位移距离为 |cnt('L') - cnt('R')|。
// 字符 '_' 可以任意选择向左或向右，为了使最终距离原点最远，贪心地将所有 '_' 都朝净位移占优的方向移动。
// 因此最远距离即为 |cnt('L') - cnt('R')| + cnt('_')。
//
// 【图示推演】
// 以 moves = 「L_RL__R」 为例：
//   统计：'L' 有 2 个，'R' 有 2 个，'_' 有 3 个
//   净位移：|2 - 2| = 0
//   所有 '_' 同向移动：0 + 3 = 3 => 最远距离为 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，线性统计字符频次。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        // 净位移距离加上所有 '_' 的个数
        return Math.abs(count(moves, 'L') - count(moves, 'R')) + count(moves, '_');
    }

    // 统计字符串 s 中字符 c 的出现次数
    private int count(String s, char c) {
        int cnt = 0;
        for (int i = 0; i < s.length(); ++i) {
            if (s.charAt(i) == c) {
                ++cnt;
            }
        }
        return cnt;
    }
}