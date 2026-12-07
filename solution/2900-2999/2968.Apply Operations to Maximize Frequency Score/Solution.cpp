// clang-format off
// ============================================================================
// 2968. 执行操作使频率分数最大 - 方法一：排序 + 前缀和 + 二分查找
//
// 【算法思路】
// 将 nums 升序排序后，若要将某子集变为相同值且操作次数最少，最优选择必为一段连续子数组 [i, j)，并将所有元素变为该段的中位数 x = nums[(i + j) / 2]。
// 由于长度 mid 可行时所有更短长度也必然可行，答案具有单调性，可二分枚举最大频率 mid ∈ [0, n]。
// 预处理前缀和数组 s，对每个长度为 mid 的窗口 [i, j) 可在 O(1) 时间内算出左半段增至 x 与右半段减至 x 的总代价 left + right，判断是否存在 <= k 的窗口。
//
// 【图示推演】
// 以 nums = [1, 2, 6, 4], k = 3 为例：
//   排序后：[1, 2, 4, 6]，前缀和 s = [0, 1, 3, 7, 13]
//   二分 mid = 3：
//     窗口 [0, 3) = [1, 2, 4]，中位数 x = 2：
//       left = 1*2 - (1-0) = 1，right = (7-1) - 2*2 = 2 -> 总代价 3 <= 3 √
//   二分 mid = 4：窗口 [1, 2, 4, 6]，中位数 x = 4，总代价 7 > 3 ×
//   最终最大频率分数为 3
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，二分 O(log n) 轮且每轮线性检查 O(n)。
// 空间复杂度：O(n)，存储前缀和数组 s。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxFrequencyScore(vector<int>& nums, long long k) {
        sort(nums.begin(), nums.end());
        int n = nums.size();
        vector<long long> s(n + 1, 0);
        for (int i = 1; i <= n; i++) {
            // 构建排序后数组的前缀和，便于 O(1) 计算区间变中位数的代价
            s[i] = s[i - 1] + nums[i - 1];
        }

        int l = 0, r = n;
        while (l < r) {
            // 二分枚举可达到的最大频率分数 mid
            int mid = (l + r + 1) >> 1;
            bool ok = false;

            for (int i = 0; i <= n - mid; i++) {
                int j = i + mid;
                int x = nums[(i + j) / 2];
                // 分别计算窗口左半部分升至中位数 x、右半部分降至 x 的操作次数
                long long left = ((i + j) / 2 - i) * (long long) x - (s[(i + j) / 2] - s[i]);
                long long right = (s[j] - s[(i + j) / 2]) - ((j - (i + j) / 2) * (long long) x);

                // 存在总代价 <= k 的窗口即说明频率 mid 可行
                if (left + right <= k) {
                    ok = true;
                    break;
                }
            }

            if (ok) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }

        return l;
    }
};