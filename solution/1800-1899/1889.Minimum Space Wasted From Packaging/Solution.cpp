// clang-format off
// ============================================================================
// 1889. 装包裹的最小浪费空间 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 总浪费空间 = 所有箱子尺寸之和 - 所有包裹尺寸之和，因此只需最小化某供应商提供的箱子总空间。
// 先将 packages 升序排序。枚举每个供应商并将其箱子尺寸 box 升序排序；若最大箱子仍小于最大包裹则跳过。
// 维护待装箱包裹起点指针 i，从小到大遍历箱子尺寸 b，用二分查找（upper_bound）找到第一个大于 b 的包裹下标 j，则区间 [i, j-1] 的 j - i 个包裹均装入尺寸为 b 的箱子，累加 (j - i) * b 并更新 i = j。
//
// 【图示推演】
// 示例: packages = [2, 3, 5], boxes = [[4, 8], [2, 8]]
// 供应商 0 ([4, 8]): b=4 -> j=2(装2,3), s=2*4=8; b=8 -> j=3(装5), s=8+1*8=16
// 供应商 1 ([2, 8]): b=2 -> j=1(装2), s=2; b=8 -> j=3(装3,5), s=2+2*8=18
// 最小总箱子空间 ans = 16，浪费空间 = 16 - (2+3+5) = 6
//
// 【复杂度分析】
// - 时间复杂度：O(n log n + L log L + L log n)，其中 n 为包裹数，L 为所有供应商箱子总数。
// - 空间复杂度：O(log n + log L)，为排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minWastedSpace(vector<int>& packages, vector<vector<int>>& boxes) {
        int n = packages.size(), m = boxes.size();
        sort(packages.begin(), packages.end());
        const int mod = 1e9 + 7;
        const long long inf = 1LL << 62;
        long long ans = inf;
        for (auto& box : boxes) {
            sort(box.begin(), box.end());
            // 若该供应商最大箱子装不下最大包裹，直接跳过
            if (packages.back() > box.back()) {
                continue;
            }
            int i = 0;
            long long s = 0;
            for (auto& b : box) {
                // 二分查找第一个大于当前箱子尺寸 b 的包裹位置 j
                int j = upper_bound(packages.begin() + i, packages.end(), b) - packages.begin();
                // 将区间 [i, j-1] 的所有包裹装入尺寸 b 的箱子并累加总空间
                s += 1LL * (j - i) * b;
                i = j;
            }
            ans = min(ans, s);
        }
        return ans == inf ? -1 : (ans - accumulate(packages.begin(), packages.end(), 0LL)) % mod;
    }
};