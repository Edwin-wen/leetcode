// clang-format off
// ============================================================================
// 2456. 最流行的视频创作者 - 方法一：哈希表
//
// 【算法思路】
// 使用两个哈希表：cnt[c] 累计创作者 c 的总播放量（注意总播放量可能超过 32 位整型上限，需使用 64 位整数），d[c] 记录创作者 c 播放量最高（播放量相同时视频 id 字典序最小）的视频下标。
// 遍历所有视频同步更新 cnt 和 d；随后找出所有创作者中的最大总播放量 mx，最后收集所有满足 cnt[c] == mx 的 [c, ids[d[c]]] 即可。
//
// 【图示推演】
// 示例：creators = [「alice」,「bob」,「alice」,「chris」], ids = [「one」,「two」,「three」,「four」], views = [5,10,5,4]
// 聚合结果: cnt = {alice:10, bob:10, chris:4}
// 最优视频: d[alice]=0(「one」<「three」), d[bob]=1(「two」), d[chris]=3
// 最大流行度 mx = 10 -> 返回 [[「alice」,「one」], [「bob」,「two」]]
//
// 【复杂度分析】
// - 时间复杂度：O(n * L)，其中 n 为视频数，L 为字符串平均长度（哈希与比较开销）。
// - 空间复杂度：O(n * L)，两个哈希表存储创作者映射。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        int n = ids.length;
        Map<String, Long> cnt = new HashMap<>(n);
        Map<String, Integer> d = new HashMap<>(n);
        for (int k = 0; k < n; ++k) {
            String c = creators[k], i = ids[k];
            long v = views[k];
            // 用 Long 累加每位创作者的总播放量避免 int 溢出
            cnt.merge(c, v, Long::sum);
            // 更新创作者播放量最大且 id 字典序最小的视频下标
            if (!d.containsKey(c) || views[d.get(c)] < v
                || (views[d.get(c)] == v && ids[d.get(c)].compareTo(i) > 0)) {
                d.put(c, k);
            }
        }
        long mx = 0;
        for (long x : cnt.values()) {
            mx = Math.max(mx, x);
        }
        List<List<String>> ans = new ArrayList<>();
        for (var e : cnt.entrySet()) {
            // 将所有总播放量等于 mx 的创作者与最优视频加入结果
            if (e.getValue() == mx) {
                String c = e.getKey();
                ans.add(List.of(c, ids[d.get(c)]));
            }
        }
        return ans;
    }
}