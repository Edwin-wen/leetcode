// clang-format off
// ============================================================================
// 1366. 通过投票对团队排名 - 方法一：计数 + 自定义排序
// 【题目描述】
// 现在有一个特殊的排名系统，依据参赛团队在投票人心中的次序进行排名，每个投票者都需要按从高到低的顺序对参与排名的所有团队进行排位。
//
// 排名规则如下：
//
// - 参赛团队的排名次序依照其所获「排位第一」的票的多少决定。如果存在多个团队并列的情况，将继续考虑其「排位第二」的票的数量。以此类推，直到不再存在并列的情况。
//
// - 如果在考虑完所有投票情况后仍然出现并列现象，则根据团队字母的字母顺序进行排名。
//
// 给你一个字符串数组 votes 代表全体投票者给出的排位情况，请你根据上述排名规则对所有参赛团队进行排名。
//
// 请你返回能表示按排名系统 排序后 的所有团队排名的字符串。
//
// 示例 1：
//
// 输入：votes = ["ABC","ACB","ABC","ACB","ACB"]
// 输出："ACB"
// 解释：
// A 队获得五票「排位第一」，没有其他队获得「排位第一」，所以 A 队排名第一。
// B 队获得两票「排位第二」，三票「排位第三」。
// C 队获得三票「排位第二」，两票「排位第三」。
// 由于 C 队「排位第二」的票数较多，所以 C 队排第二，B 队排第三。
//
// 示例 2：
//
// 输入：votes = ["WXYZ","XYZW"]
// 输出："XWYZ"
// 解释：
// X 队在并列僵局打破后成为排名第一的团队。X 队和 W 队的「排位第一」票数一样，但是 X 队有一票「排位第二」，而 W 没有获得「排位第二」。
//
// 示例 3：
//
// 输入：votes = ["ZMNAGUEDSJYLBOPHRQICWFXTVK"]
// 输出："ZMNAGUEDSJYLBOPHRQICWFXTVK"
// 解释：只有一个投票者，所以排名完全按照他的意愿。
//
// 提示：
//
// - 1 <= votes.length <= 1000
//
// - 1 <= votes[i].length <= 26
//
// - votes[i].length == votes[j].length for 0 <= i, j < votes.length
//
// - votes[i][j] 是英文 大写 字母
//
// - votes[i] 中的所有字母都是唯一的
//
// - votes[0] 中出现的所有字母 同样也 出现在 votes[j] 中，其中 1 <= j < votes.length
//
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
