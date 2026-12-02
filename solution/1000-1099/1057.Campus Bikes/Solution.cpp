// clang-format off
// ============================================================================
// 1057. 校园自行车分配 - 方法一：全对枚举 + 三元组排序
//
// 【算法思路】
// 题目要求优先分配曼哈顿距离最小的人车对；距离相同时选工人编号更小者；再相同时选自行车编号更小者。
// 枚举全部 n * m 个工人与自行车的组合，构造三元组 (dist, i, j) 并按字典序升序排列，然后依次扫描并用两个布尔数组保证每人、每车最多只被分配一次。
//
// 【图示推演】
// workers = [[0,0],[2,1]], bikes = [[1,2],[3,3]]
// 枚举全部距离三元组 (dist, worker, bike)：
//   (2, 1, 0), (3, 0, 0), (3, 1, 1), (6, 0, 1)  (排序后)
// 依次分配: (2,1,0)->工人1配车0; (3,0,0)车0已用跳过; (3,1,1)人1已配跳过; (6,0,1)->工人0配车1
// 最终返回 ans = [1, 0]
//
// 【复杂度分析】
// 时间复杂度：O(nm log(nm))，排序全部人车对占主导；空间复杂度：O(nm)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> assignBikes(vector<vector<int>>& workers, vector<vector<int>>& bikes) {
        int n = workers.size(), m = bikes.size();
        vector<tuple<int, int, int>> arr(n * m);
        for (int i = 0, k = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                // 计算工人 i 与自行车 j 的曼哈顿距离并打包为三元组
                int dist = abs(workers[i][0] - bikes[j][0]) + abs(workers[i][1] - bikes[j][1]);
                arr[k++] = {dist, i, j};
            }
        }
        // tuple 默认按 (dist, i, j) 字典序升序排列，恰好契合题目优先级
        sort(arr.begin(), arr.end());
        vector<bool> vis1(n), vis2(m);
        vector<int> ans(n);
        for (auto& [_, i, j] : arr) {
            // 仅当工人 i 与自行车 j 均未分配时才完成配对并打上标记
            if (!vis1[i] && !vis2[j]) {
                vis1[i] = true;
                vis2[j] = true;
                ans[i] = j;
            }
        }
        return ans;
    }
};