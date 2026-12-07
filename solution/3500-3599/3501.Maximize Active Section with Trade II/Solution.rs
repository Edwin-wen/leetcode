// ============================================================================
// 3501. 操作后最大活跃区段数 II - 方法一：ST 表
// 【题目描述】
// 给你一个长度为 n 的二进制字符串 s ，其中：
//
// - '1' 表示一个 活跃 区段。
//
// - '0' 表示一个 非活跃 区段。
//
// 你最多可以进行一次 操作 来最大化 s 中活跃区段的数量。在一次操作中，你可以：
//
// - 将一个被 '0' 包围的连续 '1' 区块转换为全 '0'。
//
// - 然后，将一个被 '1' 包围的连续 '0' 区块转换为全 '1'。
//
// 此外，你还有一个 二维数组 queries，其中 queries[i] = [l_i, r_i] 表示子字符串 s[l_i...r_i]。
//
// 对于每个查询，确定在对子字符串 s[l_i...r_i] 进行最优操作后，字符串 s 中 可能的最大 活跃区段数。
//
// 返回一个数组 answer，其中 answer[i] 是 queries[i] 的结果。
//
// 注意
//
// - 对于每个查询，仅对 s[l_i...r_i] 处理时，将其看作是在两端都加上一个 '1' 后的字符串，形成 t = '1' + s[l_i...r_i] + '1'。这些额外的 '1' 不会对最终的活跃区段数有贡献。
//
// - 各个查询相互独立。
//
// 示例 1：
//
// 输入： s = "01", queries = [[0,1]]
//
// 输出： [1]
//
// 解释：
//
// 因为没有被 '0' 包围的 '1' 区块，所以没有有效的操作可以进行。最大活跃区段数是 1。
//
// 示例 2：
//
// 输入： s = "0100", queries = [[0,3],[0,2],[1,3],[2,3]]
//
// 输出： [4,3,1,1]
//
// 解释：
//
// -
//
// 查询 [0, 3] → 子字符串 "0100" → 变为 "101001"
//
// 选择 "0100"，"0100" → "0000" → "1111"。
//
// 最终字符串（去掉添加的 '1'）为 "1111"。最大活跃区段数为 4。
//
// -
//
// 查询 [0, 2] → 子字符串 "010" → 变为 "10101"
//
// 选择 "010"，"010" → "000" → "111"。
//
// 最终字符串（去掉添加的 '1'）为 "1110"。最大活跃区段数为 3。
//
// -
//
// 查询 [1, 3] → 子字符串 "100" → 变为 "11001"
//
// 因为没有被 '0' 包围的 '1' 区块，所以没有有效的操作可以进行。最大活跃区段数为 1。
//
// -
//
// 查询 [2, 3] → 子字符串 "00" → 变为 "1001"
//
// 因为没有被 '0' 包围的 '1' 区块，所以没有有效的操作可以进行。最大活跃区段数为 1。
//
// 示例 3：
//
// 输入： s = "1000100", queries = [[1,5],[0,6],[0,4]]
//
// 输出： [6,7,2]
//
// 解释：
//
// -
//
// 查询 [1, 5] → 子字符串 "00010" → 变为 "1000101"
//
// 选择 "00010"，"00010" → "00000" → "11111"。
//
// 最终字符串（去掉添加的 '1'）为 "1111110"。最大活跃区段数为 6。
//
// -
//
// 查询 [0, 6] → 子字符串 "1000100" → 变为 "110001001"
//
// 选择 "000100"，"000100" → "000000" → "111111"。
//
// 最终字符串（去掉添加的 '1'）为 "1111111"。最大活跃区段数为 7。
//
// -
//
// 查询 [0, 4] → 子字符串 "10001" → 变为 "1100011"
//
// 因为没有被 '0' 包围的 '1' 区块，所以没有有效的操作可以进行。最大活跃区段数为 2。
//
// 示例 4：
//
// 输入： s = "01010", queries = [[0,3],[1,4],[1,3]]
//
// 输出： [4,4,2]
//
// 解释：
//
// -
//
// 查询 [0, 3] → 子字符串 "0101" → 变为 "101011"
//
// 选择 "010"，"010" → "000" → "111"。
//
// 最终字符串（去掉添加的 '1'）为 "11110"。最大活跃区段数为 4。
//
// -
//
// 查询 [1, 4] → 子字符串 "1010" → 变为 "110101"
//
// 选择 "010"，"010" → "000" → "111"。
//
// 最终字符串（去掉添加的 '1'）为 "01111"。最大活跃区段数为 4。
//
// -
//
// 查询 [1, 3] → 子字符串 "101" → 变为 "11011"
//
// 因为没有被 '0' 包围的 '1' 区块，所以没有有效的操作可以进行。最大活跃区段数为 2。
//
// 提示：
//
// - 1 <= n == s.length <= 10^5
//
// - 1 <= queries.length <= 10^5
//
// - s[i] 只有 '0' 或 '1'。
//
// - queries[i] = [l_i, r_i]
//
// - 0 <= l_i <= r_i < n
//
// 【算法思路】
// 与 I 题相同，一次合法操作的净收益等于查询子串 s[L..R] 内某两段被 「1」 隔开的连续 「0」 的长度之和，答案即为整串 「1」 的总数 active 加上区间内最大净收益。
// 预处理所有连续 「0」 段的 (起始位置, 长度) 存入 zeros，并用 idx[i] 记录位置 i 左侧（含自身）最近的 「0」 段编号；对相邻两段 「0」 的长度之和建立稀疏表（ST 表），支持 O(1) 区间最大值查询。
// 回答查询 [L, R] 时分四种候选情况取最大值：1) 完全落在 [L, R] 内部的相邻 「0」 段对（ST 表 O(1) 查询）；2) 左端点 L 截断的残段与右端点 R 截断的残段恰好相邻；3) 左残段与其右侧第一个完整 「0」 段配对；4) 右残段与其左侧最后一个完整 「0」 段配对。
// 【图示推演】
// 以 s = 「0100」, queries = [[0,3], [0,2], [1,3]] 为例（active = 1）：
//   zeros = [(0,1), (2,2)]，相邻段和 st[0] = [1+2=3]
//   查询 [0,3]：左残段 cntL=1 (段0)，右残段 cntR=2 (段1)，相邻 -> 1 + 1 + 2 = 4
//   查询 [0,2]：左残段 cntL=1 (段0)，右残段 cntR=1 (段1)，相邻 -> 1 + 1 + 1 = 3
//   查询 [1,3]：区间内仅有 1 段 「0」 -> 无法交易 -> 返回 active = 1。
// 【复杂度分析】
// 时间复杂度：O(n log n + q)，其中 n 为字符串长度，q 为查询次数，建 ST 表 O(n log n)，每次查询 O(1)。
// 空间复杂度：O(n log n)，用于存储 「0」 段信息及 ST 表。
// ============================================================================

impl Solution {
    pub fn max_active_sections_after_trade(s: String, queries: Vec<Vec<i32>>) -> Vec<i32> {
        let bytes = s.as_bytes();
        let length = bytes.len();
        let total_ones = bytes.iter().filter(|byte| **byte == b'1').count() as i32;
        if !bytes.contains(&b'0') {
            return vec![total_ones; queries.len()];
        }
        let mut zero_blocks: Vec<(usize, usize)> = Vec::new();
        let mut zero_block_at_position = Vec::with_capacity(length);
        for index in 0..length {
            if bytes[index] == b'0' {
                if index > 0 && bytes[index - 1] == b'0' {
                    zero_blocks.last_mut().unwrap().1 += 1;
                } else {
                    zero_blocks.push((index, 1usize));
                }
            }
            zero_block_at_position.push(zero_blocks.len() as isize - 1);
        }
        // 提取所有连续 「0」 段的 (起点, 长度) 并记录每个位置对应的最近段下标
        let zero_block_count = zero_blocks.len();
        let adjacent_pair_count = zero_block_count.saturating_sub(1);
        let sparse_level_count = if adjacent_pair_count == 0 {
            0
        } else {
            usize::BITS as usize - adjacent_pair_count.leading_zeros() as usize
        };
        let mut sparse_table = vec![0; adjacent_pair_count * sparse_level_count];
        for pair_index in 0..adjacent_pair_count {
            sparse_table[pair_index] =
                (zero_blocks[pair_index].1 + zero_blocks[pair_index + 1].1) as i32;
        // 用一维扁平数组构建相邻 「0」 段长度和的 ST 表
        }
        for level in 1..sparse_level_count {
            let half_span = 1usize << (level - 1);
            let span = 1usize << level;
            for start in 0..=adjacent_pair_count - span {
                sparse_table[level * adjacent_pair_count + start] = sparse_table
                    [(level - 1) * adjacent_pair_count + start]
                    .max(sparse_table[(level - 1) * adjacent_pair_count + start + half_span]);
            }
        }
        let max_pair_sum = |left_pair: usize, right_pair: usize| -> i32 {
            let right_pair = right_pair.min(adjacent_pair_count - 1);
            if left_pair > right_pair {
                return 0;
            }
            let level =
                usize::BITS as usize - (right_pair - left_pair + 1).leading_zeros() as usize - 1;
            let span = 1usize << level;
            sparse_table[level * adjacent_pair_count + left_pair]
                .max(sparse_table[level * adjacent_pair_count + right_pair - span + 1])
        };
        queries
            .into_iter()
            .map(|query| {
                let left = query[0] as usize;
                let right = query[1] as usize;
                let left_block_index = zero_block_at_position[left];
                let right_block_index = zero_block_at_position[right];
                let left_zero_count = if left_block_index == -1 {
                    -1
                } else {
                    let block_index = left_block_index as usize;
                    zero_blocks[block_index].1 as i32 - (left - zero_blocks[block_index].0) as i32
                };
                let right_zero_count = if right_block_index == -1 {
                    -1
                } else {
                    let block_index = right_block_index as usize;
                    (right - zero_blocks[block_index].0 + 1) as i32
                };
                let first_internal_pair = left_block_index + 1;
                let last_internal_pair = (if bytes[right] == b'1' {
                    right_block_index
                } else {
                    right_block_index - 1
                }) - 1;
                let last_full_zero_block = if bytes[right] == b'1' {
                    right_block_index
                } else {
                    right_block_index - 1
                };
                let mut best_total = total_ones;
                if bytes[left] == b'0'
                    && bytes[right] == b'0'
                    && left_block_index + 1 == right_block_index
                {
                    best_total = best_total.max(total_ones + left_zero_count + right_zero_count);
                } else if first_internal_pair <= last_internal_pair {
                    best_total = best_total.max(
                        total_ones
                            // 综合区间内部完整段对与左右端点截断残段的各种配对情况，取最大活跃数
                            + max_pair_sum(
                                first_internal_pair as usize,
                                last_internal_pair as usize,
                            ),
                    );
                }
                if bytes[left] == b'0' && left_block_index + 1 <= last_full_zero_block {
                    best_total = best_total.max(
                        total_ones
                            + left_zero_count
                            + zero_blocks[(left_block_index + 1) as usize].1 as i32,
                    );
                }
                if bytes[right] == b'0' && left_block_index < right_block_index - 1 {
                    best_total = best_total.max(
                        total_ones
                            + right_zero_count
                            + zero_blocks[(right_block_index - 1) as usize].1 as i32,
                    );
                }
                best_total
            })
            .collect()
    }
}
