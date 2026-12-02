// ============================================================================
// 350. 两个数组的交集 II - 方法一：哈希表（频次计数）
//
// 【算法思路】
// 与 349 题不同，本题要求交集中每个元素出现的次数等于它在两个数组中出现次数的较小值。
// 先使用哈希表（或值域计数数组）cnt 统计 nums1 中每个元素出现的次数；
// 再遍历 nums2 中的每个元素 x：只要 cnt[x] > 0，就将 x 加入答案并将 cnt[x] 减 1（消耗一次可用配额），直至配额耗尽为止。
//
// 【图示推演】
// 以 nums1 = [1, 2, 2, 1], nums2 = [2, 2] 为例：
//   统计 nums1: cnt = {1: 2, 2: 2}
//   遍历 nums2[0]=2: cnt[2]=2 > 0 -> ans=[2], cnt[2] 变为 1
//   遍历 nums2[1]=2: cnt[2]=1 > 0 -> ans=[2, 2], cnt[2] 变为 0
//   返回 [2, 2]
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两数组长度。
// 空间复杂度：O(m)（哈希表存储 nums1 的频次，或 O(V) 值域数组）。
// ============================================================================

public class Solution {
    public int[] Intersect(int[] nums1, int[] nums2) {
        Dictionary<int, int> cnt = new Dictionary<int, int>();
        // 统计 nums1 各元素出现次数
        foreach (int x in nums1) {
            if (cnt.ContainsKey(x)) {
                cnt[x]++;
            } else {
                cnt[x] = 1;
            }
        }
        List<int> ans = new List<int>();
        foreach (int x in nums2) {
            // 若字典中存在该元素且剩余次数大于 0
            if (cnt.ContainsKey(x) && cnt[x] > 0) {
                ans.Add(x);
                // 消耗一次计数配额
                cnt[x]--;
            }
        }
        return ans.ToArray();
    }
}