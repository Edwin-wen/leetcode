// clang-format off
// ============================================================================
// 1024. 视频拼接 - 方法一：贪心
//
// 【算法思路】
// 相同起点的片段只需保留右端点最远的那个，因此预处理数组 last[a] 记录以 a 为起点的最大结束时间，将问题转化为跳跃游戏。
// 从 0 到 time-1 顺序扫描，维护当前能到达的最远位置 mx 和上一选定片段的右端点 pre；若 mx <= i 说明出现断层返回 -1，当 i == pre 时必须新选一段并令 pre = mx。
//
// 【图示推演】
// 示例：clips = [[0,2],[1,9],[8,10]], time = 10
// last: last[0]=2, last[1]=9, last[8]=10
// i=0: mx=2, i==pre(0) -> ans=1, pre=2
// i=1: mx=9 | i=2: i==pre(2) -> ans=2, pre=9
// i=8: mx=10 | i=9: i==pre(9) -> ans=3, pre=10 => 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n + time)，其中 n 为 clips 长度，预处理和贪心扫描各线性一次。
// - 空间复杂度：O(time)，用于存储每个起点对应的最远右端点 last 数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int videoStitching(vector<vector<int>>& clips, int time) {
        vector<int> last(time);
        for (auto& v : clips) {
            int a = v[0], b = v[1];
            if (a < time) {
                // 记录每个起点 a 能到达的最远右端点
                last[a] = max(last[a], b);
            }
        }
        int mx = 0, ans = 0;
        int pre = 0;
        for (int i = 0; i < time; ++i) {
            mx = max(mx, last[i]);
            // 当前最远覆盖无法越过 i，说明区间断开无法覆盖
            if (mx <= i) {
                return -1;
            }
            // 到达上一段的右边界，贪心开启新一段并更新边界
            if (pre == i) {
                ++ans;
                pre = mx;
            }
        }
        return ans;
    }
};