// clang-format off
// ============================================================================
// 2336. 无限集中的最小数字 - 方法一：有序集合模拟
// 【算法思路】
// 题目中最多调用 1000 次 popSmallest 与 addBack，且 addBack 的数值不超过 1000，因此实际涉及的正整数仅在 [1, 1000] 范围内。
// 初始化时将 1..1000 全部插入有序集合 s（如 C++ set / Java TreeSet / Rust BTreeSet / Python SortedSet）。
// popSmallest 直接取出并删除有序集合的最小元素；addBack 直接将 num 插入集合（集合自带去重）。
// 【图示推演】
// 初始 s = {1, 2, 3, ..., 1000}
// addBack(2) -> 2 已在 s 中，无变化
// popSmallest() x3 -> 依次弹出 1, 2, 3 -> s = {4, 5, ..., 1000}
// addBack(1) -> s = {1, 4, 5, ..., 1000} -> popSmallest() 返回 1
// 【复杂度分析】
// 时间复杂度：初始化 O(M log M)，单次 popSmallest / addBack 为 O(log M)，M = 1000。
// 空间复杂度：O(M)，有序集合最多存储 M 个元素。
// ============================================================================
// clang-format on

class SmallestInfiniteSet {
    private TreeSet<Integer> s = new TreeSet<>();

    public SmallestInfiniteSet() {
        // 初始化将 1..1000 加入 TreeSet
        for (int i = 1; i <= 1000; ++i) {
            s.add(i);
        }
    }

    public int popSmallest() {
        // pollFirst 直接弹出并返回最小整数
        return s.pollFirst();
    }

    public void addBack(int num) {
        // 将 num 插入 TreeSet（自动去重）
        s.add(num);
    }
}

/**
 * Your SmallestInfiniteSet object will be instantiated and called as such:
 * SmallestInfiniteSet obj = new SmallestInfiniteSet();
 * int param_1 = obj.popSmallest();
 * obj.addBack(num);
 */