// clang-format off
// ============================================================================
// 3846. 使用单指输入字符串的总距离 - 方法一：模拟
// 【算法思路】
// 键盘布局固定为三行，先预处理出每个小写字母对应的网格坐标 (row, col) 存入哈希表 pos。
// 手指初始位于字符「a」处，顺序遍历字符串 s，累加相邻两次按键的曼哈顿距离 |x1 - x2| + |y1 - y2|，并更新当前位置。
// 【图示推演】
// 以 s = 「hello」为例，起点 pre = 「a」(1,0)：
//   a(1,0) -> h(1,5) : |1-1| + |0-5| = 5
//   h(1,5) -> e(0,2) : |1-0| + |5-2| = 4
//   e(0,2) -> l(1,8) : |0-1| + |2-8| = 7
//   l(1,8) -> l(1,8) : |1-1| + |8-8| = 0
//   l(1,8) -> o(0,8) : |1-0| + |8-8| = 1  ==> 总距离 = 5+4+7+0+1 = 17
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度；空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
public:
    int totalDistance(string s) {
        // 静态初始化哈希表，预处理 26 个字母在键盘上的 (行, 列) 坐标
        static unordered_map<char, pair<int, int>> pos = [] {
            unordered_map<char, pair<int, int>> m;
            vector<string> keys = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
            for (int i = 0; i < keys.size(); ++i) {
                for (int j = 0; j < keys[i].size(); ++j) {
                    // 记录按键字符对应的网格坐标
                    m[keys[i][j]] = {i, j};
                }
            }
            return m;
        }();

        // 手指初始停留在字母「a」上
        char pre = 'a';
        int ans = 0;

        for (char cur : s) {
            auto [x1, y1] = pos[pre];
            auto [x2, y2] = pos[cur];
            // 累加相邻两次按键的曼哈顿距离
            ans += abs(x1 - x2) + abs(y1 - y2);
            // 更新手指当前所在字符
            pre = cur;
        }

        return ans;
    }
};