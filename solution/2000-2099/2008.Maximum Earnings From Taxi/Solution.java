// clang-format off
// ============================================================================
// 2008. 出租车的最大盈利 - 方法一：记忆化搜索 + 二分查找
//
// 【算法思路】
// 将订单按起点 start 升序排序，定义 dfs(i) 表示从第 i 个订单开始考虑所能获得的最大盈利。
// 对于第 i 个订单，有两种决策：不接单则转移到 dfs(i + 1)；接单则通过二分查找定位第一个满足 start_j >= end_i 的后续订单 j，收益为 (end_i - start_i + tip_i) + dfs(j)。
// 取两者较大值并用数组 f 记忆化缓存，避免重复子问题计算。
//
// 【图示推演】
// 以 rides = [[1,5,1], [2,5,4]]（已按起点排序）为例：
//   dfs(1): 接 [2,5,4] 得 5-2+4=7, 不接得 0 ==> f[1]=7
//   dfs(0): 接 [1,5,1] 得 5-1+1=5 + dfs(2)=5; 不接得 dfs(1)=7 ==> f[0]=7
//   最终返回 dfs(0) = 7
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为 rides 的长度，排序与每次二分均为 O(log m)。
// 空间复杂度：O(m)。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int[][] rides;
    private Long[] f;

    public long maxTaxiEarnings(int n, int[][] rides) {
        // 按起点升序排序，使后续相容订单位于右侧连续区间
        Arrays.sort(rides, (a, b) -> a[0] - b[0]);
        m = rides.length;
        f = new Long[m];
        this.rides = rides;
        return dfs(0);
    }

    private long dfs(int i) {
        if (i >= m) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int[] r = rides[i];
        int st = r[0], ed = r[1], tip = r[2];
        // 二分查找起点 >= ed 的最小下标 j
        int j = search(ed, i + 1);
        // 记忆化保存不接单与接单两种选择的最大盈利
        return f[i] = Math.max(dfs(i + 1), dfs(j) + ed - st + tip);
    }

    private int search(int x, int l) {
        int r = m;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (rides[mid][0] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}
