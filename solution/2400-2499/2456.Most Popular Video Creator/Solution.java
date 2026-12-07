// clang-format off
// ============================================================================
// 2456. 最流行的视频创作者 - 方法一：哈希表
//
// 【题目描述】
// 给你两个字符串数组 creators 和 ids ，和一个整数数组 views ，所有数组的长度都是 n 。平台上第 i 个视频者是 creator[i] ，视频分配的 id 是 ids[i] ，且播放量为 views[i] 。
//
// 视频创作者的 流行度 是该创作者的 所有 视频的播放量的 总和 。请找出流行度 最高 创作者以及该创作者播放量 最大 的视频的 id 。
//
// - 如果存在多个创作者流行度都最高，则需要找出所有符合条件的创作者。
//
// - 如果某个创作者存在多个播放量最高的视频，则只需要找出字典序最小的 id 。
//
// 返回一个二维字符串数组 answer ，其中 answer[i] = [creator_i, id_i] 表示 creator_i 的流行度 最高 且其最流行的视频 id 是 id_i ，可以按任何顺序返回该结果。
//
// 示例 1：
//
// 输入：creators = ["alice","bob","alice","chris"], ids = ["one","two","three","four"], views = [5,10,5,4]
// 输出：[["alice","one"],["bob","two"]]
// 解释：
// alice 的流行度是 5 + 5 = 10 。
// bob 的流行度是 10 。
// chris 的流行度是 4 。
// alice 和 bob 是流行度最高的创作者。
// bob 播放量最高的视频 id 为 "two" 。
// alice 播放量最高的视频 id 是 "one" 和 "three" 。由于 "one" 的字典序比 "three" 更小，所以结果中返回的 id 是 "one" 。
//
// 示例 2：
//
// 输入：creators = ["alice","alice","alice"], ids = ["a","b","c"], views = [1,2,2]
// 输出：[["alice","b"]]
// 解释：
// id 为 "b" 和 "c" 的视频都满足播放量最高的条件。
// 由于 "b" 的字典序比 "c" 更小，所以结果中返回的 id 是 "b" 。
//
// 提示：
//
// - n == creators.length == ids.length == views.length
//
// - 1 <= n <= 10^5
//
// - 1 <= creators[i].length, ids[i].length <= 5
//
// - creators[i] 和 ids[i] 仅由小写英文字母组成
//
// - 0 <= views[i] <= 10^5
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