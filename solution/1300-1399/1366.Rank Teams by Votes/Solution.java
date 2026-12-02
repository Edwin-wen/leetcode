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
    public String rankTeams(String[] votes) {
        int m = votes[0].length();
        int[][] cnt = new int[26][m + 1];
        for (var vote : votes) {
            for (int i = 0; i < m; ++i) {
                // 累计各团队在不同排位上的票数
                ++cnt[vote.charAt(i) - 'A'][i];
            }
        }
        Character[] s = new Character[m];
        for (int i = 0; i < m; ++i) {
            s[i] = votes[0].charAt(i);
        }
        Arrays.sort(s, (a, b) -> {
            int i = a - 'A', j = b - 'A';
            for (int k = 0; k < m; ++k) {
                // 依次比较各排位票数，降序排列
                if (cnt[i][k] != cnt[j][k]) {
                    return cnt[j][k] - cnt[i][k];
                }
            }
            // 所有排位票数相同时按字母升序
            return a - b;
        });
        StringBuilder ans = new StringBuilder();
        for (var c : s) {
            ans.append(c);
        }
        return ans.toString();
    }
}
