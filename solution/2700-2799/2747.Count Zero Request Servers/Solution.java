// clang-format off
// ============================================================================
// 2747. 统计没有收到请求的服务器数目 - 方法一：离线查询 + 排序 + 双指针
// 【题目描述】
// 给你一个整数 n ，表示服务器的总数目，再给你一个下标从 0 开始的 二维 整数数组 logs ，其中 logs[i] = [server_id, time] 表示 id 为 server_id 的服务器在 time 时收到了一个请求。
//
// 同时给你一个整数 x 和一个下标从 0 开始的整数数组 queries 。
//
// 请你返回一个长度等于 queries.length 的数组 arr ，其中 arr[i] 表示在时间区间 [queries[i] - x, queries[i]] 内没有收到请求的服务器数目。
//
// 注意时间区间是个闭区间。
//
// 示例 1：
//
// 输入：n = 3, logs = [[1,3],[2,6],[1,5]], x = 5, queries = [10,11]
// 输出：[1,2]
// 解释：
// 对于 queries[0]：id 为 1 和 2 的服务器在区间 [5, 10] 内收到了请求，所以只有服务器 3 没有收到请求。
// 对于 queries[1]：id 为 2 的服务器在区间 [6,11] 内收到了请求，所以 id 为 1 和 3 的服务器在这个时间段内没有收到请求。
//
// 示例 2：
//
// 输入：n = 3, logs = [[2,4],[2,1],[1,2],[3,1]], x = 2, queries = [3,4]
// 输出：[0,1]
// 解释：
// 对于 queries[0]：区间 [1, 3] 内所有服务器都收到了请求。
// 对于 queries[1]：只有 id 为 3 的服务器在区间 [2,4] 内没有收到请求。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 1 <= logs.length <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - logs[i].length == 2
//
// - 1 <= logs[i][0] <= n
//
// - 1 <= logs[i][1] <= 10^6
//
// - 1 <= x <= 10^5
//
// - x < queries[i] <= 10^6
//
// 【算法思路】
// 1. 将日志按时间升序排序，同时将所有查询连同原始下标按查询时间升序排序（离线处理）。
// 2. 维护滑动窗口 [r - x, r]：右指针 k 将时间 <= r 的日志加入哈希表计数，左指针 j 将时间 < r - x 的日志移出（计数归零时删除键）。
// 3. 此时哈希表大小即为窗口内收到过请求的服务器种数，n 减去该值即得当前查询答案。
// 【图示推演】
// 例: n=3, logs=[[1,3],[1,5],[2,6]] (已按时间排序), x=5, queries=[10,11]
// q=10 -> 窗口[5,10]: k 纳入 [1,3],[1,5],[2,6]; j 移出 [1,3] -> 活跃={1,2} -> ans=3-2=1
// q=11 -> 窗口[6,11]: k 不动; j 移出 [1,5] -> 活跃={2} -> ans=3-1=2
// 【复杂度分析】
// 时间复杂度：O(l log l + m log m)；空间复杂度：O(l + m)，其中 l 为日志数，m 为查询数。
// ============================================================================
// clang-format on

class Solution {
    public int[] countServers(int n, int[][] logs, int x, int[] queries) {
        // 将日志按请求时间戳升序排序
        Arrays.sort(logs, (a, b) -> a[1] - b[1]);
        int m = queries.length;
        int[][] qs = new int[m][0];
        for (int i = 0; i < m; ++i) {
            qs[i] = new int[] {queries[i], i};
        }
        // 离线查询：按查询时间升序排序并保留原下标
        Arrays.sort(qs, (a, b) -> a[0] - b[0]);
        Map<Integer, Integer> cnt = new HashMap<>();
        int[] ans = new int[m];
        int j = 0, k = 0;
        for (var q : qs) {
            int r = q[0], i = q[1];
            int l = r - x;
            // 右指针 k 扩展：纳入时间不超过 r 的日志
            while (k < logs.length && logs[k][1] <= r) {
                cnt.merge(logs[k++][0], 1, Integer::sum);
            }
            // 左指针 j 收缩：移除时间早于 l 的过期日志
            while (j < logs.length && logs[j][1] < l) {
                if (cnt.merge(logs[j][0], -1, Integer::sum) == 0) {
                    cnt.remove(logs[j][0]);
                }
                j++;
            }
            // 总服务器数减去活跃服务器种数即为无请求服务器数
            ans[i] = n - cnt.size();
        }
        return ans;
    }
}