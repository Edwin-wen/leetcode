// clang-format off
// ============================================================================
// 1366. 通过投票对团队排名 - 方法一：计数 + 自定义排序
// 【算法思路】
// 使用二维计数表 cnt[c][i] 统计每个团队 c 获得第 i 名排位的票数。
// 对所有参赛团队按自定义规则排序：从第 0 名到第 m-1 名依次比较得票数（多者靠前），若全部排位得票均相同则按字母升序排列。
// 【图示推演】
// votes = [「ABC」,「ACB」,「ABC」,「ACB」,「ACB」]
// cnt[A]=[5,0,0], cnt[B]=[0,2,3], cnt[C]=[0,3,2]
// 排序比较: A(第1名5票) > C(第2名3票) > B(第2名2票) => 「ACB」
// 【复杂度分析】
// 时间复杂度：O(n * m + m^2 log m)，空间复杂度：O(m^2)，其中 n 为选票数，m 为团队数。
// ============================================================================
// clang-format on

class Solution {
public:
    string rankTeams(vector<string>& votes) {
        int m = votes[0].size();
        array<array<int, 27>, 26> cnt{};

        for (const auto& vote : votes) {
            for (int i = 0; i < m; ++i) {
                // 统计每个团队在各排位上获得的票数
                ++cnt[vote[i] - 'A'][i];
            }
        }
        string s = votes[0];
        ranges::sort(s, [&](char a, char b) {
            int i = a - 'A', j = b - 'A';
            for (int k = 0; k < m; ++k) {
                // 从高排位到低排位依次比较得票数，票多者排前
                if (cnt[i][k] != cnt[j][k]) {
                    return cnt[i][k] > cnt[j][k];
                }
            }
            // 各排位票数均并列时按字母升序排列
            return a < b;
        });
        return string(s.begin(), s.end());
    }
};
