// ============================================================================
// 380. O(1) 时间插入、删除和获取随机元素 - 方法一：哈希表 + 动态数组（尾交换删除）
//
// 【算法思路】
// 为了同时满足 O(1) 插入、O(1) 删除与 O(1) 等概率随机读取，将动态数组 q 与哈希表 d 配合使用：
//   - q 连续存储当前集合中的所有元素，用于 O(1) 按随机下标读取；
//   - d 记录每个元素 val 在数组 q 中对应的下标，用于 O(1) 判重与定位。
// 核心操作：
//   1）insert(val)：若 val 已在 d 中返回 false；否则记录 d[val] = len(q)，并把 val 追加到 q 末尾；
//   2）remove(val)：若 val 不在 d 中返回 false；否则查出下标 i = d[val]，
//      用 q 的末尾元素 last 覆盖 q[i]，并更新 d[last] = i，然后弹出 q 末尾并从 d 中删除 val
//      （注意先更新 d[last] 再删除 val，即使 val 本身就是末尾元素也能正确移除）；
//   3）getRandom()：在 [0, len(q) - 1] 内均匀随机生成一个下标并返回 q[idx]。
//
// 【图示推演】
// 操作序列：insert(10), insert(20), insert(30), remove(10)：
//   三次 insert 后：q = [10, 20, 30], d = {10:0, 20:1, 30:2}
//   remove(10)：查得 i = 0，末尾元素为 30
//     更新 d[30] = 0，覆盖 q[0] = 30 -> q = [30, 20, 30]
//     弹出 q 尾并删除 d[10] -> q = [30, 20], d = {30:0, 20:1}。
//
// 【复杂度分析】
// 时间复杂度：insert、remove、getRandom 均为均摊 O(1)；空间复杂度：O(n)，其中 n 为当前集合元素个数。
// ============================================================================

use rand::Rng;
use std::collections::HashMap;

struct RandomizedSet {
    d: HashMap<i32, usize>,
    q: Vec<i32>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl RandomizedSet {
    fn new() -> Self {
        Self {
            d: HashMap::new(),
            q: Vec::new(),
        }
    }

    fn insert(&mut self, val: i32) -> bool {
        if self.d.contains_key(&val) {
            return false;
        }
        // 插入元素前先在 HashMap 记录其在 Vec 中的下标
        self.d.insert(val, self.q.len());
        self.q.push(val);
        true
    }

    fn remove(&mut self, val: i32) -> bool {
        if !self.d.contains_key(&val) {
            return false;
        }
        // 读取待删下标 i 与尾元素 last，将 last 覆盖到 i 并更新映射
        let i = self.d[&val];
        let last = *self.q.last().unwrap();
        self.d.insert(last, i);
        self.q[i] = last;
        self.q.pop();
        // 先插入 last 的新下标再删除 val，保证 val == last 时仍能彻底移除
        self.d.remove(&val);
        true
    }

    fn get_random(&self) -> i32 {
        // 在有效长度范围内均匀随机抽取一个下标
        let i = rand::thread_rng().gen_range(0..self.q.len());
        self.q[i]
    }
}
