// clang-format off
// ============================================================================
// 2830. 销售利润最大化 - 方法一：排序 + 二分查找 + 动态规划
//
// 【算法思路】
// 将所有购买要约按结束位置 end 从小到大排序，转化为经典的带权区间调度问题。
// 定义 f[i] 表示考虑前 i 个要约能获得的最大金币数。对于第 i 个要约 [s, e, v]：
// 不选它时收益为 f[i - 1]；选它时需找到所有满足 end < s 的要约个数 j（二分查找第一个 >= s 的位置），收益为 f[j] + v。
//
// 【图示推演】
// 以 offers = [[0,0,1], [0,2,2], [1,3,2]] 为例（已按 end 排序）：
//   g = [0, 2, 3], f = [0, 0, 0, 0]
//   i=1: [0,0,1], lower_bound(g, 0)=0 -> f[1] = max(f[0], f[0]+1) = 1
//   i=2: [0,2,2], lower_bound(g, 0)=0 -> f[2] = max(f[1], f[0]+2) = 2
//   i=3: [1,3,2], lower_bound(g, 1)=1 -> f[3] = max(f[2], f[1]+2) = 3
//   最终答案 f[3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为要约数量，排序与 m 次二分查找均为 O(m log m)。
// 空间复杂度：O(m)，用于存储 DP 数组 f 与结束位置数组 g。
// ============================================================================
// clang-format on

class Solution {
    public int maximizeTheProfit(int n, List<List<Integer>> offers) {
        // 按要约结束位置 end 从小到大排序
        offers.sort((a, b) -> a.get(1) - b.get(1));
        n = offers.size();
        int[] f = new int[n + 1];
        int[] g = new int[n];
        for (int i = 0; i < n; ++i) {
            g[i] = offers.get(i).get(1);
        }
        for (int i = 1; i <= n; ++i) {
            var o = offers.get(i - 1);
            // 二分找到第一个 end >= start 的位置 j
            int j = search(g, o.get(0));
            // 状态转移：不选当前要约或选当前要约
            f[i] = Math.max(f[i - 1], f[j] + o.get(2));
        }
        return f[n];
    }

    private int search(int[] nums, int x) {
        int l = 0, r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 寻找首个大于等于 x 的下标（左边界二分）
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}