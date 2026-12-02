// clang-format off
// ============================================================================
// 954. 二倍数对数组 - 方法一：哈希表 + 按绝对值排序
// 【算法思路】
// 统计每个数的出现频次 freq。数字 0 只能与自身配对，若 freq[0] 为奇数则直接返回 false。
// 将所有不同的键按绝对值从小到大排序：对于当前绝对值最小的数 k，它无法作为更小绝对值数的 2 倍，只能与 2 * k 配对。若 freq[2 * k] < freq[k] 则无法配对返回 false；否则扣除 freq[2 * k] -= freq[k]，继续处理下一个键。
// 【图示推演】
// 例：arr = [4, -2, 2, -4]
// freq = {-2:1, 2:1, -4:1, 4:1}，按绝对值排序 keys = [-2, 2, -4, 4]
// k=-2：freq[-4]=1 >= 1 -> freq[-4]=0；k=2：freq[4]=1 >= 1 -> freq[4]=0
// k=-4, 4：剩余频次均为 0，全部配对成功，返回 true。
// 【复杂度分析】
// 时间复杂度：O(n log n)，瓶颈在于对不同键排序。空间复杂度：O(n)，存储频次哈希表。
// ============================================================================
// clang-format on

class Solution {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int v : arr) {
            freq.put(v, freq.getOrDefault(v, 0) + 1);
        }
        // 0 只能自配对，奇数个直接失败
        if ((freq.getOrDefault(0, 0) & 1) != 0) {
            return false;
        }
        List<Integer> keys = new ArrayList<>(freq.keySet());
        // 按绝对值从小到大排序所有键
        keys.sort(Comparator.comparingInt(Math::abs));
        for (int k : keys) {
            // 验证 2*k 的剩余频次是否足够并扣除
            if (freq.getOrDefault(k << 1, 0) < freq.get(k)) {
                return false;
            }
            freq.put(k << 1, freq.getOrDefault(k << 1, 0) - freq.get(k));
        }
        return true;
    }
}