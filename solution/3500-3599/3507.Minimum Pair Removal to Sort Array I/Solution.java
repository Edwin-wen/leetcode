// clang-format off
// ============================================================================
// 3507. 移除最小数对使数组有序 I - 方法一：模拟
// 【算法思路】
// 由于数组长度 n <= 50，每次合并会使数组长度减 1，最多执行 n - 1 次操作，因此可直接按题意模拟。
// 每次循环先检查当前数组是否已非递减；若未有序，则线性扫描所有相邻元素对，找出和最小且最靠左的一对 (k, k + 1)（仅在严格更小时更新以保证最左优先）。
// 将 arr[k] 替换为两数之和并删除 arr[k + 1]，操作次数 ans 加 1，直至数组变为非递减。
// 【图示推演】
// 以 nums = [5, 2, 3, 1] 为例：
//   初始：[5, 2, 3, 1] 非有序 -> 相邻和 [7, 5, 4]，最小为 (3,1)=4 -> 合并得 [5, 2, 4] (ans=1)
//   第 2 轮：[5, 2, 4] 非有序 -> 相邻和 [7, 6]，最小为 (2,4)=6 -> 合并得 [5, 6] (ans=2)
//   第 3 轮：[5, 6] 非递减 -> 结束，返回 2。
// 【复杂度分析】
// 时间复杂度：O(n^2)，最多循环 n - 1 次，每次检查有序性、查找最小相邻对与删除元素均为 O(n)。
// 空间复杂度：O(n)，用于存储操作过程中的动态数组。
// ============================================================================
// clang-format on

class Solution {
    public int minimumPairRemoval(int[] nums) {
        List<Integer> arr = new ArrayList<>();
        for (int x : nums) {
            arr.add(x);
        }
        int ans = 0;
        // 只要列表不是非递减的就继续模拟合并
        while (!isNonDecreasing(arr)) {
            int k = 0;
            int s = arr.get(0) + arr.get(1);
            for (int i = 1; i < arr.size() - 1; ++i) {
                int t = arr.get(i) + arr.get(i + 1);
                // 严格小于时更新，确保多个最小和时选取最左数对
                if (s > t) {
                    s = t;
                    k = i;
                }
            }
            // 替换左侧元素为和并移除右侧元素
            arr.set(k, s);
            arr.remove(k + 1);
            ++ans;
        }
        return ans;
    }

    private boolean isNonDecreasing(List<Integer> arr) {
        for (int i = 1; i < arr.size(); ++i) {
            if (arr.get(i) < arr.get(i - 1)) {
                return false;
            }
        }
        return true;
    }
}
