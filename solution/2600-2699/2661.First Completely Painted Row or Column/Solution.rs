// ============================================================================
// 2661. 找出叠涂元素 - 方法一：哈希表 + 数组计数
// 【算法思路】
// 先遍历矩阵 mat，用哈希表 idx 记录每个数字对应的坐标 (i, j)，同时维护每行已涂色计数 row[m] 与每列已涂色计数 col[n]。
// 按顺序遍历 arr[k]，查表得到其位置 (i, j) 并将 row[i] 和 col[j] 各自加 1。
// 一旦出现 row[i] == n（整行涂满）或 col[j] == m（整列涂满），当前下标 k 即为答案。
// 【图示推演】
// arr = [1, 3, 4, 2], mat = [[1, 4], [2, 3]] (m=2, n=2)：
//   k=0 (1 -> (0,0)): row=[1,0], col=[1,0]
//   k=1 (3 -> (1,1)): row=[1,1], col=[1,1]
//   k=2 (4 -> (0,1)): row=[2,1], col=[1,2] -> 第 0 行与第 1 列均涂满 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m * n)，预处理矩阵与遍历 arr 均为线性。
// 空间复杂度：O(m * n)，哈希表存储全部元素坐标。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn first_complete_index(arr: Vec<i32>, mat: Vec<Vec<i32>>) -> i32 {
        let m = mat.len();
        let n = mat[0].len();
        let mut idx = HashMap::new();
        for i in 0..m {
            for j in 0..n {
                // 哈希表记录每个元素在 mat 中的行列位置
                idx.insert(mat[i][j], [i, j]);
            }
        }

        let mut row = vec![0; m];
        let mut col = vec![0; n];
        for k in 0..arr.len() {
            let x = idx.get(&arr[k]).unwrap();
            let i = x[0];
            let j = x[1];
            // 更新对应行和列的涂色计数
            row[i] += 1;
            col[j] += 1;
            // 一旦某行或某列涂满立即返回下标 k
            if row[i] == n || col[j] == m {
                return k as i32;
            }
        }

        -1
    }
}
