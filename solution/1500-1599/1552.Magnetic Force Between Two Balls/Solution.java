// clang-format off
// ============================================================================
// 1552. 两球之间的磁力 - 方法一：二分查找
// 【题目描述】
// 在代号为 C-137 的地球上，Rick 发现如果他将两个球放在他新发明的篮子里，它们之间会形成特殊形式的磁力。Rick 有 n 个空的篮子，第 i 个篮子的位置在 position[i] ，Morty 想把 m 个球放到这些篮子里，使得任意两球间 最小磁力 最大。
//
// 已知两个球如果分别位于 x 和 y ，那么它们之间的磁力为 |x - y| 。
//
// 给你一个整数数组 position 和一个整数 m ，请你返回最大化的最小磁力。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：position = [1,2,3,4,7], m = 3
// 输出：3
// 解释：将 3 个球分别放入位于 1，4 和 7 的三个篮子，两球间的磁力分别为 [3, 3, 6]。最小磁力为 3 。我们没办法让最小磁力大于 3 。
//
// 示例 2：
//
// 输入：position = [5,4,3,2,1,1000000000], m = 2
// 输出：999999999
// 解释：我们使用位于 1 和 1000000000 的篮子时最小磁力最大。
//
// 提示：
//
// - n == position.length
//
// - 2 <= n <= 10^5
//
// - 1 <= position[i] <= 10^9
//
// - 所有 position 中的整数 互不相同 。
//
// - 2 <= m <= position.length
//
// 【算法思路】
// 1. 任意两球间最小磁力 f 越大，能放入的球数越少，满足单调性，因此可对最小磁力二分。
// 2. 先将篮子位置升序排序，判定函数 count(f) 从左到右贪心放球：若当前篮子与上一球间距 >= f 则放入。
// 3. 在区间 [1, max(position)] 中二分寻找满足 count(f) >= m 的最大 f。
// 【图示推演】
// 以 position = [1, 2, 3, 4, 7], m = 3 为例：
//   排序后位置：1  2  3  4        7
//   l=1, r=7 -> mid=4：放 1, 7 -> 共 2 球 < 3 -> r=3
//   l=1, r=3 -> mid=2：放 1, 3, 7 -> 共 3 球 >= 3 -> l=2
//   l=2, r=3 -> mid=3：放 1, 4, 7 -> 共 3 球 >= 3 -> l=3，结束返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n + n log M)，空间复杂度：O(log n)，其中 n 为篮子数，M 为最大坐标值。
// ============================================================================
// clang-format on

class Solution {
    private int[] position;

    public int maxDistance(int[] position, int m) {
        // 升序排序篮子坐标
        Arrays.sort(position);
        this.position = position;
        int l = 1, r = position[position.length - 1];
        while (l < r) {
            // 向上取整取中点，匹配右边界收缩策略
            int mid = (l + r + 1) >> 1;
            // 若间距 mid 可放下至少 m 个球则向右收缩
            if (count(mid) >= m) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private int count(int f) {
        int prev = position[0];
        int cnt = 1;
        for (int curr : position) {
            // 贪心选择首个与上一球距离 >= f 的篮子
            if (curr - prev >= f) {
                ++cnt;
                prev = curr;
            }
        }
        return cnt;
    }
}