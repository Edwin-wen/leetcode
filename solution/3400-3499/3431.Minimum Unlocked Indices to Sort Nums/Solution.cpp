// clang-format off
// ============================================================================
// 3431. 对数字排序的最小解锁下标 - 方法一：脑筋急转弯
//
// 【算法思路】
// 由于仅允许差值为 1 的相邻元素交换（即 2 与 1、3 与 2），3 永远无法越过 1；因此若最左边的 3 出现在最右边的 1 之前（first3 < last1），必然无解返回 -1。
// 要将所有 1 移到 2 左侧，区间 [first2, last1) 内的所有下标都必须可交换（未锁定）；同理要将所有 2 移到 3 左侧，区间 [first3, last2) 内的所有下标也必须未锁定。
// 一次遍历求出 first2、first3、last1、last2，再统计落在上述两个区间并集内且 locked[i] == 1 的下标个数即可。
//
// 【图示推演】
// 示例: nums = [1, 2, 1, 1, 3, 2, 2], locked = [1, 0, 1, 1, 0, 1, 0]
//   first2=1, last1=3 -> 需解锁区间 [1, 3) = {1, 2}，其中 locked[2]=1
//   first3=4, last2=6 -> 需解锁区间 [4, 6) = {4, 5}，其中 locked[5]=1
//   first3(4) >= last1(3) 有解，共需解锁下标 2 和 5 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n)，遍历 nums 和 locked 各一次。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int minUnlockedIndices(vector<int>& nums, vector<int>& locked) {
        int n = nums.size();
        int first2 = n, first3 = n;
        int last1 = -1, last2 = -1;

        // 一次遍历记录 2/3 首次出现位置与 1/2 最后出现位置
        for (int i = 0; i < n; ++i) {
            if (nums[i] == 1) {
                last1 = i;
            } else if (nums[i] == 2) {
                first2 = min(first2, i);
                last2 = i;
            } else {
                first3 = min(first3, i);
            }
        }

        // 3 无法与 1 直接交换，若存在 3 在 1 之前则无解
        if (first3 < last1) {
            return -1;
        }

        int ans = 0;
        for (int i = 0; i < n; ++i) {
            // 统计落在 [first2, last1) 或 [first3, last2) 内且被锁定的下标数
            if (locked[i] == 1 && ((first2 <= i && i < last1) || (first3 <= i && i < last2))) {
                ++ans;
            }
        }

        return ans;
    }
};
