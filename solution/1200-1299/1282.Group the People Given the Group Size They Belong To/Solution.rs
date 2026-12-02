// ============================================================================
// 1282. 用户分组 - 方法一：按组大小分桶切分
// 【算法思路】
// 同一组大小 i 的用户必须被划分到若干个大小恰好为 i 的组中，且题目保证输入一定存在有效解。
// 使用长度为 n + 1 的桶数组（或哈希表）g，将每个用户编号 i 放入对应的桶 g[groupSizes[i]] 中。
// 遍历每个桶 g[size]，以步长 size 将桶内用户切分为若干连续子数组，依次加入答案列表即可。
// 【图示推演】
// 示例 1：groupSizes = [3,3,3,3,3,1,3]
//   分桶结果：
//     g[1] = [5]
//     g[3] = [0, 1, 2, 3, 4, 6]
//   按步长切分：
//     g[1] 按步长 1 切分 -> [5]
//     g[3] 按步长 3 切分 -> [0, 1, 2], [3, 4, 6]
//   返回 [[5], [0, 1, 2], [3, 4, 6]]
// 【复杂度分析】
// 时间复杂度：O(n)，每个用户入桶和切分各访问一次；空间复杂度：O(n)。
// ============================================================================

impl Solution {
    pub fn group_the_people(group_sizes: Vec<i32>) -> Vec<Vec<i32>> {
        let n: usize = group_sizes.len();
        // 桶数组 g[size] 存放所有组大小为 size 的用户下标
        let mut g: Vec<Vec<usize>> = vec![Vec::new(); n + 1];

        for (i, &size) in group_sizes.iter().enumerate() {
            g[size as usize].push(i);
        }

        let mut ans: Vec<Vec<i32>> = Vec::new();
        for (i, v) in g.into_iter().enumerate() {
            // 以步长 i 切分桶内元素（i=0 时桶为空，max(1) 避免 step_by(0) 触发 panic）
            for j in (0..v.len()).step_by(i.max(1)) {
                // 将当前长度为 i 的切片转为 Vec<i32> 加入结果
                ans.push(
                    v[j..(j + i).min(v.len())]
                        .iter()
                        .map(|&x| x as i32)
                        .collect(),
                );
            }
        }

        ans
    }
}
