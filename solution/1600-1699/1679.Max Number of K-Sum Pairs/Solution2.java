// clang-format off
// ============================================================================
// 1679. K 和数对的最大数目 - 方法二：哈希表
//
// 【算法思路】
// 用哈希表 cnt 记录已遍历但尚未配对的各元素剩余出现次数。
// 遍历数组中的每个元素 x：若 k - x 在 cnt 中计数大于 0，说明可以凑成一对，答案加一并将 cnt[k - x] 减一；
// 否则将 x 存入哈希表等待后续元素配对。
//
// 【图示推演】
// 以 nums = [3, 1, 3, 4, 3], k = 6 为例：
//   x=3: cnt[3]=0 -> 存入 cnt={3:1}
//   x=1: cnt[5]=0 -> 存入 cnt={3:1, 1:1}
//   x=3: cnt[3]=1 > 0 -> 配对成功 ans=1, cnt={3:0, 1:1}
//   x=4, 3 均无法配对 -> 最终返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历数组，哈希表操作均摊 O(1)。
// 空间复杂度：O(n)，哈希表最多存储 n 个元素。
// ============================================================================
// clang-format on

class Solution {
    public int maxOperations(int[] nums, int k) {
        // 哈希表记录未配对元素的剩余频次
        Map<Integer, Integer> cnt = new HashMap<>();
        int ans = 0;
        for (int x : nums) {
            // 存在补数 k-x 时配对成功，计数归零则移除键
            if (cnt.containsKey(k - x)) {
                ++ans;
                if (cnt.merge(k - x, -1, Integer::sum) == 0) {
                    cnt.remove(k - x);
                }
            } else {
                // 否则累加当前元素出现次数
                cnt.merge(x, 1, Integer::sum);
            }
        }
        return ans;
    }
}