// clang-format off
// ============================================================================
// 1914. 循环轮转矩阵 - 方法一：逐层模拟
//
// 【算法思路】
// 矩阵由 min(m, n) / 2 个互不相交的同心环组成，每一层的循环轮转相互独立。
// 对第 p 层按顺时针顺序依次收集上、右、下、左四条边的元素存入一维数组 nums，记环长为 l。
// 逆时针轮转 k 次等价于将顺时针数组循环左移 k % l 位，因此只需从下标 k % l 开始依次写回四条边即可。
//
// 【图示推演】
// 以 grid = [[40,10],[30,20]], k = 1 为例（仅第 0 层）：
// 顺时针收集四边：上[40] → 右[10] → 下[20] → 左[30]，得 nums = [40, 10, 20, 30]，l = 4
// k % l = 1，从 nums[1] 开始循环写回四边：
//   上: 10  右: 20  下: 30  左: 40  =>  [[10,20],[40,30]]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，矩阵中每个元素被收集和写回各一次。
// 空间复杂度：O(m + n)，临时数组 nums 最多存储最外层的 2(m + n - 2) 个元素。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> rotateGrid(vector<vector<int>>& grid, int k) {
        int m = grid.size(), n = grid[0].size();
        auto rotate = [&](int p, int k) {
            vector<int> nums;
            // 按顺时针依次收集第 p 层的上、右、下、左四条边元素
            for (int j = p; j < n - p - 1; ++j) {
                nums.push_back(grid[p][j]);
            }
            for (int i = p; i < m - p - 1; ++i) {
                nums.push_back(grid[i][n - p - 1]);
            }
            for (int j = n - p - 1; j > p; --j) {
                nums.push_back(grid[m - p - 1][j]);
            }
            for (int i = m - p - 1; i > p; --i) {
                nums.push_back(grid[i][p]);
            }
            int l = nums.size();
            // 对环长 l 取模，消除整圈无效旋转
            k %= l;
            if (k == 0) {
                return;
            }
            for (int j = p; j < n - p - 1; ++j) {
                // 从偏移量 k 开始循环取元素，等价于逆时针旋转 k 步
                grid[p][j] = nums[k++ % l];
            }
            for (int i = p; i < m - p - 1; ++i) {
                grid[i][n - p - 1] = nums[k++ % l];
            }
            for (int j = n - p - 1; j > p; --j) {
                grid[m - p - 1][j] = nums[k++ % l];
            }
            for (int i = m - p - 1; i > p; --i) {
                grid[i][p] = nums[k++ % l];
            }
        };
        // 从外到内逐层处理 min(m, n) / 2 个同心环
        for (int p = 0; p < min(m, n) / 2; ++p) {
            rotate(p, k);
        }
        return grid;
    }
};