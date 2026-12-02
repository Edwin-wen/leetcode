// clang-format off
// ============================================================================
// 1331. 数组序号转换 - 方法一：离散化
// 【算法思路】
// 每个元素的序号只取决于它在去重且升序排列后的数组中的位置（从 1 开始编号）。
// 复制原数组并排序去重得到严格递增数组 t，再遍历原数组 arr，对每个元素二分查找其在 t 中的下标并转换为 1-based 序号。
// 【图示推演】
// 示例: arr = [37, 12, 28, 9, 100, 56, 80, 5, 12]
// 排序去重得 t = [5, 9, 12, 28, 37, 56, 80, 100]
// 二分查找每个元素在 t 中的 1-based 位置:
// 37->5, 12->3, 28->4, 9->2, 100->8, 56->6, 80->7, 5->1, 12->3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均为 O(n log n)。
// 空间复杂度：O(n)，用于存储复制排序后的数组 t。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> arrayRankTransform(vector<int>& arr) {
        vector<int> t = arr;
        sort(t.begin(), t.end());
        // 对副本数组排序并去重，得到严格递增序列 t
        t.erase(unique(t.begin(), t.end()), t.end());
        vector<int> ans;
        for (int x : arr) {
            // 通过 upper_bound 直接得到 1-based 排名
            ans.push_back(upper_bound(t.begin(), t.end(), x) - t.begin());
        }
        return ans;
    }
};