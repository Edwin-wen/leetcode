// ============================================================================
// 403. 青蛙过河 - 方法一：哈希表 + 记忆化搜索
//
// 【算法思路】
// 使用哈希表 pos 将每块石子的坐标映射到其下标，以便 O(1) 判断落点是否存在石子。
// 定义 dfs(i, k) 表示青蛙当前位于第 i 块石子、上一步跳跃距离为 k 时能否跳到终点 stones[n-1]。
// 转移时枚举下一步步长 j ∈ {k - 1, k, k + 1}（要求 j > 0），若 stones[i] + j 存在对应石子则递归探路，并用数组 f[i][k] 记忆化避免重复计算。
//
// 【图示推演】
// 以 stones = [0, 1, 3, 5, 6, 8, 12, 17] 为例：
//   dfs(0, 0) --j=1--> dfs(1, 1) --j=2--> dfs(2, 2)
//     |-- j=1 -> pos[4] 无石子
//     |-- j=2 -> dfs(3, 2) --j=3--> dfs(5, 3) --j=4--> dfs(6, 4) --j=5--> dfs(7, 5) == 终点 (true)
//   若某状态 (i, k) 全部失败，记录 f[i][k] = false 剪枝。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态 (i, k) 至多有 n^2 个，每个状态最多枚举 3 种步长。
// 空间复杂度：O(n^2)，记忆化表 f 占用 O(n^2) 空间，哈希表与递归栈占用 O(n)。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    #[allow(dead_code)]
    pub fn can_cross(stones: Vec<i32>) -> bool {
        let n = stones.len();
        let mut record = vec![vec![-1; n]; n];
        let mut pos = HashMap::new();
        // 构建石子坐标到下标的哈希映射
        for (i, &s) in stones.iter().enumerate() {
            pos.insert(s, i);
        }

        Self::dfs(&mut record, 0, 0, n, &pos, &stones)
    }

    #[allow(dead_code)]
    fn dfs(
        record: &mut Vec<Vec<i32>>,
        i: usize,
        k: usize,
        n: usize,
        pos: &HashMap<i32, usize>,
        stones: &Vec<i32>,
    ) -> bool {
        if i == n - 1 {
            return true;
        }

        // 查询记忆化矩阵 record[i][k]，避免重复展开相同状态
        if record[i][k] != -1 {
            return record[i][k] == 1;
        }

        let k = k as i32;
        // 枚举步长 j ∈ [k-1, k+1] 并确保 j > 0
        for j in k - 1..=k + 1 {
            if j > 0
                && pos.contains_key(&(stones[i] + j))
                // 存在目标石子时递归验证能否跳至最后一块石子
                && Self::dfs(record, pos[&(stones[i] + j)], j as usize, n, pos, stones)
            {
                record[i][k as usize] = 1;
                return true;
            }
        }

        record[i][k as usize] = 0;
        false
    }
}
