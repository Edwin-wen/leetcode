// ============================================================================
// 362. 敲击计数器 - 方法一：单调数组 + 二分查找
//
// 【算法思路】
// 题目保证调用时的 timestamp 单调非递减递增，因此可以用一个有序数组 ts 按时间顺序追加每次敲击的时间戳。
// 查询时刻 timestamp 过去 5 分钟（300 秒）内的敲击次数，即统计区间 [timestamp - 299, timestamp] 内记录的个数。
// 由于数组中所有元素均不超过当前 timestamp，只需二分查找第一个大于等于 timestamp - 300 + 1 的下标 pos，
// 数组总长度减去 pos 即为窗口内的敲击次数。
//
// 【图示推演】
// 操作序列：hit(1), hit(2), hit(3), getHits(4), hit(300), getHits(300), getHits(301)
//   hit(1..3) 后 ts = [1, 2, 3]
//   getHits(4)：下界 4 - 299 = -295，二分得 pos = 0，返回 3 - 0 = 3
//   hit(300) 后 ts = [1, 2, 3, 300]
//   getHits(300)：下界 300 - 299 = 1，二分得 pos = 0，返回 4 - 0 = 4
//   getHits(301)：下界 301 - 299 = 2，二分得 pos = 1（指向 2），返回 4 - 1 = 3
//
// 【复杂度分析】
// 时间复杂度：hit 为均摊 O(1)，getHits 为 O(log n)；空间复杂度：O(n)，其中 n 为总敲击次数。
// ============================================================================

struct HitCounter {
    ts: Vec<i32>,
}

/**
 * `&self` means the method takes an immutable reference.
 * If you need a mutable reference, change it to `&mut self` instead.
 */
impl HitCounter {
    fn new() -> Self {
        HitCounter { ts: Vec::new() }
    }

    fn hit(&mut self, timestamp: i32) {
        // 将当前敲击时间戳压入有序数组 ts 末尾
        self.ts.push(timestamp);
    }

    fn get_hits(&self, timestamp: i32) -> i32 {
        // 二分查找首个 >= timestamp - 299 的下标，总长减下标即有效敲击数
        let l = self.search(timestamp - 300 + 1);
        (self.ts.len() - l) as i32
    }

    fn search(&self, x: i32) -> usize {
        let (mut l, mut r) = (0, self.ts.len());
        // 标准二分查找第一个满足 ts[mid] >= x 的下标
        while l < r {
            let mid = (l + r) / 2;
            // 命中下界条件，保留 mid 继续向左探索
            if self.ts[mid] >= x {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        l
    }
}
