// clang-format off
// ============================================================================
// 838. 推多米诺 - 方法一：多源 BFS
// 【题目描述】
// n 张多米诺骨牌排成一行，将每张多米诺骨牌垂直竖立。在开始时，同时把一些多米诺骨牌向左或向右推。
//
// 每过一秒，倒向左边的多米诺骨牌会推动其左侧相邻的多米诺骨牌。同样地，倒向右边的多米诺骨牌也会推动竖立在其右侧的相邻多米诺骨牌。
//
// 如果一张垂直竖立的多米诺骨牌的两侧同时有多米诺骨牌倒下时，由于受力平衡， 该骨牌仍然保持不变。
//
// 就这个问题而言，我们会认为一张正在倒下的多米诺骨牌不会对其它正在倒下或已经倒下的多米诺骨牌施加额外的力。
//
// 给你一个字符串 dominoes 表示这一行多米诺骨牌的初始状态，其中：
//
// - dominoes[i] = 'L'，表示第 i 张多米诺骨牌被推向左侧，
//
// - dominoes[i] = 'R'，表示第 i 张多米诺骨牌被推向右侧，
//
// - dominoes[i] = '.'，表示没有推动第 i 张多米诺骨牌。
//
// 返回表示最终状态的字符串。
//
// 示例 1：
//
// 输入：dominoes = "RR.L"
// 输出："RR.L"
// 解释：第一张多米诺骨牌没有给第二张施加额外的力。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：dominoes = ".L.R...LR..L.."
// 输出："LL.RR.LLRRLL.."
//
// 提示：
//
// - n == dominoes.length
//
// - 1 <= n <= 10^5
//
// - dominoes[i] 为 'L'、'R' 或 '.'
//
// 【算法思路】
// 将所有初始受力的骨牌（'L' 或 'R'）视为多源 BFS 的起点，初始受力时间 time[i] = 0，受力方向列表 force[i] = [dominoes[i]]，全部入队。
// 按时间层级出队扩展：只有当 force[i] 中恰好只有 1 个方向 f 时，骨牌 i 才会真正倒向 f，并尝试推动相邻骨牌 j（'L' 推 i-1，'R' 推 i+1）。
// 对于相邻骨牌 j：若 time[j] == -1 说明首次受力，记录 time[j] = time[i] + 1 并入队；若 time[j] == time[i] + 1 说明同一时刻收到来自另一侧的力，追加到 force[j] 中形成平衡（后续出队时因长度不为 1 而保持竖直 '.'）。
// 【图示推演】
// 以 dominoes = 「R.L」 为例：
//   t=0 初始入队: 0('R', t=0), 2('L', t=0)
//   弹出 0('R'): 推 1 -> time[1]=1, force[1]=['R'], 1 入队
//   弹出 2('L'): 推 1 -> time[1]==1 -> force[1]=['R','L']（两力对冲）
//   弹出 1: len(force[1])==2 != 1 -> 保持 '.'，最终返回 「R.L」。
// 【复杂度分析】
// 时间复杂度：O(n)，每张骨牌最多入队和出队一次。
// 空间复杂度：O(n)，用于队列、时间数组 time 和受力列表 force。
// ============================================================================
// clang-format on

class Solution {
public:
    string pushDominoes(string dominoes) {
        int n = dominoes.size();
        queue<int> q;
        vector<int> time(n, -1);
        vector<string> force(n);
        for (int i = 0; i < n; i++) {
            if (dominoes[i] == '.') continue;
            // 所有初始受力的骨牌作为多源 BFS 起点入队，时间设为 0
            q.emplace(i);
            time[i] = 0;
            force[i].push_back(dominoes[i]);
        }

        string ans(n, '.');
        while (!q.empty()) {
            int i = q.front();
            q.pop();
            // 仅在同一时刻只受单一方向力时才会倾倒并继续传导
            if (force[i].size() == 1) {
                char f = force[i][0];
                ans[i] = f;
                int j = (f == 'L') ? (i - 1) : (i + 1);
                if (j >= 0 && j < n) {
                    int t = time[i];
                    if (time[j] == -1) {
                        q.emplace(j);
                        time[j] = t + 1;
                        force[j].push_back(f);
                    // 同一时刻收到另一侧的力，追加形成平衡，后续将保持竖直
                    } else if (time[j] == t + 1)
                        force[j].push_back(f);
                }
            }
        }
        return ans;
    }
};