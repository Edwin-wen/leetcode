// clang-format off
// ============================================================================
// 3391. 设计一个高效的层跟踪三维二进制矩阵 - 方法一：每层计数 + 有序集合
// 【题目描述】
// 给定一个 n x n x n 的 二进制 三维数组 matrix。
//
// 实现 Matrix3D 类：
//
// - Matrix3D(int n) 用三维二进制数组 matrix 初始化对象，其中 所有 元素都初始化为 0。
//
// - void setCell(int x, int y, int z) 将 matrix[x][y][z] 的值设为 1。
//
// - void unsetCell(int x, int y, int z) 将 matrix[x][y][z] 的值设为 0。
//
// - int largestMatrix() 返回包含最多 1 的 matrix[x] 的下标 x。如果这样的对应值有多个，返回 最大的 x。
//
// 示例 1：
//
// 输入：
//
// ["Matrix3D", "setCell", "largestMatrix", "setCell", "largestMatrix", "setCell", "largestMatrix"]
//
// [[3], [0, 0, 0], [], [1, 1, 2], [], [0, 0, 1], []]
//
// 输出：
//
// [null, null, 0, null, 1, null, 0]
//
// 解释：
//
// Matrix3D matrix3D = new Matrix3D(3); // 初始化一个 3 x 3 x 3 的三维数组 matrix，用全 0 填充。
//
// matrix3D.setCell(0, 0, 0); // 将 matrix[0][0][0] 设为 1。
//
// matrix3D.largestMatrix(); // 返回 0。matrix[0] 1 的数量最多。
//
// matrix3D.setCell(1, 1, 2); // 将 matrix[1][1][2] 设为 1。
//
// matrix3D.largestMatrix(); // 返回 1。matrix[0] 和 matrix[1] 1 的数量一样多，但下标 1 更大。
//
// matrix3D.setCell(0, 0, 1); // 将 matrix[0][0][1] 设为 1。
//
// matrix3D.largestMatrix(); // 返回 0。matrix[0] 1 的数量最多。
//
// 示例 2：
//
// 输入：
//
// ["Matrix3D", "setCell", "largestMatrix", "unsetCell", "largestMatrix"]
//
// [[4], [2, 1, 1], [], [2, 1, 1], []]
//
// 输出：
//
// [null, null, 2, null, 3]
//
// 解释：
//
// Matrix3D matrix3D = new matrix3D(4); // 初始化一个 4 x 4 x 4 的三维数组 matrix，用全 0 填充。
//
// matrix3D.setCell(2, 1, 1); // 将 matrix[2][1][1] 设为 1。
//
// matrix3D.largestMatrix(); // 返回 2。matrix[2] 1 的数量最多。
//
// matrix3D.unsetCell(2, 1, 1); // 将 matrix[2][1][1] 设为 0。
//
// matrix3D.largestMatrix(); // 返回 3。0 到 3 的对应值都有相同数量的 1，但下标 3 最大。
//
// 提示：
//
// - 1 <= n <= 100
//
// - 0 <= x, y, z < n
//
// - 最多总共调用 10^5 次 setCell 和 unsetCell。
//
// - 最多调用 10^4 次 largestMatrix。
//
// 【算法思路】
// 用三维数组 g 记录每个格子 (x, y, z) 的 0/1 状态，用数组 cnt[x] 记录第 x 层中 1 的个数。
// 用有序集合 sl 维护所有含 1 的层，按 (1 的个数降序, 层号 x 降序) 排列。每次 setCell/unsetCell 真正改变格子状态时，先从 sl 中删除旧记录、更新 cnt[x]、再按需插回新记录；查询 largestMatrix 时若 sl 非空则直接取队首层号，否则返回最大层号 n - 1。
// 【图示推演】
// 示例: n = 3
// setCell(0,0,0) -> cnt=[1,0,0], sl=[(1,0)] -> largestMatrix() = 0
// setCell(1,1,2) -> cnt=[1,1,0], sl=[(1,1), (1,0)] -> largestMatrix() = 1
// setCell(0,0,1) -> cnt=[2,1,0], sl=[(2,0), (1,1)] -> largestMatrix() = 0
// 【复杂度分析】
// 时间复杂度：setCell / unsetCell 为 O(log n)，largestMatrix 为 O(1)。空间复杂度：O(n^3)。
// ============================================================================
// clang-format on

class matrix3D {
private:
    vector<vector<vector<int>>> g;
    vector<int> cnt;
    // 有序集合按 (-cnt[x], -x) 排序，使 1 最多且层号最大的层位于首位
    set<pair<int, int>> sl;

public:
    matrix3D(int n) {
        g.resize(n, vector<vector<int>>(n, vector<int>(n, 0)));
        cnt.resize(n, 0);
    }

    void setCell(int x, int y, int z) {
        if (g[x][y][z] == 1) {
            return;
        }
        g[x][y][z] = 1;
        // 先删旧二元组，更新该层计数后再插入新二元组
        sl.erase({-cnt[x], -x});
        cnt[x]++;
        sl.insert({-cnt[x], -x});
    }

    void unsetCell(int x, int y, int z) {
        if (g[x][y][z] == 0) {
            return;
        }
        g[x][y][z] = 0;
        sl.erase({-cnt[x], -x});
        cnt[x]--;
        if (cnt[x]) {
            sl.insert({-cnt[x], -x});
        }
    }

    int largestMatrix() {
        // 若所有层均为 0（集合为空），按题意返回最大层号 n - 1
        return sl.empty() ? g.size() - 1 : -sl.begin()->second;
    }
};

/**
 * Your matrix3D object will be instantiated and called as such:
 * matrix3D* obj = new matrix3D(n);
 * obj->setCell(x,y,z);
 * obj->unsetCell(x,y,z);
 * int param_3 = obj->largestMatrix();
 */
