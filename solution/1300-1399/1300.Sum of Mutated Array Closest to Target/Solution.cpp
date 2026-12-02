// clang-format off
// ============================================================================
// 1300. 转变数组后最接近目标值的数组和 - 方法一：排序 + 前缀和 + 二分查找 + 枚举
// 【算法思路】
// 将数组 arr 排序并预处理前缀和数组 s，对于任意阈值 value，数组中不超过 value 的元素保持不变，大于 value 的元素全部变为 value。
// 从小到大枚举 value ∈ [0, max(arr)]，用二分查找定位首个大于 value 的下标 i，即可 O(1) 算出转变后数组和 s[i] + (n - i) * value，严格更接近 target 时更新答案以保证同差值时取最小 value。
// 【图示推演】
// 示例: arr = [4, 9, 3], target = 10
// 排序后 arr = [3, 4, 9], 前缀和 s = [0, 3, 7, 16]
// value=3: i=1 (首个>3的下标) -> sum=s[1]+2*3=9,  diff=|9-10|=1 -> ans=3
// value=4: i=2 (首个>4的下标) -> sum=s[2]+1*4=11, diff=|11-10|=1 (不严格小于1，保持 ans=3)
// value=5: i=2 -> sum=7+5=12, diff=2 -> 最终返回 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + M log n)，其中 M = max(arr)，排序耗时 O(n log n)，枚举 value 并二分耗时 O(M log n)。
// 空间复杂度：O(n)，用于存储前缀和数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int findBestValue(vector<int>& arr, int target) {
        // 排序以便通过二分划分小于等于与大于 value 的元素
        sort(arr.begin(), arr.end());
        int n = arr.size();
        int s[n + 1];
        s[0] = 0;
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            // 预处理排序后数组的前缀和数组 s
            s[i + 1] = s[i] + arr[i];
            mx = max(mx, arr[i]);
        }
        int ans = 0, diff = 1 << 30;
        for (int value = 0; value <= mx; ++value) {
            // 二分查找首个大于 value 的元素下标 i
            int i = upper_bound(arr.begin(), arr.end(), value) - arr.begin();
            int d = abs(s[i] + (n - i) * value - target);
            // 仅在差值严格更小时更新，保证平局时取更小的 value
            if (diff > d) {
                diff = d;
                ans = value;
            }
        }
        return ans;
    }
};