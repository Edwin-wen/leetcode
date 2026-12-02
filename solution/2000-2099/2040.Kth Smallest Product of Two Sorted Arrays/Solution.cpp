// clang-format off
// ============================================================================
// 2040. 两个有序数组的第 K 小乘积 - 方法一：二分查找
// 【算法思路】
// 乘积总数可达 m*n，不能直接枚举。由于「乘积 <= p 的个数」随 p 单调不减，可在值域 [-M, M] 上二分答案 p，找到最小的使 count(p) >= k 的 p。
// 计算 count(p) 时枚举 nums1 中的每个元素 x：若 x > 0，x*nums2[j] 单调递增，二分找首个 > p 的位置；若 x < 0，单调递减，二分找首个 <= p 的位置；若 x == 0，当 p >= 0 时贡献 n。
// 【图示推演】
// 示例：nums1 = [-4, -2, 0, 3], nums2 = [2, 4], k = 6
// 最大绝对值乘积 M = 4 * 4 = 16，值域二分 [-16, 16]：
//   mid = 0：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 2，x=3 贡献 0 -> count(0) = 6 >= 6，收缩右边界 r = 0
//   mid = -1：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 0，x=3 贡献 0 -> count(-1) = 4 < 6，收缩左边界 l = 0
// 最终 l == r == 0，第 6 小乘积为 0。
// 【复杂度分析】
// 时间复杂度：O(m log n log M)，其中 m、n 为两数组长度，M 为最大可能乘积绝对值。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long kthSmallestProduct(vector<int>& nums1, vector<int>& nums2, long long k) {
        int m = nums1.size(), n = nums2.size();
        int a = max(abs(nums1[0]), abs(nums1[m - 1]));
        int b = max(abs(nums2[0]), abs(nums2[n - 1]));
        // 计算可能乘积的最大绝对值上界，确定外层二分值域 [-r, r]
        long long r = 1LL * a * b;
        long long l = -r;
        auto count = [&](long long p) {
            long long cnt = 0;
            for (int x : nums1) {
                if (x > 0) {
                    int l = 0, r = n;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        // x > 0 时乘积随下标递增，二分查找首个乘积大于 p 的位置
                        if (1LL * x * nums2[mid] > p) {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    cnt += l;
                } else if (x < 0) {
                    int l = 0, r = n;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        // x < 0 时乘积随下标递减，二分查找首个乘积小于等于 p 的位置
                        if (1LL * x * nums2[mid] <= p) {
                            r = mid;
                        } else {
                            l = mid + 1;
                        }
                    }
                    cnt += n - l;
                } else if (p >= 0) {
                    cnt += n;
                }
            }
            return cnt;
        };
        while (l < r) {
            // 外层二分乘积阈值 mid，寻找满足 count(mid) >= k 的最小值
            long long mid = (l + r) >> 1;
            if (count(mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
};