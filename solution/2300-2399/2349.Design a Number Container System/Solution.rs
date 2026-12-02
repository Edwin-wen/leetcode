// ============================================================================
// 2349. 设计数字容器系统 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 维护两个映射：哈希表 d 记录「下标 -> 当前数字」，哈希表 g 记录「数字 -> 该数字所有下标组成的有序集合」。
// 执行 change(index, number) 时，若 index 原先已有数字 oldNumber，先从 g[oldNumber] 中删除 index，再更新 d[index] = number 并将 index 插入 g[number]；执行 find(number) 时直接取 g[number] 的最小元素即可。
//
// 【图示推演】
// 操作序列：change(2, 10) -> change(1, 10) -> find(10) -> change(1, 20) -> find(10)
// 1. change(2,10), change(1,10): d={2:10, 1:10}, g[10]={1, 2}
// 2. find(10): 取 g[10] 首元 -> 返回 1
// 3. change(1,20): 从 g[10] 删除 1，d[1]=20，加入 g[20]={1} -> g[10]={2}
// 4. find(10): 取 g[10] 首元 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：change 为 O(log n)，find 为 O(1)（或 O(log n) 取决于有序集合实现）。
// 空间复杂度：O(n)，其中 n 为插入过的下标数量。
// ============================================================================

use std::collections::{BTreeSet, HashMap};

struct NumberContainers {
    d: HashMap<i32, i32>,
    g: HashMap<i32, BTreeSet<i32>>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl NumberContainers {
    fn new() -> Self {
        Self {
            d: HashMap::new(),
            g: HashMap::new(),
        }
    }

    fn change(&mut self, index: i32, number: i32) {
        if let Some(&old_number) = self.d.get(&index) {
            if let Some(set) = self.g.get_mut(&old_number) {
                // 若下标已有旧值，从旧值的 BTreeSet 中删除该下标
                set.remove(&index);
            }
        }
        self.d.insert(index, number);
        self.g
            .entry(number)
            .or_insert_with(BTreeSet::new)
            // 将下标插入新值对应的 BTreeSet
            .insert(index);
    }

    fn find(&self, number: i32) -> i32 {
        match self.g.get(&number) {
            // 取 BTreeSet 迭代器首个元素即最小下标
            Some(set) if !set.is_empty() => *set.iter().next().unwrap(),
            _ => -1,
        }
    }
}
