// clang-format off
// ============================================================================
// 497. 非重叠矩形中的随机点 - 方法一：前缀和 + 二分查找
//
// 【题目描述】
// 给定一个由非重叠的轴对齐矩形的数组 rects ，其中 rects[i] = [ai, bi, xi, yi] 表示 (ai, bi) 是第 i 个矩形的左下角点，(xi, yi) 是第 i 个矩形的右上角点。设计一个算法来随机挑选一个被某一矩形覆盖的整数点。矩形周长上的点也算做是被矩形覆盖。所有满足要求的点必须等概率被返回。
//
// 在给定的矩形覆盖的空间内的任何整数点都有可能被返回。
//
// 请注意 ，整数点是具有整数坐标的点。
//
// 实现 Solution 类:
//
// - Solution(int[][] rects) 用给定的矩形数组 rects 初始化对象。
//
// - int[] pick() 返回一个随机的整数点 [u, v] 在给定的矩形所覆盖的空间内。
//
// 示例 1：
//
// [图示见题面]
//
// 输入:
// ["Solution", "pick", "pick", "pick", "pick", "pick"]
// [[[[-2, -2, 1, 1], [2, 2, 4, 6]]], [], [], [], [], []]
// 输出:
// [null, [1, -2], [1, -1], [-1, -2], [-2, -2], [0, 0]]
//
// 解释：
// Solution solution = new Solution([[-2, -2, 1, 1], [2, 2, 4, 6]]);
// solution.pick(); // 返回 [1, -2]
// solution.pick(); // 返回 [1, -1]
// solution.pick(); // 返回 [-1, -2]
// solution.pick(); // 返回 [-2, -2]
// solution.pick(); // 返回 [0, 0]
//
// 提示：
//
// - 1 <= rects.length <= 100
//
// - rects[i].length == 4
//
// - -10^9 <= a_i < x_i <= 10^9
//
// - -10^9 <= b_i < y_i <= 10^9
//
// - x_i - a_i <= 2000
//
// - y_i - b_i <= 2000
//
// - 所有的矩形不重叠。
//
// - pick 最多被调用 10^4 次。
//
// 【算法思路】
// 各矩形互不重叠且边长按包含整数点数 (x2 - x1 + 1) * (y2 - y1 + 1) 计算权重，先构造整数点个数的前缀和数组 s，保证矩形被抽中的概率严格正比于其包含的整点数。
// 每次调用 pick() 时在 [1, total] 内等概率随机取整数 v，二分查找第一个前缀和大于等于 v 的矩形，再在该矩形的 [x1, x2] 与 [y1, y2] 范围内分别独立均匀随机生成坐标。
//
// 【图示推演】
// 假设矩形 0 含 4 个整点、矩形 1 含 6 个整点：
// 前缀和 s = [0, 4, 10]，总整点数 = 10
// 随机抽 v in [1, 10]：若 v in [1..4] 二分落入矩形 0；若 v in [5..10] 落入矩形 1
// 再在选中矩形的横纵整点区间内分别随机抽样 x、y 即可保证全局所有整点等概率
//
// 【复杂度分析】
// 初始化时间复杂度 O(n)，单次 pick() 时间复杂度 O(log n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> s;
    vector<vector<int>> rects;

    Solution(vector<vector<int>>& rects) {
        int n = rects.size();
        s.resize(n + 1);
        // 累加每个矩形包含的整数点数量，构造长度 n + 1 的前缀和数组
        for (int i = 0; i < n; ++i) s[i + 1] = s[i] + (rects[i][2] - rects[i][0] + 1) * (rects[i][3] - rects[i][1] + 1);
        this->rects = rects;
        srand(time(nullptr));
    }

    vector<int> pick() {
        int n = rects.size();
        // 在 [1, 总整点数] 上等概率随机生成目标值并二分定位矩形
        int v = 1 + rand() % s[n];
        int idx = lower_bound(s.begin(), s.end(), v) - s.begin();
        auto& rect = rects[idx - 1];
        // 在命中的矩形内部均匀随机选取横纵整数坐标
        int x = rect[0] + rand() % (rect[2] - rect[0] + 1);
        int y = rect[1] + rand() % (rect[3] - rect[1] + 1);
        return {x, y};
    }
};

/**
 * Your Solution object will be instantiated and called as such:
 * Solution* obj = new Solution(rects);
 * vector<int> param_1 = obj->pick();
 */