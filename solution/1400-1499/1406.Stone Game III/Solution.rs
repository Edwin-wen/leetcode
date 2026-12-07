// ============================================================================
// 1406. 石子游戏 III - 方法一：记忆化搜索
// 【题目描述】
// Alice 和 Bob 继续他们的石子游戏。几堆石子 排成一行 ，每堆石子都对应一个得分，由数组 stoneValue 给出。
//
// Alice 和 Bob 轮流取石子，Alice 总是先开始。在每个玩家的回合中，该玩家可以拿走剩下石子中的的前 1、2 或 3 堆石子 。比赛一直持续到所有石头都被拿走。
//
// 每个玩家的最终得分为他所拿到的每堆石子的对应得分之和。每个玩家的初始分数都是 0 。
//
// 比赛的目标是决出最高分，得分最高的选手将会赢得比赛，比赛也可能会出现平局。
//
// 假设 Alice 和 Bob 都采取 最优策略 。
//
// 如果 Alice 赢了就返回 "Alice" ，Bob 赢了就返回 "Bob"，分数相同返回 "Tie" 。
//
// 示例 1：
//
// 输入：values = [1,2,3,7]
// 输出："Bob"
// 解释：Alice 总是会输，她的最佳选择是拿走前三堆，得分变成 6 。但是 Bob 的得分为 7，Bob 获胜。
//
// 示例 2：
//
// 输入：values = [1,2,3,-9]
// 输出："Alice"
// 解释：Alice 要想获胜就必须在第一个回合拿走前三堆石子，给 Bob 留下负分。
// 如果 Alice 只拿走第一堆，那么她的得分为 1，接下来 Bob 拿走第二、三堆，得分为 5 。之后 Alice 只能拿到分数 -9 的石子堆，输掉比赛。
// 如果 Alice 拿走前两堆，那么她的得分为 3，接下来 Bob 拿走第三堆，得分为 3 。之后 Alice 只能拿到分数 -9 的石子堆，同样会输掉比赛。
// 注意，他们都应该采取 最优策略 ，所以在这里 Alice 将选择能够使她获胜的方案。
//
// 示例 3：
//
// 输入：values = [1,2,3,6]
// 输出："Tie"
// 解释：Alice 无法赢得比赛。如果她决定选择前三堆，她可以以平局结束比赛，否则她就会输。
//
// 提示：
//
// - 1 <= stoneValue.length <= 5 * 10^4
//
// - -1000 <= stoneValue[i] <= 1000
//
// 【算法思路】
// 定义 dfs(i) 表示从下标 i 开始剩余石子区间 [i, n) 中，当前先手玩家能获得的最大「己方得分 - 对手得分」差值。
// 在位置 i，当前玩家枚举拿走 1、2 或 3 堆石子（即 [i..j]），本轮收益为 sum(stoneValue[i..j]) - dfs(j + 1)，取三者最大值并记忆化缓存；最终根据 dfs(0) 与 0 的大小关系判定 Alice、Bob 或 Tie。
// 【图示推演】
// 以 stoneValue = [1, 2, 3, 7]（n=4）为例：
// dfs(4) = 0
// dfs(3) = 7 - dfs(4) = 7
// dfs(2) = max(3-7, 10-0) = 10
// dfs(1) = max(2-10, 5-7, 12-0) = 12
// dfs(0) = max(1-12, 3-10, 6-7) = -1 < 0 -> 返回 「Bob」
// 【复杂度分析】
// 时间复杂度：O(n)，每个状态计算一次，每次最多转移 3 步；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn stone_game_iii(stone_value: Vec<i32>) -> String {
        let n = stone_value.len();
        let mut f = vec![None; n];

        fn dfs(i: usize, stone_value: &Vec<i32>, f: &mut Vec<Option<i32>>) -> i32 {
            if i >= stone_value.len() {
                return 0;
            }

            // 命中记忆化缓存直接返回
            if let Some(v) = f[i] {
                return v;
            }

            let mut ans = i32::MIN;
            let mut s = 0;

            // 枚举当前回合拿走 1、2 或 3 堆石子
            for j in i..(i + 3).min(stone_value.len()) {
                s += stone_value[j];
                // 更新当前先手最大净胜分
                ans = ans.max(s - dfs(j + 1, stone_value, f));
            }

            f[i] = Some(ans);
            ans
        }

        let res = dfs(0, &stone_value, &mut f);

        if res == 0 {
            "Tie".to_string()
        } else if res > 0 {
            "Alice".to_string()
        } else {
            "Bob".to_string()
        }
    }
}
