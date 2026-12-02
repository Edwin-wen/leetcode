// clang-format off
// ============================================================================
// 381. O(1) 时间插入、删除和获取随机元素 - 允许重复 - 方法一：哈希表（映射下标集合）+ 动态数组
//
// 【算法思路】
// 与第 380 题相比，本题允许同一数值多次出现。因此用动态数组 l 顺序存储所有元素（允许重复），
// 并用哈希表 m 将每个数值 val 映射到它在 l 中所有出现位置的下标集合（Set<Integer>）。
// 1）insert(val)：将当前数组长度 l.size() 加入 m[val] 的下标集合，再将 val 追加到 l 末尾；若插入后集合大小为 1，说明此前不含 val，返回 true。
// 2）remove(val)：若 val 不在 m 中返回 false；否则从 m[val] 中任取一个下标 idx，用 l 末尾元素覆盖 l[idx]，
//    从 m[val] 移除 idx，并更新末尾元素在 m 中的下标集合（移除 lastIdx；若 idx < lastIdx 再补入 idx）；最后弹出 l 末尾，若 m[val] 变空则删除该键。
// 3）getRandom()：在数组 l 上等概率随机抽取一个下标，重复元素占多个下标，被抽中的概率自然与频次成正比。
//
// 【图示推演】
// 操作：insert(1), insert(1), insert(2), remove(1)：
//   三次 insert 后：l = [1, 1, 2], m = {1:{0,1}, 2:{2}}
//   remove(1)：从 m[1] 取 idx=0，lastIdx=2（末尾值 2）
//     l[0] = 2 -> l = [2, 1, 2]；m[1].remove(0) -> {1}
//     m[2].remove(2), 因 0 < 2 故 m[2].add(0) -> m[2]={0}
//     弹出 l 末尾 -> l = [2, 1], m = {1:{1}, 2:{0}}。
//
// 【复杂度分析】
// 时间复杂度：insert、remove、getRandom 均为均摊 O(1)；空间复杂度：O(n)，其中 n 为集合中元素总个数。
// ============================================================================
// clang-format on

class RandomizedCollection {
    private Map<Integer, Set<Integer>> m;
    private List<Integer> l;
    private Random rnd;

    /** Initialize your data structure here. */
    public RandomizedCollection() {
        m = new HashMap<>();
        l = new ArrayList<>();
        rnd = new Random();
    }

    /**
     * Inserts a value to the collection. Returns true if the collection did not already contain
     * the specified element.
     */
    public boolean insert(int val) {
        // 将新元素将要占用的数组尾下标加入 val 对应的下标集合
        m.computeIfAbsent(val, k -> new HashSet<>()).add(l.size());
        l.add(val);
        return m.get(val).size() == 1;
    }

    /**
     * Removes a value from the collection. Returns true if the collection contained the specified
     * element.
     */
    public boolean remove(int val) {
        if (!m.containsKey(val)) {
            return false;
        }
        Set<Integer> idxSet = m.get(val);
        // 从 val 的下标集合中任取一个位置 idx 准备替换为末尾元素
        int idx = idxSet.iterator().next();
        int lastIdx = l.size() - 1;
        l.set(idx, l.get(lastIdx));
        idxSet.remove(idx);

        // 更新被搬移的末尾元素下标集：删除旧尾下标 lastIdx，若未自删则加入新下标 idx
        Set<Integer> lastIdxSet = m.get(l.get(lastIdx));
        lastIdxSet.remove(lastIdx);
        if (idx < lastIdx) {
            lastIdxSet.add(idx);
        }
        // 若 val 的所有出现均已删除，则从哈希表中清除该键
        if (idxSet.isEmpty()) {
            m.remove(val);
        }
        l.remove(lastIdx);
        return true;
    }

    /** Get a random element from the collection. */
    public int getRandom() {
        int size = l.size();
        return size == 0 ? -1 : l.get(rnd.nextInt(size));
    }
}

/**
 * Your RandomizedCollection object will be instantiated and called as such:
 * RandomizedCollection obj = new RandomizedCollection();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */