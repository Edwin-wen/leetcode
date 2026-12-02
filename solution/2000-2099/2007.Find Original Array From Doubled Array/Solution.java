// clang-format off
// ============================================================================
// 2007. 从双倍数组中还原原数组 - 方法一：排序 + 贪心计数
//
// 【算法思路】
// 若 changed 是合法的双倍数组，则其中尚未配对的最小元素 x 必然属于原数组（不存在更小的 x/2 与之配对），必须与 2x 配对。
// 先对 changed 升序排序并统计每个值的频次 cnt；再从小到大遍历每个元素 x：若 cnt[x] == 0 说明已被当作某更小数的两倍消耗掉，直接跳过。
// 否则先将 cnt[x] 减 1（同时正确处理 x == 0 的情况），检查 2x 是否存在且剩余频次 > 0；若不足则无法还原返回空数组，否则消耗一个 2x 并将 x 加入答案。
//
// 【图示推演】
// 以 changed = [1, 3, 4, 2, 6, 8] 为例，排序后 [1, 2, 3, 4, 6, 8]：
//   x=1: 消耗 1 和 2 -> ans=[1]
//   x=2: cnt[2]==0 跳过
//   x=3: 消耗 3 和 6 -> ans=[1, 3]
//   x=4: 消耗 4 和 8 -> ans=[1, 3, 4]  ==> 返回 [1, 3, 4]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 changed 的长度。
// 空间复杂度：O(n + M) 或 O(n)，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
    public int[] findOriginalArray(int[] changed) {
        int n = changed.length;
        // 升序排序并统计各数值出现频次
        Arrays.sort(changed);
        int[] cnt = new int[changed[n - 1] + 1];
        for (int x : changed) {
            ++cnt[x];
        }
        int[] ans = new int[n >> 1];
        int i = 0;
        for (int x : changed) {
            // 跳过已被配对消耗的元素
            if (cnt[x] == 0) {
                continue;
            }
            --cnt[x];
            int y = x << 1;
            // 若 2x 越界或无剩余次数，说明不是合法双倍数组
            if (y >= cnt.length || cnt[y] <= 0) {
                return new int[0];
            }
            --cnt[y];
            ans[i++] = x;
        }
        return ans;
    }
}