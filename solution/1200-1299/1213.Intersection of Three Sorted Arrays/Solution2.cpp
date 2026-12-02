// clang-format off
// ============================================================================
// 1213. 三个有序数组的交集 - 方法二：二分查找
// 【算法思路】
// 1. 三个数组均严格递增，无需额外计数数组：直接遍历 arr1 中的每个元素 x。
// 2. 分别在 arr2 与 arr3 中二分查找 x，若均存在则将 x 加入结果数组，自然保持升序。
// 【图示推演】
// arr1=[1,2,3,4,5], arr2=[1,2,5,7,9], arr3=[1,3,4,5,8]
// x=1: 在 arr2、arr3 中均二分命中 -> 加入 1
// x=2,3,4: 至少在一侧未命中; x=5: 两侧均命中 -> 结果 [1, 5]
// 【复杂度分析】
// 时间复杂度：O(n1 * (log n2 + log n3))；空间复杂度：O(1)（不计返回结果）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> arraysIntersection(vector<int>& arr1, vector<int>& arr2, vector<int>& arr3) {
        vector<int> ans;
        for (int x : arr1) {
            // 利用有序性在 arr2 和 arr3 中二分查找当前元素 x
            auto i = lower_bound(arr2.begin(), arr2.end(), x);
            auto j = lower_bound(arr3.begin(), arr3.end(), x);
            // 两数组均命中 x 时加入结果
            if (*i == x && *j == x) {
                ans.push_back(x);
            }
        }
        return ans;
    }
};