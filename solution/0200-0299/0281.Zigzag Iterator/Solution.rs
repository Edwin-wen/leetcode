// ============================================================================
// 281. 锯齿迭代器 - 方法一：循环指针与下标数组
//
// 【题目描述】
// 给出两个整数向量 v1 和 v2，请你实现一个迭代器，交替返回它们的元素。
//
// 实现 ZigzagIterator 类：
//
// - ZigzagIterator(List<int> v1, List<int> v2) 用两个向量 v1 和 v2 初始化对象。
//
// - boolean hasNext() 如果迭代器还有元素返回 true，否则返回 false。
//
// - int next() 返回迭代器的当前元素并将迭代器移动到下一个元素。
//
// 示例 1:
//
// 输入：v1 = [1,2], v2 = [3,4,5,6]
// 输出：[1,3,2,4,5,6]
// 解释：通过重复调用 next 直到 hasNext 返回 false，那么 next 返回的元素的顺序应该是：[1,3,2,4,5,6]。
//
// 示例 2:
//
// 输入：v1 = [1], v2 = []
// 输出：[1]
//
// 示例 3:
//
// 输入：v1 = [], v2 = [1]
// 输出：[1]
//
// 拓展：假如给你 k 个向量呢？你的代码在这种情况下的扩展性又会如何呢?
//
// 拓展声明：
//
// “锯齿” 顺序对于 k > 2 的情况定义可能会有些歧义。所以，假如你觉得 “锯齿” 这个表述不妥，也可以认为这是一种 “循环”。例如：
//
// 输入：v1 = [1,2,3], v2 = [4,5,6,7], v3 = [8,9]
// 输出：[1,4,8,2,5,9,3,6,7]
//
// 【算法思路】
// 题目要求交替返回两个向量中的元素，并在其中一个向量耗尽后继续输出另一个向量的剩余元素。
// 维护向量列表 vectors、各向量的当前读取下标数组 indexes，以及当前轮到的向量编号 cur（共 size 个向量）。
// 调用 next() 时直接取出 vectors[cur][indexes[cur]]，将对应下标加 1，再按 cur = (cur + 1) % size 切换到下一向量；调用 hasNext() 时若当前向量已读完，则循环切换 cur 直到找到仍有剩余元素的向量或回到起点 start。
//
// 【图示推演】
// 示例：v1 = [1, 2], v2 = [3, 4, 5, 6], indexes = [0, 0], cur = 0
// hasNext() -> v1[0] 有效 -> next() 返回 1, indexes=[1, 0], cur=1
// hasNext() -> v2[0] 有效 -> next() 返回 3, indexes=[1, 1], cur=0
// hasNext() -> v1[1] 有效 -> next() 返回 2, indexes=[2, 1], cur=1
// hasNext() -> v2[1] 有效 -> next() 返回 4 -> ... -> v1 已满时自动跳过 v1 仅输出 5, 6
//
// 【复杂度分析】
// - 时间复杂度：初始化、next() 与 hasNext() 均为均摊 O(k)，本题 k = 2 即 O(1)。
// - 空间复杂度：O(k)，仅需存储 k 个向量引用与对应读取下标（若计入输入存储则为 O(1) 额外空间）。
//
// 【语言实现说明】
// Rust 版本未使用下标数组，而是直接通过 flag 布尔值交替弹出 v1、v2 头部元素（Vec::remove(0)）；功能等价，但 remove(0) 会触发后续元素前移，单次 next() 为 O(n)。
// ============================================================================

struct ZigzagIterator {
    v1: Vec<i32>,
    v2: Vec<i32>,
    /// `false` represents `v1`, `true` represents `v2`
    flag: bool,
}

impl ZigzagIterator {
    fn new(v1: Vec<i32>, v2: Vec<i32>) -> Self {
        Self {
            v1,
            v2,
            // Initially beginning with `v1`
            flag: false,
        }
    }

    fn next(&mut self) -> i32 {
        // flag 为 false 表示优先尝试从 v1 头部取元素
        if !self.flag {
            // v1
            // 若 v1 已空而 v2 非空，则切换到 v2 并弹出其首元素
            if self.v1.is_empty() && !self.v2.is_empty() {
                self.flag = true;
                let ret = self.v2.remove(0);
                return ret;
            }
            // 若 v2 已空，则无需切换，持续从 v1 取剩余元素
            if self.v2.is_empty() {
                let ret = self.v1.remove(0);
                return ret;
            }
            // 交替弹出 v1 首元素并将 flag 置为 true 下次轮到 v2
            let ret = self.v1.remove(0);
            self.flag = true;
            return ret;
        } else {
            // v2
            if self.v2.is_empty() && !self.v1.is_empty() {
                self.flag = false;
                let ret = self.v1.remove(0);
                return ret;
            }
            if self.v1.is_empty() {
                let ret = self.v2.remove(0);
                return ret;
            }
            let ret = self.v2.remove(0);
            self.flag = false;
            return ret;
        }
    }

    fn has_next(&self) -> bool {
        // 只要 v1 或 v2 任意一个非空，迭代器就仍有元素
        !self.v1.is_empty() || !self.v2.is_empty()
    }
}
