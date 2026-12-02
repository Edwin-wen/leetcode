// clang-format off
// ============================================================================
// 2106. 摘水果 - 方法一：滑动窗口（双指针）
//
// 【算法思路】
// 1. 最优路线覆盖的位置必为一个连续区间 [l, r]（最多折返一次）。从 startPos 出发覆盖闭区间 [l, r] 所需的最小步数可统一写为：(r - l) + min(|startPos - l|, |startPos - r|)。
// 2. 固定右端点 r 时，将左端点 l 向右移动，所需最小步数单调非增，满足滑动窗口单调性。
// 3. 右指针 j 不断扩大窗口并累加水果数 s；当窗口 [fruits[i][0], fruits[j][0]] 所需最小步数超过 k 时，右移左指针 i 并减去 fruits[i][1]；每次窗口合法后更新答案最大值。
//
// 【图示推演】
// fruits = [[2,8], [6,3], [8,6]], startPos = 5, k = 4
//   j=0 (pos=2): 步数=(2-2)+min(3,3)=3 <= 4, s=8, ans=8
//   j=1 (pos=6): [2,6] 步数=4+min(3,1)=5 > 4 -> 移出 i=0 (s=3)
//                [6,6] 步数=0+1=1 <= 4, ans=8
//   j=2 (pos=8): [6,8] 步数=2+min(1,3)=3 <= 4, s=9 -> ans=9
//
// 【复杂度分析】
// 时间复杂度：O(n)，左右指针各最多遍历数组一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int ans = 0, s = 0;
        for (int i = 0, j = 0; j < fruits.length; ++j) {
            int pj = fruits[j][0], fj = fruits[j][1];
            // 右指针水果入窗
            s += fj;
            // 最小步数 (r-l) + min(|start-l|, |start-r|) 超出 k 时收缩左边界
            while (i <= j
                && pj - fruits[i][0]
                        + Math.min(Math.abs(startPos - fruits[i][0]), Math.abs(startPos - pj))
                    > k) {
                s -= fruits[i++][1];
            }
            // 记录所有合法窗口水果总数的最大值
            ans = Math.max(ans, s);
        }
        return ans;
    }
}