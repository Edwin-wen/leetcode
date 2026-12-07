// clang-format off
// ============================================================================
// 3629. 通过质数传送到达终点的最少跳跃次数 - 方法一：预处理 + BFS
// 【算法思路】
// 先用埃氏筛思想预处理出 10^6 以内每个正整数的所有不同质因数列表 factors；随后遍历 nums，将每个下标 i 加入其所有质因数 p 对应的邻接表 g[p] 中。
// 从下标 0 开始做按层广度优先搜索（BFS）：每次从下标 i 可转移到相邻下标 i-1、i+1 以及当 nums[i] 为质数时的传送目标 g[nums[i]]；首次通过质数 nums[i] 传送后立即清空 g[nums[i]]，避免重复遍历，首次到达 n - 1 的层数即为最少跳跃次数。
// 【图示推演】
// 示例 nums = [1, 2, 4, 6]：
//   建表：g[2] = [1, 2, 3], g[3] = [3]
//   第 0 层：q = [0] -> 扩展相邻下标 1
//   第 1 层：q = [1] -> nums[1]=2 触发质数传送 g[2]=[1,2,3] -> 到达终点 3，返回 2
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 M 为数组最大值（不含全局一次筛法预处理）；空间复杂度：O(n log M)。
// ============================================================================
// clang-format on

const int mx = 1e6 + 1;
vector<int> factors[mx];

int init = [] {
    // 预处理 10^6 以内每个数的所有不同质因数
    for (int i = 2; i < mx; ++i) {
        if (factors[i].empty()) {
            for (int j = i; j < mx; j += i) {
                factors[j].push_back(i);
            }
        }
    }
    return 0;
}();

class Solution {
public:
    int minJumps(vector<int>& nums) {
        int n = nums.size();
        unordered_map<int, vector<int>> g;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            // 按质因数 p 收集所有能被 p 整除的数组下标
            for (int p : factors[x]) {
                g[p].push_back(i);
            }
        }
        int ans = 0;
        vector<bool> vis(n, false);
        vis[0] = true;
        queue<int> q;
        q.push(0);
        while (true) {
            queue<int> nq;
            while (!q.empty()) {
                int i = q.front();
                q.pop();
                if (i == n - 1) {
                    return ans;
                }
                // 合并质数传送目标与左右相邻下标作为下一层候选
                vector<int> idx = g[nums[i]];
                idx.push_back(i + 1);
                if (i > 0) {
                    idx.push_back(i - 1);
                }
                for (int j : idx) {
                    if (!vis[j]) {
                        vis[j] = true;
                        nq.push(j);
                    }
                }
                // 清空该质数的传送列表，确保每个质数至多扩展一次
                g[nums[i]].clear();
            }
            q = nq;
            ans++;
        }
    }
};
