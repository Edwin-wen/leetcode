// clang-format off
// ============================================================================
// 1333. 餐厅过滤器 - 方法一：排序
// 【算法思路】
// 先将 restaurants 按评分 rating 降序排序，若 rating 相同则按编号 id 降序排序。
// 随后线性遍历排序后的餐厅列表，过滤保留满足 veganFriendlyi >= veganFriendly、pricei <= maxPrice 且 distancei <= maxDistance 的餐厅 id 即可。
// 【图示推演】
// 示例: restaurants = [[1,4,1,40,10],[2,8,0,50,5],[3,8,1,30,4],[4,10,0,10,3],[5,1,1,15,1]]
// 按 (-rating, -id) 排序后顺序: id = [4, 3, 2, 1, 5]
// 过滤条件 vegan>=1, price<=50, dist<=10:
// 4(vegan=0 淘汰), 3(通过), 2(vegan=0 淘汰), 1(通过), 5(通过) -> 返回 [3, 1, 5]
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，过滤耗时 O(n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> filterRestaurants(vector<vector<int>>& restaurants, int veganFriendly, int maxPrice, int maxDistance) {
        // 按评分降序、评分相同时按 id 降序排序
        sort(restaurants.begin(), restaurants.end(), [](const vector<int>& a, const vector<int>& b) {
            if (a[1] != b[1]) {
                return a[1] > b[1];
            }
            return a[0] > b[0];
        });
        vector<int> ans;
        for (auto& r : restaurants) {
            // 筛选满足素食、价格与距离限制的餐厅
            if (r[2] >= veganFriendly && r[3] <= maxPrice && r[4] <= maxDistance) {
                // 收集符合条件的餐厅 id
                ans.push_back(r[0]);
            }
        }
        return ans;
    }
};