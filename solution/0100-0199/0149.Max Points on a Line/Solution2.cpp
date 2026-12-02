// clang-format off
// ============================================================================
// 149. 直线上最多的点数 - 方法二：枚举 + 哈希表
//
// 【算法思路】
// 固定一个基准点 i，则经过点 i 的不同直线可以由「斜率」唯一标识。
// 遍历其余点 j（只需考虑 j > i 以避免重复枚举），计算方向向量 (dx, dy) = (x2 - x1, y2 - y1)，
// 除以两者的最大公约数 g = gcd(dx, dy) 完成最简分数约分（同时规范化正负号），
// 以约分后的二元组作为哈希表的键统计共线点数，最终更新答案 ans = max(ans, cnt[k] + 1)。
//
// 【图示推演】
// 以 points = [[1,1], [3,2], [5,3], [4,1], [2,3], [1,4]] 为例：
// 固定 i=0 (1,1):
//   j=1 (3,2) -> dx=2, dy=1, g=1 -> key=(2,1), cnt=1 -> 共2点
//   j=2 (5,3) -> dx=4, dy=2, g=2 -> key=(2,1), cnt=2 -> 共3点
// 固定 i=3 (4,1) 等后续点同理统计，最大同线点数为 4（过 (4,1),(3,2),(2,3),(1,4)）。
//
// 【复杂度分析】
// 时间复杂度：O(n^2 log m)，外层两重循环 O(n^2)，每次求 gcd 耗时 O(log m)，m 为坐标差值上限。
// 空间复杂度：O(n)，哈希表在每轮最多存储 O(n) 个不同斜率。
// ============================================================================
// clang-format on

class Solution {
public:
    int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    int maxPoints(vector<vector<int>>& points) {
        int n = points.size();
        int ans = 1;
        for (int i = 0; i < n; ++i) {
            int x1 = points[i][0], y1 = points[i][1];
            // 哈希表统计经过当前基准点 i 的各斜率上的其它点数
            unordered_map<string, int> cnt;
            for (int j = i + 1; j < n; ++j) {
                int x2 = points[j][0], y2 = points[j][1];
                int dx = x2 - x1, dy = y2 - y1;
                // 用最大公约数约分方向向量（递归 gcd 末尾非零值符号可统一正负方向）
                int g = gcd(dx, dy);
                string k = to_string(dx / g) + "." + to_string(dy / g);
                cnt[k]++;
                // 加上基准点 i 本身，共线总点数为 cnt[k] + 1
                ans = max(ans, cnt[k] + 1);
            }
        }
        return ans;
    }
};