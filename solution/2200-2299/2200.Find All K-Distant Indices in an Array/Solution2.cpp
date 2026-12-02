// clang-format off
// ============================================================================
// 2200. 找出数组中的所有 K 近邻下标 - 方法二：预处理 + 二分查找
// 【算法思路】
// 先遍历一遍数组，将所有满足 nums[i] == key 的下标按升序存入数组 idx。
// 再枚举每个下标 i，问题转化为判断有序数组 idx 中是否存在元素落在闭区间 [i - k, i + k] 内：用二分查找求第一个 >= i - k 的下标 l 和最后一个 <= i + k 的下标 r，若 l <= r 则说明区间非空，将 i 加入答案。
// 【图示推演】
// 以 nums = [3, 4, 9, 1, 3, 9, 5], key = 9, k = 1 为例：
// 预处理 idx = [2, 5]
// i=0: 查区间 [-1, 1] -> l=0(idx[0]=2), r=-1 -> l > r，不加入
// i=1: 查区间 [0, 2]  -> l=0, r=0 -> l <= r，加入 1
// 依次判断所有 i，得到 [1, 2, 3, 4, 5, 6]
// 【复杂度分析】
// 时间复杂度：O(n log n)，预处理 O(n)，对每个下标执行两次二分 O(log n)。
// 空间复杂度：O(n)，用于存储所有等于 key 的下标数组 idx。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findKDistantIndices(vector<int>& nums, int key, int k) {
        vector<int> idx;
        int n = nums.size();
        for (int i = 0; i < n; ++i) {
            // 预处理收集所有值为 key 的有序下标数组 idx
            if (nums[i] == key) {
                idx.push_back(i);
            }
        }
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            // 二分查找区间 [i - k, i + k] 在 idx 中的左右边界
            auto it1 = lower_bound(idx.begin(), idx.end(), i - k);
            auto it2 = upper_bound(idx.begin(), idx.end(), i + k) - 1;
            // 若左边界不超过右边界，说明区间内存在 key
            if (it1 <= it2) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};