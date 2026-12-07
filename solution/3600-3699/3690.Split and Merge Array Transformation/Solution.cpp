// clang-format off
// ============================================================================
// 3690. 拆分合并数组 - 方法一：BFS
//
// 【算法思路】
// 1. 数组长度 n <= 6，所有可能的状态数至多为 n! <= 720，适合以数组状态为节点、一次拆分合并操作为无权边进行广度优先搜索（BFS）。
// 2. 维护队列 q 和已访问集合 vis；按层扩展时，对当前状态 cur 枚举所有子数组 [l, r]，将其切出后插入剩余数组 remain 的任意位置，生成新状态 nxt。
// 3. 首次从队列中取出等于 nums2 的状态时，当前 BFS 层数 ans 即为最少操作次数。
//
// 【图示推演】
// 示例: nums1 = [3, 1, 2], nums2 = [1, 2, 3]
//   第 0 层: [3, 1, 2] (不等于目标)
//     切出 sub=[3] (l=0,r=0), remain=[1, 2]
//     插入位置 2 -> nxt = [1, 2, 3] (入队)
//   第 1 层: 取出 [1, 2, 3] == target -> 返回 ans = 1
//
// 【复杂度分析】
// 时间复杂度：O(n! * n^4)，至多访问 n! 个状态，每个状态枚举 O(n^2) 个子数组和 O(n) 个插入位置，构造新状态耗时 O(n)。
// 空间复杂度：O(n! * n)，用于存储队列和已访问集合中的状态。
// ============================================================================
// clang-format on

class Solution {
public:
    int minSplitMerge(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        vector<int> target = nums2;
        vector<vector<int>> q{nums1};
        // 用集合记录已访问的数组状态，避免重复搜索
        set<vector<int>> vis;
        vis.insert(nums1);

        for (int ans = 0;; ++ans) {
            vector<vector<int>> t = q;
            q.clear();
            for (auto& cur : t) {
                if (cur == target) {
                    return ans;
                }
                // 枚举所有可拆分的子数组区间 [l, r]
                for (int l = 0; l < n; ++l) {
                    for (int r = l; r < n; ++r) {
                        vector<int> remain;
                        remain.insert(remain.end(), cur.begin(), cur.begin() + l);
                        remain.insert(remain.end(), cur.begin() + r + 1, cur.end());
                        vector<int> sub(cur.begin() + l, cur.begin() + r + 1);
                        // 枚举将子数组 sub 插入剩余数组 remain 的所有位置
                        for (int i = 0; i <= (int) remain.size(); ++i) {
                            vector<int> nxt;
                            nxt.insert(nxt.end(), remain.begin(), remain.begin() + i);
                            nxt.insert(nxt.end(), sub.begin(), sub.end());
                            nxt.insert(nxt.end(), remain.begin() + i, remain.end());

                            // 未访问过的新状态加入下一层队列
                            if (!vis.count(nxt)) {
                                vis.insert(nxt);
                                q.push_back(nxt);
                            }
                        }
                    }
                }
            }
        }
    }
};
