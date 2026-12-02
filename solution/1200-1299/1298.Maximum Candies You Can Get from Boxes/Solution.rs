// ============================================================================
// 1298. 你能从盒子里获得的最大糖果数 - 方法一：BFS + 哈希集合
// 【算法思路】
// 打开一个盒子需要同时满足两个条件：已经拥有该盒子（在 has 集合中）且该盒子处于开启状态（status 为 1）。
// 使用队列 q 存放当前可打开的盒子，took 集合记录已处理过的盒子防止重复计入；每次出队一个盒子时，用其中的钥匙解锁关闭的盒子，并将内含盒子加入 has，若满足条件则立即入队并累加糖果。
// 【图示推演】
// 示例: status=[1,0,1,0], candies=[7,5,4,100], keys=[[],[],[1],[]], contained=[[1,2],[3],[],[]], initial=[0]
// 初始: has={0}, box 0 开启 -> q=[0], took={0}, ans=7
// 弹出 0: 获得内含盒 1(关)、2(开) -> has={0,1,2}; box 2 入队 -> q=[2], took={0,2}, ans=7+4=11
// 弹出 2: 获得钥匙 1 -> status[1]=1 且 1∈has -> box 1 入队 -> q=[1], took={0,2,1}, ans=11+5=16
// 弹出 1: 获得内含盒 3(关) -> has={0,1,2,3}, 无钥匙 -> 队列空，返回 16
// 【复杂度分析】
// 时间复杂度：O(n + E)，每个盒子最多入队一次，每把钥匙与内含盒子边最多遍历一次。
// 空间复杂度：O(n)，队列及哈希集合最多存储 n 个盒子。
// ============================================================================

use std::collections::{HashSet, VecDeque};

impl Solution {
    pub fn max_candies(
        mut status: Vec<i32>,
        candies: Vec<i32>,
        keys: Vec<Vec<i32>>,
        contained_boxes: Vec<Vec<i32>>,
        initial_boxes: Vec<i32>,
    ) -> i32 {
        let mut q: VecDeque<i32> = VecDeque::new();
        let mut has: HashSet<i32> = HashSet::new();
        let mut took: HashSet<i32> = HashSet::new();
        let mut ans = 0;

        for &box_ in &initial_boxes {
            // 记录初始拥有的盒子，开启状态的盒子直接入队
            has.insert(box_);
            if status[box_ as usize] == 1 {
                q.push_back(box_);
                took.insert(box_);
                ans += candies[box_ as usize];
            }
        }

        while let Some(box_) = q.pop_front() {
            for &k in &keys[box_ as usize] {
                if status[k as usize] == 0 {
                    // 用钥匙开启盒子，若已拥有且未处理则入队收集糖果
                    status[k as usize] = 1;
                    if has.contains(&k) && !took.contains(&k) {
                        q.push_back(k);
                        took.insert(k);
                        ans += candies[k as usize];
                    }
                }
            }

            for &b in &contained_boxes[box_ as usize] {
                // 将内含盒子加入 has，若已开启且未处理则入队
                has.insert(b);
                if status[b as usize] == 1 && !took.contains(&b) {
                    q.push_back(b);
                    took.insert(b);
                    ans += candies[b as usize];
                }
            }
        }

        ans
    }
}
