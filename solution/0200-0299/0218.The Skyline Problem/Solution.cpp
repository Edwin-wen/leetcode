// clang-format off
// ============================================================================
// 218. 天际线问题 - 方法一：扫描线 + 大根堆（优先队列）
//
// 【算法思路】
// 天际线高度只会出现在建筑物的左边界或右边界横坐标处。收集所有建筑物的左右边界放入数组 lines 并升序排序，作为扫描线事件。
// 由于 buildings 默认已按左边界升序排列，维护单调指针 city：当扫描到位置 line 时，将左边界 <= line 的建筑加入大根堆（保存高度与右边界）。
// 先弹出堆顶所有右边界 <= line 的过期建筑（右侧开区间不包含 right），此时堆顶高度（堆空则为 0）即为该处的天际线高度；若与前一个关键点高度不同则输出。
//
// 【图示推演】
// 例：buildings = [[2,9,10], [3,7,15], [5,12,12]]
//   边界事件：[2, 3, 5, 7, 9, 12]
//   line=2:  入(10,9) -> 最高 10 -> 输出 [2,10]
//   line=3:  入(15,7) -> 最高 15 -> 输出 [3,15]
//   line=5:  入(12,12) -> 最高仍 15 (与上一点同高，合并跳过)
//   line=7:  (15,7) 过期弹出 -> 堆顶 (12,12) -> 输出 [7,12]
//   line=9:  最高仍 12 (跳过)；line=12: 全弹出 -> 最高 0 -> 输出 [12,0]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序边界点及每座建筑至多入堆出堆一次。
// 空间复杂度：O(n)，存储边界线数组和优先队列。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> getSkyline(vector<vector<int>>& buildings) {
        vector<int> lines;
        for (auto& v : buildings) {
            lines.push_back(v[0]);
            lines.push_back(v[1]);
        }
        sort(lines.begin(), lines.end());
        priority_queue<pair<int, int>> pq;
        vector<vector<int>> skys;
        int city = 0, n = buildings.size();
        for (int line : lines) {
            // 将所有跨越当前扫描线 line 的建筑（左 <= line < 右）加入大根堆
            while (city < n && buildings[city][0] <= line && buildings[city][1] > line) {
                pq.emplace(buildings[city][2], buildings[city][1]);
                ++city;
            }
            // 惰性删除：弹出堆顶所有在 line 处或之前已经结束的建筑
            while (!pq.empty() && pq.top().second <= line) {
                pq.pop();
            }
            int high = pq.empty() ? 0 : pq.top().first;
            // 若当前最大高度与上一个关键点相同，则共线合并跳过
            if (!skys.empty() && skys.back()[1] == high) {
                continue;
            }
            skys.push_back({line, high});
        }
        return skys;
    }
};
