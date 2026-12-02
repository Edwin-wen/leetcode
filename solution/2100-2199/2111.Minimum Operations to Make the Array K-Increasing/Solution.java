// clang-format off
// ============================================================================
// 2111. 使数组 K 递增的最少操作次数 - 方法一：分组 + 最长非递减子序列（二分贪心）
// 【算法思路】
// K 递增条件 arr[i-k] <= arr[i] 将原数组按索引模 k 的余数拆分为 k 条相互独立的子序列 arr[i::k]。
// 要使单条子序列变为非递减且修改次数最少，只需保留其最长非递减子序列（LNDS），修改其余元素，即最少操作数 = 组长度 - LNDS 长度。
// 利用贪心 + 二分（upper_bound / bisect_right）维护数组 t，t[len-1] 表示长度为 len 的非递减子序列的最小末尾元素，在 O(L log L) 内求得每组 LNDS 长度。
// 【图示推演】
// 示例: arr = [4, 1, 5, 2, 6, 2], k = 2
// 余数 0 组: [4, 5, 6] -> t 演进 [4] -> [4,5] -> [4,5,6], LNDS=3, 操作数 3-3=0
// 余数 1 组: [1, 2, 2] -> t 演进 [1] -> [1,2] -> [1,2,2] (upper_bound 允许相等), LNDS=3, 操作数 3-3=0
// 总最少操作数 = 0 + 0 = 0
// 【复杂度分析】
// 时间复杂度：O(n log(n / k))，k 组长度之和为 n，每组二分求最长非递减子序列。
// 空间复杂度：O(n / k)，用于存储单组子序列及贪心数组 t。
// ============================================================================
// clang-format on

class Solution {
    public int kIncreasing(int[] arr, int k) {
        int n = arr.length;
        int ans = 0;
        // 按模 k 余数拆分出 k 组子序列，分别计算最少修改次数
        for (int i = 0; i < k; ++i) {
            List<Integer> t = new ArrayList<>();
            for (int j = i; j < n; j += k) {
                t.add(arr[j]);
            }
            ans += lis(t);
        }
        return ans;
    }

    private int lis(List<Integer> arr) {
        List<Integer> t = new ArrayList<>();
        for (int x : arr) {
            // 二分查找首个严格大于 x 的位置以维护非递减子序列的最小末尾
            int idx = searchRight(t, x);
            if (idx == t.size()) {
                t.add(x);
            } else {
                t.set(idx, x);
            }
        }
        return arr.size() - t.size();
    }

    // 手写 upper_bound 二分查找，保证相等元素排在后面
    private int searchRight(List<Integer> arr, int x) {
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr.get(mid) > x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}