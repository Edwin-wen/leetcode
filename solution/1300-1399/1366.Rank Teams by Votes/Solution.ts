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

function rankTeams(votes: string[]): string {
    const m = votes[0].length;
    const cnt: number[][] = Array.from({ length: 26 }, () => Array(m + 1).fill(0));
    for (const vote of votes) {
        for (let i = 0; i < m; i++) {
            // 统计各团队在每个排位上的票数
            cnt[vote.charCodeAt(i) - 65][i]++;
        }
    }
    const s: string[] = votes[0].split('');
    s.sort((a, b) => {
        const i = a.charCodeAt(0) - 65;
        const j = b.charCodeAt(0) - 65;
        for (let k = 0; k < m; k++) {
            // 依次比较各排位票数，票多者排前
            if (cnt[i][k] !== cnt[j][k]) {
                return cnt[j][k] - cnt[i][k];
            }
        }
        // 全部并列时按字母顺序升序
        return a.localeCompare(b);
    });
    return s.join('');
}
