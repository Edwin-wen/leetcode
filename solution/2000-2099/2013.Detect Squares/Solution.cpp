// clang-format off
// ============================================================================
// 2013. 检测正方形 - 方法一：嵌套哈希表
//
// 【算法思路】
// 使用嵌套哈希表 cnt[x][y] 记录平面上每个点 (x, y) 出现的次数，add(x, y) 只需将对应计数加 1。
// 查询 count(x1, y1) 时，枚举数据流中所有不同的横坐标 x2（x2 != x1），由此确定正方形的边长 d = x2 - x1（面积为正）。
// 固定底边 (x1, y1)-(x2, y1) 后，另外两个顶点唯一落在上方 (x1, y1 + d), (x2, y1 + d) 或下方 (x1, y1 - d), (x2, y1 - d)，分别将三个顶点的出现次数相乘并累加即可。
//
// 【图示推演】
// 已添加点：(3,10), (11,2), (3,2)，查询 (x1, y1) = (11, 10)：
//   枚举 x2 = 3 -> d = 3 - 11 = -8
//   上方 y1 + d = 2 -> 点 (3,10), (11,2), (3,2) 计数均为 1 -> 乘积 1*1*1 = 1
//   下方 y1 - d = 18 -> 计数为 0 -> 乘积 0  ==> 返回 1
//
// 【复杂度分析】
// 时间复杂度：add 为 O(1)，count 为 O(X)，其中 X 为不同横坐标的数量（不超过 1001）。
// 空间复杂度：O(n)，其中 n 为添加的点数。
// ============================================================================
// clang-format on

class DetectSquares {
public:
    DetectSquares() {
    }

    void add(vector<int> point) {
        int x = point[0], y = point[1];
        // 在嵌套哈希表中累加点 (x, y) 的出现次数
        ++cnt[x][y];
    }

    int count(vector<int> point) {
        int x1 = point[0], y1 = point[1];
        if (!cnt.count(x1)) {
            return 0;
        }
        int ans = 0;
        for (auto& [x2, cnt2] : cnt) {
            if (x2 != x1) {
                // 由另一横坐标 x2 确定正方形边长 d = x2 - x1
                int d = x2 - x1;
                auto& cnt1 = cnt[x1];
                // 累加两个方向（y1+d 与 y1-d）构成轴对齐正方形的方案数
                ans += cnt2[y1] * cnt1[y1 + d] * cnt2[y1 + d];
                ans += cnt2[y1] * cnt1[y1 - d] * cnt2[y1 - d];
            }
        }
        return ans;
    }

private:
    unordered_map<int, unordered_map<int, int>> cnt;
};

/**
 * Your DetectSquares object will be instantiated and called as such:
 * DetectSquares* obj = new DetectSquares();
 * obj->add(point);
 * int param_2 = obj->count(point);
 */