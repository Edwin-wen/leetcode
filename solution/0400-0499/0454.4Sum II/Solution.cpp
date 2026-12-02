// clang-format off
// ============================================================================
// 454. 四数相加 II - 方法一：分组哈希表
//
// 【算法思路】
// 直接枚举四个数组需要 O(n^4) 时间，可将四个数组分成两组：(nums1, nums2) 与 (nums3, nums4)，将 a + b + c + d = 0 转化为 (a + b) = -(c + d)。
// 首先用二重循环遍历 nums1 和 nums2，利用哈希表 cnt 统计所有两数之和 a + b 出现的次数。
// 随后再用二重循环遍历 nums3 和 nums4，对于每一对 (c, d)，在哈希表中查询 -(c + d) 的出现次数并累加到结果 ans 中。
//
// 【图示推演】
// 以 nums1=[1,2], nums2=[-2,-1], nums3=[-1,2], nums4=[0,2] 为例：
// 1) 统计 nums1+nums2: cnt = {-1:1 (1-2), 0:2 (1-1, 2-2), 1:1 (2-1)}
// 2) 枚举 nums3+nums4 的相反数 -(c+d):
//    (-1,0) -> -( -1 ) = 1, cnt[1]=1 -> ans=1
//    (-1,2) -> -(  1 ) = -1, cnt[-1]=1 -> ans=2
//    (2,0) -> -2(无), (2,2) -> -4(无)，最终返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，两次二重循环各耗时 O(n^2)，哈希表操作均摊 O(1)。
// 空间复杂度：O(n^2)，最坏情况下 nums1 + nums2 有 n^2 个不同的和。
// ============================================================================
// clang-format on

class Solution {
public:
    int fourSumCount(vector<int>& nums1, vector<int>& nums2, vector<int>& nums3, vector<int>& nums4) {
        unordered_map<int, int> cnt;
        // 枚举前两个数组所有元素对，用哈希表统计和 a + b 的频次
        for (int a : nums1) {
            for (int b : nums2) {
                ++cnt[a + b];
            }
        }
        int ans = 0;
        // 枚举后两个数组元素对，累加能与 c + d 凑成 0 的方案数
        for (int c : nums3) {
            for (int d : nums4) {
                // 查询目标值 -(c + d) 在前两组和中出现的次数
                ans += cnt[-(c + d)];
            }
        }
        return ans;
    }
};