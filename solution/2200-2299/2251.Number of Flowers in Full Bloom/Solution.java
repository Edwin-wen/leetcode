// clang-format off
// ============================================================================
// 2251. 花期内花的数目 - 方法一：排序 + 二分查找
// 【题目描述】
// 给你一个下标从 0 开始的二维整数数组 flowers ，其中 flowers[i] = [start_i, end_i] 表示第 i 朵花的 花期 从 start_i 到 end_i （都 包含）。同时给你一个下标从 0 开始大小为 n 的整数数组 people ，people[i] 是第 i 个人来看花的时间。
//
// 请你返回一个大小为 n 的整数数组 answer ，其中 answer[i]是第 i 个人到达时在花期内花的 数目 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
// 输出：[1,2,2,2]
// 解释：上图展示了每朵花的花期时间，和每个人的到达时间。
// 对每个人，我们返回他们到达时在花期内花的数目。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：flowers = [[1,10],[3,3]], people = [3,3,2]
// 输出：[2,2,1]
// 解释：上图展示了每朵花的花期时间，和每个人的到达时间。
// 对每个人，我们返回他们到达时在花期内花的数目。
//
// 提示：
//
// - 1 <= flowers.length <= 5 * 10^4
//
// - flowers[i].length == 2
//
// - 1 <= start_i <= end_i <= 10^9
//
// - 1 <= people.length <= 5 * 10^4
//
// - 1 <= people[i] <= 10^9
//
// 【算法思路】
// 在时刻 p 处于花期的花满足 start <= p <= end，其数量等于「在时刻 p 及之前已经开放的花数」减去「在时刻 p 之前已经凋谢的花数」。
// 将所有花的开放时间 start 与凋谢时间 end 分别提取并升序排序。
// 对每个人的到达时刻 p，用 upper_bound(start, p) 求出 start <= p 的数量，用 lower_bound(end, p) 求出 end < p 的数量，两者相减即为答案。
// 【图示推演】
// 以 flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11] 为例：
// start = [1, 3, 4, 9], end = [6, 7, 12, 13]
//   p=2:  upper(start,2)=1, lower(end,2)=0  -> 1 - 0 = 1
//   p=3:  upper(start,3)=2, lower(end,3)=0  -> 2 - 0 = 2
//   p=7:  upper(start,7)=3, lower(end,7)=1  -> 3 - 1 = 2
//   p=11: upper(start,11)=4, lower(end,11)=2 -> 4 - 2 = 2
// 返回 [1, 2, 2, 2]。
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，其中 n 为花的数量，m 为人数。
// 空间复杂度：O(n)，用于存储排序后的 start 和 end 数组。
// ============================================================================
// clang-format on

class Solution {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        int n = flowers.length;
        int[] start = new int[n];
        int[] end = new int[n];
        for (int i = 0; i < n; ++i) {
            start[i] = flowers[i][0];
            end[i] = flowers[i][1];
        }
        // 将开花时间 start 与凋谢时间 end 分别升序排序
        Arrays.sort(start);
        Arrays.sort(end);
        int m = people.length;
        int[] ans = new int[m];
        for (int i = 0; i < m; ++i) {
            // 已开花数（start <= p）减去已凋谢数（end < p）
            ans[i] = search(start, people[i] + 1) - search(end, people[i]);
        }
        return ans;
    }

    // 辅助二分函数：查找有序数组中首个 >= x 的下标
    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}