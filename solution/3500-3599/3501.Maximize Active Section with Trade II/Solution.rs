// ============================================================================
// 3501. 操作后最大活跃区段数 II - 方法一：ST 表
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
