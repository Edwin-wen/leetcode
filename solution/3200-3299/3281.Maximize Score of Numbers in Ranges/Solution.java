// clang-format off
// ============================================================================
// 3281. 范围内整数的最大得分 - 方法一：排序 + 二分查找
// 【题目描述】
// 给你一个整数数组 start 和一个整数 d，代表 n 个区间 [start[i], start[i] + d]。
//
// 你需要选择 n 个整数，其中第 i 个整数必须属于第 i 个区间。所选整数的 得分 定义为所选整数两两之间的 最小 绝对差。
//
// 返回所选整数的 最大可能得分 。
//
// 示例 1：
//
// 输入： start = [6,0,3], d = 2
//
// 输出： 4
//
// 解释：
//
// 可以选择整数 8, 0 和 4 获得最大可能得分，得分为 min(|8 - 0|, |8 - 4|, |0 - 4|)，等于 4。
//
// 示例 2：
//
// 输入： start = [2,6,13,13], d = 5
//
// 输出： 5
//
// 解释：
//
// 可以选择整数 2, 7, 13 和 18 获得最大可能得分，得分为 min(|2 - 7|, |2 - 13|, |2 - 18|, |7 - 13|, |7 - 18|, |13 - 18|)，等于 5。
//
// 提示：
//
// - 2 <= start.length <= 10^5
//
// - 0 <= start[i] <= 10^9
//
// - 0 <= d <= 10^9
//
// 【算法思路】
// 将所有区间按左端点 start 升序排序后，任意合法选法中相邻两数的最小差值即全局最小绝对差。最小差值具有单调性：若最小差值 x 可行，则任意更小差值也可行，因此可以二分答案。
// 检验函数 check(mi) 采用贪心策略：从左到右为每个区间 [st, st+d] 选择尽量小的合法数 max(st, last + mi)，若该值超过右端点 st + d 则当前 mi 不可行。
// 【图示推演】
// 示例: start = [6,0,3], d = 2 -> 排序后区间 [0,2], [3,5], [6,8]
// 二分边界: l = 0, r = 6 + 2 - 0 = 8
// check(4): 选0 -> max(3,0+4)=4<=5 -> max(6,4+4)=8<=8 (可行)
// check(5): 选0 -> max(3,0+5)=5<=5 -> max(6,5+5)=10>8 (不可行)
// 最终最大得分为 4
// 【复杂度分析】
// 时间复杂度 O(n log n + n log M)，空间复杂度 O(log n)（排序栈空间），其中 n 为区间数，M = max(start) + d - min(start)。
// ============================================================================
// clang-format on

class Solution {
    private int[] start;
    private int d;

    public int maxPossibleScore(int[] start, int d) {
        // 按区间左端点升序排序
        Arrays.sort(start);
        this.start = start;
        this.d = d;
        int n = start.length;
        int l = 0, r = start[n - 1] + d - start[0];
        while (l < r) {
            // 向上取整中点，二分查找最大可行间距
            int mid = (l + r + 1) >>> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int mi) {
        long last = Long.MIN_VALUE;
        for (int st : start) {
            // 若 last+mi 超出当前区间右端点 st+d，则不可行
            if (last + mi > st + d) {
                return false;
            }
            // 贪心选择当前区间内不小于 last+mi 的最小整数
            last = Math.max(st, last + mi);
        }
        return true;
    }
}
