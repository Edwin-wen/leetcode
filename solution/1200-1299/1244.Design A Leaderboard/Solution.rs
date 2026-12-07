// ============================================================================
// 1244. 力扣排行榜 - 方法一：哈希表 + 有序集合
//
// 【题目描述】
// 新一轮的「力扣杯」编程大赛即将启动，为了动态显示参赛者的得分数据，需要设计一个排行榜 Leaderboard。
//
// 请你帮忙来设计这个 Leaderboard 类，使得它有如下 3 个函数：
//
// - addScore(playerId, score)：
//
// - 假如参赛者已经在排行榜上，就给他的当前得分增加 score 点分值并更新排行。
//
// - 假如该参赛者不在排行榜上，就把他添加到榜单上，并且将分数设置为 score。
//
// - top(K)：返回前 K 名参赛者的 得分总和。
//
// - reset(playerId)：将指定参赛者的成绩清零（换句话说，将其从排行榜中删除）。题目保证在调用此函数前，该参赛者已有成绩，并且在榜单上。
//
// 请注意，在初始状态下，排行榜是空的。
//
// 示例 1：
//
// 输入：
// ["Leaderboard","addScore","addScore","addScore","addScore","addScore","top","reset","reset","addScore","top"]
// [[],[1,73],[2,56],[3,39],[4,51],[5,4],[1],[1],[2],[2,51],[3]]
// 输出：
// [null,null,null,null,null,null,73,null,null,null,141]
//
// 解释：
// Leaderboard leaderboard = new Leaderboard ();
// leaderboard.addScore(1,73); // leaderboard = [[1,73]];
// leaderboard.addScore(2,56); // leaderboard = [[1,73],[2,56]];
// leaderboard.addScore(3,39); // leaderboard = [[1,73],[2,56],[3,39]];
// leaderboard.addScore(4,51); // leaderboard = [[1,73],[2,56],[3,39],[4,51]];
// leaderboard.addScore(5,4); // leaderboard = [[1,73],[2,56],[3,39],[4,51],[5,4]];
// leaderboard.top(1); // returns 73;
// leaderboard.reset(1); // leaderboard = [[2,56],[3,39],[4,51],[5,4]];
// leaderboard.reset(2); // leaderboard = [[3,39],[4,51],[5,4]];
// leaderboard.addScore(2,51); // leaderboard = [[2,51],[3,39],[4,51],[5,4]];
// leaderboard.top(3); // returns 141 = 51 + 51 + 39;
//
// 提示：
//
// - 1
//
// - 题目保证 K 小于或等于当前参赛者的数量
//
// - 1
//
// - 最多进行 1000 次函数调用
//
// 【算法思路】
// 使用哈希表 d 记录每位参赛者 playerId 对应的当前总分，实现 O(1) 查询与更新；同时使用有序多重集合（如 multiset、TreeMap 或 SortedList）维护所有参赛者的分数顺序。
// addScore(playerId, score)：若选手已在榜上，先从有序集合中删除其旧分数，更新哈希表后再插入新分数。
// top(K)：直接从有序集合最高分一端累加前 K 个分数；reset(playerId)：从哈希表和有序集合中同步移除该选手的当前分数。
//
// 【图示推演】
// addScore(1,73), (2,56), (3,39), (4,51), (5,4)
// d = {1:73, 2:56, 3:39, 4:51, 5:4}, rank(降序) = [73, 56, 51, 39, 4]
// top(1) -> 73; reset(1), reset(2) -> rank = [51, 39, 4]
// addScore(2,51) -> rank = [51, 51, 39, 4]; top(3) -> 51+51+39 = 141
//
// 【复杂度分析】
// 时间复杂度：addScore 和 reset 为 O(log n)，top(K) 为 O(K)（或 O(K log n)）。
// 空间复杂度：O(n)，其中 n 为当前在榜参赛者人数。
//
// 【语言实现说明】
// Rust 版本用 BTreeMap 按 player_id 存分，调用 top(k) 时导出所有分数降序排序并累加前 k 项。
// ============================================================================

use std::collections::BTreeMap;

#[allow(dead_code)]
struct Leaderboard {
    /// This also keeps track of the top K players since it's implicitly sorted
    record_map: BTreeMap<i32, i32>,
}

impl Leaderboard {
    #[allow(dead_code)]
    fn new() -> Self {
        Self {
            record_map: BTreeMap::new(),
        }
    }

    #[allow(dead_code)]
    fn add_score(&mut self, player_id: i32, score: i32) {
        // 若选手已存在则累加得分，否则插入初始得分
        if self.record_map.contains_key(&player_id) {
            // The player exists, just add the score
            self.record_map
                .insert(player_id, self.record_map.get(&player_id).unwrap() + score);
        } else {
            // Add the new player to the map
            self.record_map.insert(player_id, score);
        }
    }

    #[allow(dead_code)]
    fn top(&self, k: i32) -> i32 {
        let mut cur_vec: Vec<(i32, i32)> = self.record_map.iter().map(|(k, v)| (*k, *v)).collect();
        // 将所有选手得分按分值降序排序，便于累加前 k 名
        cur_vec.sort_by(|lhs, rhs| rhs.1.cmp(&lhs.1));
        // Iterate reversely for K
        let mut sum = 0;
        let mut i = 0;
        for (_, value) in &cur_vec {
            if i == k {
                break;
            }
            sum += value;
            i += 1;
        }

        sum
    }

    #[allow(dead_code)]
    fn reset(&mut self, player_id: i32) {
        // The player is ensured to exist in the board
        // Just set the score to 0
        // 将指定选手的得分清零
        self.record_map.insert(player_id, 0);
    }
}
