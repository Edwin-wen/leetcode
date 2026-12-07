// ============================================================================
// 3433. 统计用户被提及情况 - 方法一：排序 + 模拟
//
// 【题目描述】
// 给你一个整数 numberOfUsers 表示用户总数，另有一个大小为 n x 3 的数组 events 。
//
// 每个 events[i] 都属于下述两种类型之一：
//
// - 消息事件（Message Event）：["MESSAGE", "timestamp_i", "mentions_string_i"]
//
// - 事件表示在 timestamp_i 时，一组用户被消息提及。
//
// - mentions_string_i 字符串包含下述标识符之一：
//
// - id<number>：其中 <number> 是一个区间 [0,numberOfUsers - 1] 内的整数。可以用单个空格分隔 多个 id ，并且 id 可能重复。此外，这种形式可以提及离线用户。
//
// - ALL：提及 所有 用户。
//
// - HERE：提及所有 在线 用户。
//
// - 离线事件（Offline Event）：["OFFLINE", "timestamp_i", "id_i"]
//
// - 事件表示用户 id_i 在 timestamp_i 时变为离线状态 60 个单位时间。用户会在 timestamp_i + 60 时自动再次上线。
//
// 返回数组 mentions ，其中 mentions[i] 表示 id 为 i 的用户在所有 MESSAGE 事件中被提及的次数。
//
// 最初所有用户都处于在线状态，并且如果某个用户离线或者重新上线，其对应的状态变更将会在所有相同时间发生的消息事件之前进行处理和同步。
//
// 注意 在单条消息中，同一个用户可能会被提及多次。每次提及都需要被 分别 统计。
//
// 示例 1：
//
// 输入：numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","71","HERE"]]
//
// 输出：[2,2]
//
// 解释：
//
// 最初，所有用户都在线。
//
// 时间戳 10 ，id1 和 id0 被提及，mentions = [1,1]
//
// 时间戳 11 ，id0 离线 。
//
// 时间戳 71 ，id0 再次 上线 并且 "HERE" 被提及，mentions = [2,2]
//
// 示例 2：
//
// 输入：numberOfUsers = 2, events = [["MESSAGE","10","id1 id0"],["OFFLINE","11","0"],["MESSAGE","12","ALL"]]
//
// 输出：[2,2]
//
// 解释：
//
// 最初，所有用户都在线。
//
// 时间戳 10 ，id1 和 id0 被提及，mentions = [1,1]
//
// 时间戳 11 ，id0 离线 。
//
// 时间戳 12 ，"ALL" 被提及。这种方式将会包括所有离线用户，所以 id0 和 id1 都被提及，mentions = [2,2]
//
// 示例 3：
//
// 输入：numberOfUsers = 2, events = [["OFFLINE","10","0"],["MESSAGE","12","HERE"]]
//
// 输出：[0,1]
//
// 解释：
//
// 最初，所有用户都在线。
//
// 时间戳 10 ，id0 离线 。
//
// 时间戳 12 ，"HERE" 被提及。由于 id0 仍处于离线状态，其将不会被提及，mentions = [0,1]
//
// 提示：
//
// - 1 <= numberOfUsers <= 100
//
// - 1 <= events.length <= 100
//
// - events[i].length == 3
//
// - events[i][0] 的值为 MESSAGE 或 OFFLINE 。
//
// - 1 <= int(events[i][1]) <= 10^5
//
// - 在任意 "MESSAGE" 事件中，以 id<number> 形式提及的用户数目介于 1 和 100 之间。
//
// - 0 <= <number> <= numberOfUsers - 1
//
// - 题目保证 OFFLINE 引用的用户 id 在事件发生时处于 在线 状态。
//
// 【算法思路】
// 先将所有事件按时间戳升序排序；时间戳相同时，因为状态变更需先于消息生效，利用 「OFFLINE」 与 「MESSAGE」 第 3 个字符 ('F' < 'S') 使 OFFLINE 排在 MESSAGE 之前。
// 维护数组 online_t[i] 记录用户 i 下一次在线的时刻（初始为 0），并用懒标记 lazy 统一累计 ALL 事件次数，避免每次 ALL 都遍历全部用户。
// 顺序模拟：OFFLINE 更新 online_t[uid] = cur + 60；ALL 令 lazy++；HERE 遍历所有满足 online_t[i] <= cur 的在线用户加一；具名提及解析 id 后逐个加一；最后将 lazy 统一加到每个用户。
//
// 【图示推演】
// 排序与模拟流程:
//   events 按 (int(timestamp), etype[2]) 排序 -> 同刻 OFFLINE 先于 MESSAGE
//   OFFLINE(t, u) -> online_t[u] = t + 60
//   MESSAGE(t, ALL) -> lazy += 1（末尾统一叠加）
//   MESSAGE(t, HERE) -> 对所有 online_t[i] <= t 的用户 ans[i] += 1
//   MESSAGE(t, id...) -> 解析每个 id 累加 ans[uid] += 1
//
// 【复杂度分析】
// 时间复杂度：O(m log m + m * n + L)，其中 m 为事件数，n 为用户数，L 为提及字符串总长度。
// 空间复杂度：O(n)，用于存储结果数组与在线时间数组。
// ============================================================================

impl Solution {
    pub fn count_mentions(number_of_users: i32, mut events: Vec<Vec<String>>) -> Vec<i32> {
        let n = number_of_users as usize;

        // 按时间戳升序排序，同刻使 OFFLINE 优先于 MESSAGE
        events.sort_by(|a, b| {
            let x: i32 = a[1].parse().unwrap();
            let y: i32 = b[1].parse().unwrap();
            if x == y {
                a[0].as_bytes()[2].cmp(&b[0].as_bytes()[2])
            } else {
                x.cmp(&y)
            }
        });

        let mut ans = vec![0_i32; n];
        let mut online_t = vec![0_i32; n];
        let mut lazy = 0_i32;

        for e in events {
            let etype = &e[0];
            let cur: i32 = e[1].parse().unwrap();
            let s = &e[2];

            let c0 = etype.as_bytes()[0] as char;

            if c0 == 'O' {
                let uid: usize = s.parse().unwrap();
                // 离线事件：记录该用户重新上线时刻为 cur + 60
                online_t[uid] = cur + 60;
            } else if s.as_bytes()[0] as char == 'A' {
                // ALL 提及使用懒标记累加，末尾统一加到所有用户
                lazy += 1;
            } else if s.as_bytes()[0] as char == 'H' {
                for i in 0..n {
                    // HERE 提及：遍历并累加当前已上线用户的提及次数
                    if online_t[i] <= cur {
                        ans[i] += 1;
                    }
                }
            } else {
                for a in s.split(' ') {
                    let uid: usize = a[2..].parse().unwrap();
                    ans[uid] += 1;
                }
            }
        }

        if lazy > 0 {
            for i in 0..n {
                ans[i] += lazy;
            }
        }

        ans
    }
}
