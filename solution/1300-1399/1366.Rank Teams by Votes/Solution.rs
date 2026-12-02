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

impl Solution {
    pub fn rank_teams(votes: Vec<String>) -> String {
        let m = votes[0].len();
        let mut cnt = vec![vec![0; m + 1]; 26];

        for vote in &votes {
            for (i, ch) in vote.chars().enumerate() {
                // 统计每个团队在各排位上的得票数
                cnt[(ch as u8 - b'A') as usize][i] += 1;
            }
        }

        let mut s: Vec<char> = votes[0].chars().collect();

        s.sort_by(|&a, &b| {
            let i = (a as u8 - b'A') as usize;
            let j = (b as u8 - b'A') as usize;

            for k in 0..m {
                // 从高到低依次比较各排位票数（降序）
                if cnt[i][k] != cnt[j][k] {
                    return cnt[j][k].cmp(&cnt[i][k]);
                }
            }
            // 票数全部并列时按字母升序
            a.cmp(&b)
        });

        s.into_iter().collect()
    }
}
